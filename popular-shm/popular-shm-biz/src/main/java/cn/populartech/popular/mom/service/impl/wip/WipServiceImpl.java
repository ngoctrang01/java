package cn.populartech.popular.mom.service.impl.wip;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.mom.service.impl.RemoteServiceImpl;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.service.wip.WipService;
import cn.populartech.popular.mom.service.RemoteService;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.*;
import cn.populartech.popular.mom.mapper.wip.*;
import cn.populartech.popular.mom.mapper.RemoteServiceMapper;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Date;

/**
 * @author 有点慌
 * @description:
 * @date 2025/7/1 11:44
 */
@Service
public class WipServiceImpl  implements WipService {

    @Autowired
    private WipMapper wipMapper;

    @Autowired
    private RemoteServiceMapper remoteServiceMapper;

    @Autowired
    private  RemoteService remoteService;


	private static Logger logger = LoggerFactory.getLogger(WipServiceImpl.class);
    String sTres="";

     /*
      * @description: 获取SN老化信息
      * @author 有点慌
      * @date 2025/7/3 17:05
      * @version 1.0
      */
    public List<Map> getSnBurIn(JSONObject jsonParam)
    {
        PopularUser user = SecurityUtils.getUser();
        Map map = new HashMap();
        map.put("serialNumber",jsonParam.getString("trev"));
        map.put("tenantId",user.getTenantId());
        return wipMapper.getSnBurIn(map);
    }
     /*
      * @description: 获取老化架上的SN信息
      * @author 有点慌
      * @date 2025/7/3 15:59
      * @version 1.0
      */
    public List<Map> getContainerSn(JSONObject jsonParam){
        String containerNo=jsonParam.getString("trev");
        //检查老化架条码是否正确
        PopularUser user = SecurityUtils.getUser();
        Map map = new HashMap();
        map.put("containerNo",containerNo);
        map.put("tenantId",user.getTenantId());
        return wipMapper.getContainerSn(map);
    }
     /*
      * @description: 获取正在老化的数量
      * @author 有点慌
      * @date 2025/7/3 15:56
      * @version 1.0
      */
    public  String checkBurnInContainer(JSONObject jsonParam){
        String containerNo=jsonParam.getString("trev");
        //检查老化架条码是否正确
        PopularUser user = SecurityUtils.getUser();
        Map map = new HashMap();
        map.put("containerNo",containerNo);
        map.put("tenantId",user.getTenantId());

        Integer rContainer=wipMapper.getBurnInContainer(map);

        if(rContainer>0)
            return "OK";
        else
            return  "NG";
    }
     /*
      * @description:烧机开始
      * @author 有点慌
      * @date 2025/7/2 9:40
      * @version 1.0
      */
    public  String BurnIn(JSONObject jsonParam){
        PopularUser user = SecurityUtils.getUser();
        Integer tenantId =user.getTenantId().intValue();
        Long empId=user.getId().longValue();
        String containerNo=jsonParam.getString("containerNo");
        Integer containerId=0;
        try
        {
            containerId= wipMapper.getBurnContainerId(containerNo,tenantId);
        }
        catch ( Exception e )
        {
			logger.error("BurnIn err :" + e.toString() );
            return e.getMessage();
        }

        String terminalId = jsonParam.getString("terminalId");
        String  serialNumber = jsonParam.getString("trev");
        String  Emp= jsonParam.getString("Emp");
        String workOrder=jsonParam.getString("workOrder");

        Map burnMap=new HashMap();
        burnMap.put("workOrder",workOrder);
        burnMap.put("containerId",containerId);
        burnMap.put("containerNo",containerNo);
        burnMap.put("terminalId",terminalId);
        burnMap.put("serialNumber",serialNumber);
        burnMap.put("tenantId",tenantId);
        burnMap.put("empId",empId);

        Map snMap=remoteServiceMapper.getSnInfo(burnMap);
        burnMap.put("partId",snMap.get("partId"));
        if(snMap.get("partBurnIn") ==null)
        {
            return "NG:未设置老化时间【"+snMap.get("partNo")+"】";
        }
        burnMap.put("burnTime",snMap.get("partBurnIn"));
        try{
        wipMapper.insertBurnIn(burnMap);
        wipMapper.insertBurnInHt(burnMap);
        }
        catch ( Exception e )
        {
			logger.error("BurnIn err :" + e.toString() );
            return "NG:老化错误"+e.getMessage();
        }
        return "OK:老化上架OK";
    }

    public  String checkSn(JSONObject jsonParam){

        PopularUser user = SecurityUtils.getUser();
        Map snMap=new HashMap<>();
        snMap.put("serialNumber",jsonParam.getString("trev"));
        snMap.put("tenantId",user.getTenantId());
        List<Map> statusMap=wipMapper.checkSnForSn(snMap);

        if(null==statusMap||statusMap.size()==0){
            statusMap=wipMapper.checkSnForcSn(snMap);
            if(null==statusMap||statusMap.size()==0){
                statusMap=wipMapper.checkSnForkSn(snMap);
                if(null==statusMap||statusMap.size()==0){
                     return "NG:SN错误！";
                }
            }
        }
        String gFlag=statusMap.get(0).get("work_flag").toString();
        String gStatus=statusMap.get(0).get("current_status").toString();

        if(gFlag=="1"){
            return"NG:SN已报废";
        } else if (gFlag=="2") {
            return "NG:SN已Hold";
        }

        if(gStatus=="3")
        {
            return "NG:SN需维修";
        } else if (gStatus=="5") {
            return "NG:SN已完结";
        }

        return "OK";
    }

