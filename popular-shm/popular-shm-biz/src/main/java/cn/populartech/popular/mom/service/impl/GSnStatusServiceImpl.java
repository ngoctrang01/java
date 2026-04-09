package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.exception.BusinessException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.gSnStatus.FinalApprovalBean;
import cn.populartech.popular.mom.VO.gSnStatus.FinalApprovalReqVo;
import cn.populartech.popular.mom.VO.gSnStatus.GSnStatusCodeInfoVo;
import cn.populartech.popular.mom.VO.gSnStatus.QuerySnStatusBean;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.enums.inspect.CloseFlagEnum;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.service.*;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.druid.sql.dialect.h2.visitor.H2ASTVisitor;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.collections4.CollectionUtils;
import org.bouncycastle.oer.Switch;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 成品编号 服务实现类
 * </p>
 *
 * @author yzf
 * @since 2025-07-18
 */
@Service
public class GSnStatusServiceImpl extends ServiceImpl<GSnStatusMapper, GSnStatus> implements GSnStatusService {

    @Autowired
    private GPackCartonService gPackCartonService;//外箱

    @Autowired
    private GPackPalletService gPackPalletService;//栈板

    @Autowired
    private GPackBoxService gPackBoxService;//内箱

    @Autowired
    private GQcLotMapper gQcLotMapper;

    @Autowired
    private GWoBaseMapper gWoBaseMapper;

    @Autowired
    private SysQcSamplingPlanDetailMapper planDetailMapper;
	@Autowired
    private SysQcSamplingRuleDetailMapper ruleDetailMapper;

    @Autowired
    private SysPartIqcVendorRuleMapper vendorRuleMapper;
	@Autowired
    private RemoteServiceMapper remoteServiceMapper;
	@Autowired
	private GWoBaseMapper getgWoBaseMapper;
	@Autowired
	private SysRouteDetailMapper sysRouteDetailMapper;


