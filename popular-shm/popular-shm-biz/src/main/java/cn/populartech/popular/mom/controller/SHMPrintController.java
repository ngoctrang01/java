package cn.populartech.popular.mom.controller;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.service.OrderWorkDetailService;
import cn.populartech.popular.mom.service.OrderWorkInfoService;
import cn.populartech.popular.mom.service.SysPrintService;
import cn.populartech.popular.mom.util.I18Utils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/SHMPrintController")
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SHMPrintController {

    @Autowired
    private  OrderWorkInfoService orderWorkInfoService;
    @Autowired
    private OrderWorkDetailService workDetailService;
    @Autowired
    private SysShapeConfigMapper sysShapeConfigMapper;
    @Autowired
    private SysPrintService sysPrintService;
    @Autowired
    private  SysRuleGroupParamMapper ruleGroupParamMapper;
    @Autowired
    private  SysRuleParamMapper ruleParamMapper;
    @Autowired
    private OrderRcStatusMapper orderRcStatusMapper;
    @Autowired
    private  SysTemplateGroupParamMapper templateGroupParamMapper;
    @Autowired
    private  SysTemplateDetailMapper templateDetailMapper;
    @Autowired
    private  SysBarcodeSqlMapper barcodeSqlMapper;
    @Autowired
    private SysRuleTypeMapper  ruleTypeMapper;

    @PostMapping("/getSNSequence")
    @Inner(value = false)
    @Transactional
    public R getSNSequence(@RequestBody JSONObject object) throws Exception {
        PopularUser user = SecurityUtils.getUser();
        String machineId = object.getString("machineId");
        String shiftId = object.getString("shiftId");
        String effectiveDate =object.getString("effectiveDate");
        String codeType = object.getString("codeType");
        Page page = new Page();
        page.setCurrent(1);
        page.setSize(10);
        OrderWorkInfoEntity queryWorkInfo = new OrderWorkInfoEntity();
        queryWorkInfo.setMachineId(Long.parseLong(machineId));
        queryWorkInfo.setShiftId(Long.parseLong(shiftId));
        queryWorkInfo.setEffectiveDate(effectiveDate);
        IPage workPage  =orderWorkInfoService.getOrderWorkInfoPage(page,queryWorkInfo);
        List<Map> workList =  workPage.getRecords();

        SysRuleType ruleType = new SysRuleType();
        ruleType.setTypeCode(codeType);
        ruleType.setTenantId(user.getTenantId());
        List<SysRuleType> ruleTypeList =ruleTypeMapper.selectList(Wrappers.query(ruleType));
        long codeTypeId = ruleTypeList.get(0).getTypeId();
        Map<String,Integer> map = new HashMap();
        if (null != workList && workList.size()>0) {
            for(Map workMap : workList) {
                long workId=(Long)workMap.get("workId");
                if(null != workMap.get("workStatus") && "1".equals(workMap.get("workStatus").toString())) {
                    continue;
                }
                OrderWorkDetailEntity detailEntity= new OrderWorkDetailEntity();
                detailEntity.setWorkId((long)workMap.get("workId"));
                List<OrderWorkDetailEntity> detailEntityList = workDetailService.list(Wrappers.query(detailEntity));
                if (null != detailEntityList && detailEntityList.size() > 0) {
                    for(OrderWorkDetailEntity detail : detailEntityList){
                        long colorId= detail.getColorId();
                        long shapeId= detail.getShapeId();
                        long sizeid = detail.getSizeId();
                        String key = colorId+"#"+shapeId+"#"+sizeid;
                        if(map.containsKey(key)){
                           Integer i =  map.get(key)+detail.getQty();
                           map.put(key, i);
                        }else{
                            map.put(key, detail.getQty());
                        }

                    }
                }
                //
                orderRcStatusMapper.updateOrderWorkInfoStatus("1",workId);
            }
            for(String key : map.keySet()){
                int qty = map.get(key);
                String[] arr = key.split("#");
                Map paramMap = new HashMap();
                paramMap.put("colorId",arr[0]);
                paramMap.put("shapeId",arr[1]);
                paramMap.put("sizeId",arr[2]);
                List<Map> cofigList=sysShapeConfigMapper.getConfigList(paramMap);

                int packageQty =0;
                if(null == cofigList || cofigList.size()==0){
                    Map map1 = I18Utils.getMessageI18Info("exception_print_001");
                    return R.failed(map1);
                }
                if("XB".equals(codeType)){
                    packageQty =(int)cofigList.get(0).get("smallQty");
                }else{
                    packageQty =(int)cofigList.get(0).get("bigQty");
                }
                if(null == cofigList.get(0).get("ruleId")){
                    Map map1 = I18Utils.getMessageI18Info("exception_print_002");
                    return R.failed(map1);
                }
                insertOrderStatus(user,paramMap,"",qty,codeType,packageQty,
                        (long)cofigList.get(0).get("ruleId"),codeTypeId,Long.parseLong(shiftId)
                        ,Long.parseLong(machineId),effectiveDate);
            }
        } else {
            throw new Exception("派工单不存在，请检查！");
        }
        return R.ok();
    }

    public void insertOrderStatus( PopularUser user,Map paramMap,String workOrder,int qty ,
                                   String codeType,int packageQty,long ruleGroupId,
                                   long codeTypeId,long shiftId,long machineId,String effectiveDate){

        int k = 0;
        if(qty % packageQty ==0){
           k=  qty/packageQty;
        }else{
            k=  qty/packageQty+1;
        }
        SysRuleGroupParam ruleWhere = new SysRuleGroupParam();
        ruleWhere.setGroupId(ruleGroupId);
        ruleWhere.setTypeId(codeTypeId);
        QueryWrapper<SysRuleGroupParam> ruleWrapper = Wrappers.query(ruleWhere);
        List<SysRuleGroupParam> ruleList = ruleGroupParamMapper.selectList(ruleWrapper);
        if (null == ruleList || ruleList.size() < 1) {
           return;
        }
        SysRuleParam ruleParam = new SysRuleParam();
        ruleParam.setRuleId(ruleList.get(0).getRuleId());
        QueryWrapper<SysRuleParam> ruleParamQueryWrapper = Wrappers.query(ruleParam);
        List<SysRuleParam> ruleParamList = ruleParamMapper.selectList(ruleParamQueryWrapper);
        for(int i=0;i<=k;i++){
            OrderRcStatusEntity statusEntity = new OrderRcStatusEntity();
            statusEntity.setStatus("0");
            statusEntity.setCreateTime(LocalDateTime.now());
            statusEntity.setCreateBy(user.getUsername());
            statusEntity.setMachineId(machineId);
            statusEntity.setShiftId(shiftId);
            statusEntity.setColorId(Long.parseLong(paramMap.get("colorId").toString()));
            statusEntity.setShapeId(Long.parseLong(paramMap.get("shapeId").toString()));
            String serialNumber = "";
            try {
                serialNumber=  sysPrintService.createSequence(ruleParamList,ruleList);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            statusEntity.setSerialNumber(serialNumber);
            statusEntity.setSizeId(Long.parseLong(paramMap.get("sizeId").toString()));
            statusEntity.setEffectiveDate(effectiveDate);
            statusEntity.setWorkOrder(workOrder);
            statusEntity.setCodeType(codeType);
            if(i!=k){
                statusEntity.setPackageQty(packageQty);
            }else{
                int num = packageQty<(qty%packageQty) ?packageQty:(qty%packageQty);
                if(0==num){
                    break;
                }
                statusEntity.setPackageQty(num);
            }
            orderRcStatusMapper.insert(statusEntity);
        }
    }




    @PostMapping("/getTemplateByWorkOrder")
    public R getTemplateByWorkOrder(@RequestBody JSONObject object) throws Exception {
        PopularUser user = SecurityUtils.getUser();
        JSONObject result = new JSONObject();
        String colorId= object.getString("colorId");
        String shapeId= object.getString("shapeId");
        String sizeid =object.getString("sizeId");

        String codeType = object.getString("codeType");
        SysRuleType ruleType = new SysRuleType();
        ruleType.setTypeCode(codeType);
        ruleType.setTenantId(user.getTenantId());
        List<SysRuleType> ruleTypeList =ruleTypeMapper.selectList(Wrappers.query(ruleType));
        long codeTypeId = ruleTypeList.get(0).getTypeId();
                Map paramMap = new HashMap();
                paramMap.put("colorId",colorId);
                paramMap.put("shapeId",shapeId);
                paramMap.put("sizeId",sizeid);
                List<Map> cofigList=sysShapeConfigMapper.getConfigList(paramMap);
                SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
                templateWhere.setGroupId( (long)cofigList.get(0).get("templateId"));
                templateWhere.setTypeId(codeTypeId);
                QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
                List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
                if (null == templateList || templateList.size() < 1) {
                    throw new Exception("请检查模板组合，未配置对应类型的模板！");
                }

                SysTemplateDetailEntity where = new SysTemplateDetailEntity();
                where.setTemplateId(templateList.get(0).getTempletId());
                QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
                List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);

                if (null == detailEntities || detailEntities.size() < 1) {
                    throw new Exception("请检查模板，未保存有对应的模板配置！");
                }
                SysTemplateDetailEntity detailEntity1 = detailEntities.get(0);
                result.put("template", detailEntity1.getJsonString());
                result.put("templateId", detailEntity1.getTemplateId());
                return R.ok(result);
    }



    @Operation(summary = "根据料号或者料号id获取料号列表")
    @PostMapping("/prontListBySn")
    public JSONObject prontListBySn(@RequestBody JSONObject object) throws Exception {
        //获取工单信息
        PopularUser user = SecurityUtils.getUser();
        JSONArray reelNoList = object.getJSONArray("reelNoList");
        long templateId = object.getLong("templateId");
        JSONObject result = new JSONObject();

        if (null != reelNoList && reelNoList.size() > 0) {

            SysTemplateDetailEntity where = new SysTemplateDetailEntity();
            where.setTemplateId(templateId);
            QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
            List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);
            if (null == detailEntities || detailEntities.size() < 1) {
                throw new Exception("请检查模板，未保存有对应的模板配置！");
            }

            SysTemplateDetailEntity detailEntity = detailEntities.get(0);
            result.put("template", detailEntity.getJsonString());
            JSONObject jsonObject = JSONObject.parseObject(detailEntity.getJsonString());
            JSONArray array = new JSONArray();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            List<String> reelList = new ArrayList();
            List<Map> barcodeList = new ArrayList();
            if (null != reelNoList && reelNoList.size() > 0) {
                for (int i = 0; i < reelNoList.size(); i++) {
                    JSONObject jsonObject1 = JSONObject.parseObject(detailEntity.getJsonString());
                    String str = jsonObject1.getJSONArray("panels").getString(0);
                    JSONObject reelobj = reelNoList.getJSONObject(i);
                    String serialNumber = reelobj.getString("serialNumber");
                    str = str.replaceAll("自定义文本", "");
                    str = str.replaceAll("文本", "");
                    Map barMap = new HashMap();
                    barMap.put("barcode", serialNumber);
                    str = str.replaceAll("#\\{SERIAL_NUMBER\\}", serialNumber);
                    reelList.add(serialNumber);
                    List<Map> sqlDatalist = new ArrayList<>();
                    if (null != detailEntity.getSqlId()) {
                        SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
                        if (sqlEntity != null) {
                            StringBuffer sb = new StringBuffer();
                            String sql = sqlEntity.getSqlScript();
                            if (StringUtils.isNotEmpty(sql)) {
                                if (sql.endsWith(";")) {
                                    sql = sql.substring(0, sql.length() - 1);
                                }
                                sql = sql.replaceAll("#\\{serial_number\\}", "'" + serialNumber + "'");
                                sb.append("select * from (").append(sql).append(") as tata ");
                                sqlDatalist = sysPrintService.doSql(sb.toString());

                                if (sqlDatalist != null && sqlDatalist.size() > 0) {
                                    //替换sql
                                    Map map = sqlDatalist.get(0);
                                    for (Object key : map.keySet()) {
                                        String val = "";
                                        if (null != map.get(key)) {
                                            if (map.get(key) instanceof java.lang.Integer) {
                                                val = (Integer) map.get(key) + "";
                                            } else if (map.get(key) instanceof java.util.Date) {
                                                val = sdf.format((Date) map.get(key));
                                            } else if (map.get(key) instanceof java.time.LocalDateTime) {
                                                DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                                                LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
                                                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                                val = localDateTime.format(fmt);
                                            } else if (map.get(key) instanceof java.lang.Long) {
                                                val = ((Long) map.get(key)).toString();
                                            } else {
                                                val = (String) map.get(key);
                                            }
                                        }
                                        str = str.replaceAll("#\\{" + key + "\\}", val);
                                    }
                                }
                            }
                        }
                    }
                    barcodeList.add(barMap);
                    array.add(JSONObject.parseObject(str));
                }
            }
            orderRcStatusMapper.updateRcStatus(reelNoList,"1");
            jsonObject.put("panels", array);
            result.put("printJsonList", jsonObject);
            result.put("barcodeList", barcodeList);
            result.put("code", 0);
            return result;
        } else {
            throw new Exception("订单不存在，请检查！");
        }
    }



}