   public String  checkBurnTime(Map burnMap){

        PopularUser user = SecurityUtils.getUser();
//        //获取Sn信息
//       Map snMap=remoteService.getSnInfo(jsonParam);
//       String time=snMap.get("burnTime").toString();   //需要老化的时间
//       if (time == null)
//       {
//           return "请维护烧机时间【"+snMap.get("partNo").toString()+"】";
//       }
       //获取SN 老化信息
       String burnTime=burnMap.get("burnTime").toString();  //已老化的时间
       String time=burnMap.get("timer").toString();  //需要老化的时间
       if(Integer.parseInt(time)<=Integer.parseInt(burnTime))
       {
           return "OK";
       }else {
           return "NG:老化时间未到【"+burnMap.get("serialNumber").toString()+"】";
       }
   }

    public  R BurnOutBySn(JSONObject jsonParam){

        PopularUser user = SecurityUtils.getUser();
        Integer tenantId =user.getTenantId().intValue();
        Long empId=user.getId().longValue();
        String containerNo=jsonParam.getString("trev");
        Integer containerId=0;
        try
        {
            containerId= wipMapper.getBurnContainerId(containerNo,tenantId);
        }
        catch ( Exception e )
        {
            return R.failed(e.getMessage());
        }
        String terminalId = jsonParam.getString("terminalId");
        String  serialNumber = jsonParam.getString("trev");
        String  temp= jsonParam.getString("temp");
        String workOrder=jsonParam.getString("workOrder");
        Map burnMap=new HashMap();
        burnMap.put("workOrder",workOrder);
        burnMap.put("containerId",containerId);
        burnMap.put("containerNo",containerNo);
        burnMap.put("terminalId",terminalId);
        burnMap.put("serialNumber",serialNumber);
        burnMap.put("tenantId",tenantId);
        burnMap.put("empId",empId);

        Map snMap=remoteServiceMapper.getSnInfo(burnMap);
        burnMap.put("partId",snMap.get("partId"));
        burnMap.put("burnTime",snMap.get("burnTime"));
        try{
            wipMapper.updateBurnOutBySn(burnMap);
            //返回成功数据
            Map returnMap=new HashMap();
            List<Map> rSnMap=getSnBurIn(jsonParam);
            returnMap.put("records",rSnMap);
            returnMap.put("mes",sTres);
            wipMapper.insertBurnInHt(burnMap);
            wipMapper.deleteBurnOutBySn(burnMap);
			jsonParam.put("tsn",serialNumber);
            String msg = remoteService.sjGo(jsonParam);
			if(msg.contains("NG")){
				return R.failed(returnMap,msg) ;
			}
            return R.ok(returnMap,"OK:["+jsonParam.getString("trev")+"]:老化成功") ;
        }
        catch ( Exception e )
        {
			logger.error("BurnOutBySn err :" + e.toString() );
            return R.failed("NG:老化错误"+e.getMessage());
        }
    }
    public  R BurnOutByContainer(JSONObject jsonParam) {
        PopularUser user = SecurityUtils.getUser();
        Integer tenantId =user.getTenantId().intValue();
        Long empId=user.getId().longValue();
        String containerNo=jsonParam.getString("trev");
        Map burnMap=new HashMap();
        burnMap.put("containerNo",containerNo);
        burnMap.put("tenantId",tenantId);
        burnMap.put("empId",empId);
		R r=new R();
		Map returnMap =new HashMap();
		int i = 0;
        try{
            wipMapper.updateBurnOutByContainer(burnMap);
            //返回成功数据

            List<Map> rSnMap=getContainerBurOut(jsonParam);//serialNumber
			if(null !=rSnMap && rSnMap.size()>0 ){
				returnMap.put("records",rSnMap);
				returnMap.put("total",rSnMap.size());
				returnMap.put("mes",sTres);
				for(Map map : rSnMap){
					jsonParam.put("tsn",(String)map.get("serialNumber"));
					String msg = remoteService.sjGo(jsonParam);
					if(msg.contains("NG")){
						r.setCode(1);
						r.setMsg(msg);
						return r ;
					}else{
						i++;
						wipMapper.insertBurnInHt(map);
						wipMapper.deleteBurnOutByContainer(map);
					}
				}

			}else{
				r.setCode(1);
				r.setMsg("NG:["+jsonParam.getString("trev")+"]:下产品未到老化完成时间！");
				return r;
			}
        } catch (Exception e) {
			logger.error("BurnOutByContainer err :" + e.toString() );
			r.setCode(1);
			r.setMsg("NG:老化错误"+e.getMessage());
            return r;
        }
		r.setCode(0);
		r.setMsg("OK:["+jsonParam.getString("trev")+"]"+i+"个产品老化成功");
		r.setData(returnMap);
		return r ;
    }
    public  List<Map> getContainerBurOut(JSONObject jsonParam){
        PopularUser user = SecurityUtils.getUser();
        Map map = new HashMap();
        map.put("containerNo",jsonParam.getString("trev"));
        map.put("tenantId",user.getTenantId());
        return wipMapper.getContainerBurOut(map);
    }
}