    public GSnStatusCodeInfoVo getCodeInfo(String code) {
        GSnStatusCodeInfoVo vo = new GSnStatusCodeInfoVo();
//        String palletNo;
//        List<GPackCarton> cartons;
//        List<GPackBox> boxes;
//        List<GSnStatus> statuses;
//        // 1. 检查栈板条码
//        List<GPackPallet> pallets = gPackPalletService.lambdaQuery()
//                .eq(GPackPallet::getPalletNo, code)
//                .last("LIMIT 1")
//                .list();
//        if (CollectionUtils.isNotEmpty(pallets)) {
//            if (!pallets.get(0).getCloseFlag().equals(CloseFlagEnum.Y.getCode())) {
//                throw new BusinessException("栈板未关闭");
//            }
//            palletNo = code;
//        }
//
//        // 2. 检查外箱条码
//        else if (CollectionUtils.isNotEmpty(cartons = gPackCartonService.lambdaQuery()
//                .eq(GPackCarton::getCartonNo, code)
//                .list())) {
//            GPackCarton carton = cartons.get(0);
//            if (!carton.getCloseFlag().equals(CloseFlagEnum.Y.getCode())) {
//                throw new BusinessException("外箱未关闭");
//            }
//
//            // 获取关联栈板并验证
//            List<GSnStatus> statusList = this.lambdaQuery()
//                    .eq(GSnStatus::getCartonNo, carton.getCartonNo())
//                    .last("LIMIT 1")
//                    .list();
//            if (CollectionUtils.isEmpty(statusList)) {
//                throw new BusinessException("外箱未关联栈板");
//            }
//            palletNo = statusList.get(0).getPalletNo();
//            verifyPalletClosed(palletNo); // 验证栈板关闭
//        }
//
//        // 3. 检查内箱条码
//        else if (CollectionUtils.isNotEmpty(boxes = gPackBoxService.lambdaQuery()
//                .eq(GPackBox::getBoxNo, code)
//                .list())) {
//            GPackBox box = boxes.get(0);
//            if (!box.getCloseFlag().equals(CloseFlagEnum.Y.getCode())) {
//                throw new BusinessException("内箱未关闭");
//            }
//
//            // 获取关联栈板并验证整个链条
//            List<GSnStatus> statusList = this.lambdaQuery()
//                    .eq(GSnStatus::getBoxNo, box.getBoxNo()) // 修正为box_no字段
//                    .last("LIMIT 1")
//                    .list();
//            if (CollectionUtils.isEmpty(statusList)) {
//                throw new BusinessException("内箱未关联栈板");
//            }
//            GSnStatus status = statusList.get(0);
//            verifyCartonClosed(status.getCartonNo()); // 验证外箱关闭
//            palletNo = status.getPalletNo();
//            verifyPalletClosed(palletNo); // 验证栈板关闭
//        }
//
//        // 4. 检查客户条码
//        else if (CollectionUtils.isNotEmpty(statuses = this.lambdaQuery()
//                .eq(GSnStatus::getCustomerSn, code)
//                .list())) {
//            GSnStatus status = statuses.get(0);
//            verifyBoxClosed(status.getBoxNo());     // 验证内箱
//            verifyCartonClosed(status.getCartonNo()); // 验证外箱
//            palletNo = status.getPalletNo();
//            verifyPalletClosed(palletNo);           // 验证栈板
//        }
//
//        // 5. 检查SN条码
//        else if (CollectionUtils.isNotEmpty(statuses = this.lambdaQuery()
//                .eq(GSnStatus::getSerialNumber, code)
//                .list())) {
//            GSnStatus status = statuses.get(0);
//            verifyBoxClosed(status.getBoxNo());     // 验证内箱
//            verifyCartonClosed(status.getCartonNo()); // 验证外箱
//            palletNo = status.getPalletNo();
//            verifyPalletClosed(palletNo);           // 验证栈板
//        }
//        // 无效条码
//        else {
//            throw new BusinessException("无效条码：" + code);
//        }
        // 填充返回对象
        vo.setPalletNo(code);
        List<GSnStatus> gSnStatuses = this.lambdaQuery().eq(GSnStatus::getPalletNo, code).list();
        if (CollectionUtils.isNotEmpty(gSnStatuses)) {
            long cartonNum =
                    gSnStatuses.stream().map(GSnStatus::getCartonNo).distinct().count();
            vo.setCartonNum((int) cartonNum);
            long boxNum =
                    gSnStatuses.stream().map(GSnStatus::getBoxNo).distinct().count();
            vo.setBoxNum((int) boxNum);
            vo.setWorkOrder(gSnStatuses.get(0).getWorkOrder());
        }else{
			throw new BusinessException("栈板码未绑定有FSN：" + code);
		}
        return vo;
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchApproval(FinalApprovalReqVo req) {
        List<GSnStatusCodeInfoVo> palletInfoS = req.getPalletInfoS();
        //相同工单才能送批
        if (palletInfoS.stream().map(GSnStatusCodeInfoVo::getWorkOrder).distinct().count() != 1) {
            throw new BusinessException("只能结批相同工单");
        }
        long count = palletInfoS.stream().map(GSnStatusCodeInfoVo::getPalletNo).distinct().count();

        List<String> palletNos = palletInfoS.stream().map(GSnStatusCodeInfoVo::getPalletNo).collect(Collectors.toList());
        //生成检验批号
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
        String endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
        int size = gQcLotMapper.selectList(Wrappers.<GQcLot>lambdaQuery().between(GQcLot::getStartTime, startTime, endTime)).size();
        LocalDate now1 = LocalDate.now();
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyyMMdd");
        String format = dateTimeFormatter1.format(now1);
        String formattedNumber = String.format("%04d", size);
        String qcNo = format + formattedNumber;
        //更新g_sn_status
        List<GSnStatus> gSnStatuses = this.lambdaQuery()
                .in(GSnStatus::getPalletNo, palletNos).list().stream().peek(e -> e.setQcNo(qcNo))
                .collect(Collectors.toList());
        this.updateBatchById(gSnStatuses);
        //插入g_qc_lot
        String workOrder = palletInfoS.get(0).getWorkOrder();
        GQcLot gQcLot = new GQcLot();
        gQcLot.setQcLotno(qcNo);
        gQcLot.setLotSize((int) count);
        gQcLot.setWorkOrder(workOrder);

        gQcLot.setStartTime(LocalDateTime.now());

        GWoBase gWoBase = gWoBaseMapper.selectOne(Wrappers.lambdaQuery(GWoBase.class)
                .eq(GWoBase::getWorkOrder, workOrder)
                .last("LIMIT 1"));

        if (gWoBase == null) {
            return;
        }
        gQcLot.setPartId(gWoBase.getPartId());
        //途程
        gQcLot.setRouteId(gWoBase.getRouteId());
        //样本数
        //查料号和抽验计划  应该先判断等级 再查抽验数量设置
        SysPartIqcVendorRuleEntity ruleEntity = vendorRuleMapper.selectOne(Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
                .eq(SysPartIqcVendorRuleEntity::getPartId, gWoBase.getPartId()));
        Integer samplingId = ruleEntity.getSamplingId();
        List<SysQcSamplingPlanDetail> details = planDetailMapper.selectList(Wrappers.lambdaQuery(SysQcSamplingPlanDetail.class)
                .eq(SysQcSamplingPlanDetail::getSamplingId, samplingId));
        int sum = 0;
        for (SysQcSamplingPlanDetail detail : details) {
        	//这个地方应该拿栈板管理的 g_sn_status 表的数量
            if (count >= detail.getMinLotSize() && count <= detail.getMaxLotSize()) {
                //抽样数量比批次数大就全检
                sum = Math.min(size, detail.getSampleSize());
                break;
            }
        }
		gQcLot.setSamplingSize(sum);
        //查最新一条完成检验批次的检验等级,如没有设为正常
        GQcLot gQcLot1 = gQcLotMapper.selectOne(Wrappers.<GQcLot>lambdaQuery()
                .eq(GQcLot::getPartId, gWoBase.getPartId())
                .orderByDesc(GQcLot::getEndTime).last("limit 1"));
        if(gQcLot1 == null) {
            gQcLot.setSamplingLevel("0");
        }else {
            gQcLot.setSamplingLevel(gQcLot1.getSamplingLevel());
        }
        gQcLot.setSamplingSize(sum);
        gQcLotMapper.insert(gQcLot);
    }

	@Override
	public R batchApproval1(FinalApprovalBean req) throws Exception {
    	String workOrder = req.getWorkOrder();
		List<Map> workList  =getgWoBaseMapper.getPkspecByWorkorder(workOrder);
		if(null !=workList && workList.size()>0){
			int routeId = (int)workList.get(0).get("routId");
			String processId = req.getProcessId();
			Map map = new HashMap();
			map.put("routeId",routeId);
			map.put("processId",processId);
			List<Map> list = sysRouteDetailMapper.getNextProcessId(map);
			if(null !=list && list.size()>0){
				String nextProcessId = (String) list.get(0).get("nextProcessId");
				//获取数量
				map.put("workOrder",workOrder);
				map.put("nextProcessId",nextProcessId);
				int total =sysRouteDetailMapper.getGSnStatusCout(map);

				LocalDateTime now = LocalDateTime.now();
				DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
				String startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
				String endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
				int size = gQcLotMapper.selectList(Wrappers.<GQcLot>lambdaQuery().between(GQcLot::getStartTime, startTime, endTime)).size();
				LocalDate now1 = LocalDate.now();
				DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyyMMdd");
				String format = dateTimeFormatter1.format(now1);
				String formattedNumber = String.format("%04d", size);
				String qcNo = format + formattedNumber;

				GQcLot gQcLot = new GQcLot();
				gQcLot.setQcLotno(qcNo);
				gQcLot.setWorkOrder(workOrder);
				gQcLot.setStartTime(LocalDateTime.now());
				GWoBase gWoBase = gWoBaseMapper.selectOne(Wrappers.lambdaQuery(GWoBase.class)
						.eq(GWoBase::getWorkOrder, workOrder)
						.last("LIMIT 1"));
				gQcLot.setPartId(gWoBase.getPartId());
				//途程
				gQcLot.setRouteId(gWoBase.getRouteId());


				//查最新一条完成检验批次的检验等级,如没有设为正常
//				List<GQcLot> qcList = gQcLotMapper.selectList(Wrappers.<GQcLot>lambdaQuery()
//						.eq(GQcLot::getWorkOrder, gWoBase.getWorkOrder())
//						.orderByDesc(GQcLot::getEndTime).last("limit 3"));
//				if(null  == qcList) {
//					gQcLot.setSamplingLevel("0");
//				}else {
//					gQcLot.setSamplingLevel(qcList.get(0).getSamplingLevel());
//				}

				String level = getSamplingLevel(gWoBase.getPartId(),gWoBase.getWorkOrder());

				//样本数
				//查料号和抽验计划  应该先判断等级 再查抽验数量设置
				SysPartIqcVendorRuleEntity ruleEntity = vendorRuleMapper.selectOne(Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
						.eq(SysPartIqcVendorRuleEntity::getPartId, gWoBase.getPartId()));
				Integer samplingId = ruleEntity.getSamplingId();
				List<SysQcSamplingPlanDetail> details = planDetailMapper.selectList(Wrappers.lambdaQuery(SysQcSamplingPlanDetail.class)
						.eq(SysQcSamplingPlanDetail::getSamplingId, samplingId).eq(SysQcSamplingPlanDetail::getSamplingLevel,level));
				int sum = 0;
				for (SysQcSamplingPlanDetail detail : details) {
					//这个地方应该拿栈板管理的 g_sn_status 表的数量
					if (total >= detail.getMinLotSize() && total <= detail.getMaxLotSize()) {
						//抽样数量比批次数大就全检
						sum = Math.min(total, detail.getSampleSize());
						break;
					}
				}
				gQcLot.setSamplingLevel(level);
				gQcLot.setSamplingPlanId(samplingId);
				gQcLot.setQcType("3");
				gQcLot.setSamplingSize(sum);
				gQcLot.setLotSize(total);
				gQcLot.setProcessId(Integer.parseInt(nextProcessId));
				gQcLotMapper.insert(gQcLot);
				map.put("qcLotNo",gQcLot.getQcLotno());
				map.put("nextProcessId",Integer.parseInt(nextProcessId));
				gQcLotMapper.updateGSnStatusQcNo(map);
			}else{
				throw new Exception("没有下个制程节点，不需要结批！");
			}
		}else{
			throw new Exception("结批绑定错误，请联系管理员！");
		}
		return null;
	}


	public String  getSamplingLevel(int partId,String workOrder) throws Exception {
		SysPartIqcVendorRuleEntity ruleEntity = vendorRuleMapper.selectOne(Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
				.eq(SysPartIqcVendorRuleEntity::getPartId, partId));
		if(null == ruleEntity){
			throw  new Exception("产品未配置抽检规则！！");
		}
		int samplingRuleId= ruleEntity.getSamplingRuleId();

		List<SysQcSamplingRuleDetail> details = ruleDetailMapper.selectList(Wrappers.lambdaQuery(SysQcSamplingRuleDetail.class)
				.eq(SysQcSamplingRuleDetail::getSamplingRuleId, samplingRuleId));
		if(null ==details||details.size()==0){
			throw  new Exception("产品未配置抽检规则！！");
		}

		//获取最后一条抽检数据的 等级 没有等级设为正常
		List<GQcLot> qcList = gQcLotMapper.selectList(Wrappers.<GQcLot>lambdaQuery()
				.eq(GQcLot::getWorkOrder, workOrder)
				.orderByDesc(GQcLot::getEndTime).last("limit 1"));
		String lastSamplingLevel ="0";
		if(null  == qcList ||qcList.size()==0) {
			lastSamplingLevel ="0";
		}else {
			lastSamplingLevel =qcList.get(0).getSamplingLevel();
		}

		//根据等级和配置的抽验规则判断是否用原等级还是下一个等级
		for(SysQcSamplingRuleDetail ruleDetail :details){
			String samplingLevel = ruleDetail.getSamplingLevel();
			if(lastSamplingLevel.equals(samplingLevel)) {
				int continueCnt= ruleDetail.getContinueCnt(); //连续批次
				int rejectCnt = 0;
				if(null != ruleDetail.getRejectCnt()){
					rejectCnt =ruleDetail.getRejectCnt();//批退次数
				}

				int rejectCount = 0;
				int passCnt =0;
				if(null != ruleDetail.getPassCnt()){
					passCnt =ruleDetail.getPassCnt();//允收次数
				}

				int passCouint = 0;
				List<GQcLot> continueQcList = gQcLotMapper.selectList(Wrappers.<GQcLot>lambdaQuery()
						.eq(GQcLot::getWorkOrder, workOrder)
						.orderByDesc(GQcLot::getEndTime).last("limit "+continueCnt));
				if(null !=continueQcList&& continueQcList.size()>0){
					for(GQcLot qcLot : continueQcList){
						if(StringUtil.isEmpty(qcLot.getQcResult())){
							continue;
						}
						if("0".equals(qcLot.getQcResult())){
							passCouint =passCouint+1;
						}
						if("1".equals(qcLot.getQcResult())){
							rejectCount=rejectCount+1;
						}
					}
				}else{
					return "0";
				}
				if(rejectCount>=rejectCnt&& passCnt==0){
					return  ruleDetail.getNextSamplingLevel();
				}else if(passCouint>=passCnt &&rejectCnt==0){
					return  ruleDetail.getNextSamplingLevel();
				}else{
					return  ruleDetail.getSamplingLevel();
				}
			}
		}
		return  "0";
	}

	@Override
	public R getSnStatusByCondition(QuerySnStatusBean req) {
    	Map paramMap = new HashMap();
    	String queryType =req.getQueryType();
		switch (queryType) {
			case "1":
				paramMap.put("qcNo",req.getQueryTypeValue());
				break;
			case "2":
				paramMap.put("workorder",req.getQueryTypeValue());
				if(StringUtil.isNotEmpty(req.getPdlineId())){
					paramMap.put("pdlineId",req.getPdlineId());
				}
				if(StringUtil.isNotEmpty(req.getProcessId())){
					paramMap.put("wipProcess",req.getProcessId());
				}
				break;
			case "3":
				paramMap.put("palletNo",req.getQueryTypeValue());
				break;
			case "4":
				paramMap.put("cartonNo",req.getQueryTypeValue());
				break;
			case "5":
				paramMap.put("boxNo",req.getQueryTypeValue());
				break;
			case "6":
				paramMap.put("serialNumber",req.getQueryTypeValue());
				break;

		}
		Map map = new HashMap();
    	List<Map> list = gWoBaseMapper.getSnStatusByCondition(paramMap);

		String firstName = "";
		String routeName = "";
		List<Map> processList =new ArrayList<>();
		if(null !=list && list.size()>0){
			int routeId= (int)list.get(0).get("routeId");
			processList= gWoBaseMapper.getprocessListByRouteId(routeId);
			if(null !=processList && processList.size()>0){
				Map  firstMap = processList.get(0);
				routeName =(String)firstMap.get("routeName");
				String firstId = String.valueOf(firstMap.get("nextProcessId"));
				//processList.remove(0);
				for(Map processMap : processList){
						String processId = String.valueOf(processMap.get("processId"));
						if(firstId.equals(processId)){
							firstName =(String)processMap.get("processName");
							processMap.put("flag",1);
						}
				}
			}
		}
		map.put("total",list.size());
		map.put("dataList",list);
		map.put("firstName",firstName);
		map.put("routeName",routeName);
		map.put("processList",processList);
		return R.ok(map);
	}

	@Override
	@Transactional
	public R submitRework(QuerySnStatusBean req) {
		R r =getSnStatusByCondition(req);
		List<Map> dataList =(List<Map>)((Map)r.getData()).get("dataList");
		if(null != dataList && dataList.size()>0){
			for(Map map : dataList){
				String serialNumber = (String)map.get("serialNumber");
				String qcFlag = req.getQcFlag();
				if(StringUtil.isNotEmpty(qcFlag)){
					gWoBaseMapper.removeQcNo(serialNumber);
				}
				String macFlag =req.getMacFlag();
				if(StringUtil.isNotEmpty(macFlag)){
					//解除绑定mac
					gWoBaseMapper.removeMacInfo(serialNumber);
				}

				String keypartFlag =req.getKeypartFlag();
				if(StringUtil.isNotEmpty(keypartFlag)){
					gWoBaseMapper.removeKeypart(serialNumber);
					gWoBaseMapper.removePartView(serialNumber);
				}
				String packagingType=req.getPackagingType();
				if(StringUtil.isNotEmpty(packagingType)){
					////1栈板 2 栈板外箱 3 栈板 外箱 彩盒
					Map paramMap = new HashMap();
					paramMap.put("serialNumber",serialNumber);
					if("1".equals(packagingType)){
						paramMap.put("PALLET_NO","1");
					}else if ("2".equals(packagingType)){
						paramMap.put("PALLET_NO","1");
						paramMap.put("CARTON_NO","1");
					}else{
						paramMap.put("PALLET_NO","1");
						paramMap.put("CARTON_NO","1");
						paramMap.put("BOX_NO","1");
					}
					gWoBaseMapper.removePackInfo(paramMap);
				}
				Map updateMap = new HashMap();
				remoteServiceMapper.insertGSnTravel(serialNumber);
				updateMap.put("serialNumber",serialNumber);
				if("0".equals(req.getReProcessId())){
					updateMap.put("processId",req.getNextProcessId());
					updateMap.put("nextProcessId","0");
				}else{
					updateMap.put("processId",req.getReProcessId());
					updateMap.put("nextProcessId",req.getNextProcessId());
				}
				updateMap.put("reworkNo",req.getReworkNo());
				gWoBaseMapper.updateGSnStatus(updateMap);
			}
		}
		return R.ok();
	}

	// 验证栈板关闭状态
    private void verifyPalletClosed(String palletNo) {
        if (StringUtils.isBlank(palletNo)) {
            throw new BusinessException("栈板号为空");
        }
        GPackPallet pallet = gPackPalletService.getById(palletNo);
        if (pallet == null || !CloseFlagEnum.Y.getCode().equals(pallet.getCloseFlag())) {
            throw new BusinessException("栈板未关闭: " + palletNo);
        }
    }

    // 验证外箱关闭状态
    private void verifyCartonClosed(String cartonNo) {
        if (StringUtils.isBlank(cartonNo)) {
            throw new BusinessException("外箱号为空");
        }
        GPackCarton carton = gPackCartonService.getOne(
                new LambdaQueryWrapper<GPackCarton>()
                        .eq(GPackCarton::getCartonNo, cartonNo)
        );
        if (carton == null || !CloseFlagEnum.Y.getCode().equals(carton.getCloseFlag())) {
            throw new BusinessException("外箱未关闭: " + cartonNo);
        }
    }

    // 验证内箱关闭状态
    private void verifyBoxClosed(String boxNo) {
        if (StringUtils.isBlank(boxNo)) {
            return; // 允许无内箱直接包装
        }
        GPackBox box = gPackBoxService.getOne(
                new LambdaQueryWrapper<GPackBox>()
                        .eq(GPackBox::getBoxNo, boxNo)
        );
        if (box == null || !CloseFlagEnum.Y.getCode().equals(box.getCloseFlag())) {
            throw new BusinessException("内箱未关闭: " + boxNo);
        }
    }

}
