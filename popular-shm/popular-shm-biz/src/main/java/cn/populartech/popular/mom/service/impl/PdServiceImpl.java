package cn.populartech.popular.mom.service.impl;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.mapper.PdServiceMapper;
import cn.populartech.popular.mom.mapper.RemoteServiceMapper;
import cn.populartech.popular.mom.remoteEntity.*;
import cn.populartech.popular.mom.service.PdaService;
import cn.populartech.popular.mom.util.WmsUtil;
import com.alibaba.excel.util.StringUtils;
import org.jsoup.internal.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PdServiceImpl implements PdaService {

	@Autowired
	private RemoteServiceMapper remoteServiceMapper;
	@Autowired
	private PdServiceMapper pdServiceMapper;

	private static Logger logger = LoggerFactory.getLogger(PdServiceImpl.class);
	@Override
	public ReturnEntity checkLogin(EmpEntity empEntity) {

		PasswordEncoder ENCODER = new BCryptPasswordEncoder();
//		String tenantId = empEntity.getTenantId();
		Map partMap = new HashMap();
		if(StringUtils.isEmpty(empEntity.getTenantId())){
			partMap.put("tenantId",1);
		}else{
			partMap.put("tenantId",empEntity.getTenantId());
		}
		partMap.put("userName",empEntity.getEmpNo());
		List userList = remoteServiceMapper.getUserByUserName(partMap);
		String msg = "OK";
		ReturnEntity entity = new ReturnEntity();
		if(null == userList || userList.size()==0){
			msg ="NG:系统无此员工，请确认员工号是否正常";
			entity.setMsg(msg);
			entity.setCode("NG");
			return entity;
		}
		Map userMap = (Map)userList.get(0);
		if (!ENCODER.matches(empEntity.getPassWord(), (String)userMap.get("password"))) {
			logger.info("原密码错误:{}", empEntity.getEmpNo()+"||"+empEntity.getPassWord());
			msg = "NG:密码错误";
			entity.setMsg(msg);
			entity.setCode("NG");
			return entity;
		}
		entity.setMsg(msg);
		entity.setCode("OK");
		entity.setData(userList.get(0));
		return entity;
	}

	@Override
	public List loadFactory() {
		return pdServiceMapper.loadFactory();
	}

	@Override
	public List loadMachine(MachinetypeEntity machinetypeEntity) {
		return pdServiceMapper.loadMachine();
	}

	@Override
	public List loadMachineType() {

		return pdServiceMapper.loadMachineType();
	}

	@Override
	public List loadMsl(MslEntity mslEntity) {
		String status = mslEntity.getStatus();
		Map paramMap = new HashMap();
		paramMap.put("pdlineId",mslEntity.getPdlineId());
		List statusList = new ArrayList();
		if ("SMTLOAD".equals(status.toUpperCase())) {
			statusList.add("SMTCREATE");
			statusList.add("SMTLOADING");
		} else{
			statusList.add("SMTLOADOK");
			statusList.add("SMTLOADING");
		}

		if (StringUtils.isEmpty(mslEntity.getSTrev()))
		{
			paramMap.put("strev",mslEntity.getSTrev());
		}
		paramMap.put("statusList",statusList);
		return pdServiceMapper.loadMsl(paramMap);
	}

	@Override
	public List checkMsl(MslEntity mslEntity) {
		String woSequence  =mslEntity.getSTrev();
		return pdServiceMapper.checkMsl(woSequence);
	}

	@Override
	public List loadMsldetail(MslEntity mslEntity) {
		String woSequence  =mslEntity.getWoSequence();
		return pdServiceMapper.loadMsldetail(woSequence);
	}

	@Override
	public List loadPdline(PdlineEntity pdlineEntity) {

		Map paramMap = new HashMap();
		paramMap.put("factoryId",pdlineEntity.getFactoryId());

		return pdServiceMapper.loadPdline(paramMap);
	}

	@Override
	public ReturnEntity changeCheckFeeder(SmtEntity smtEntity) {
		Map paramMap = new HashMap();
		paramMap.put("feederNo",smtEntity.getSTrev());
		paramMap.put("woSequence",smtEntity.getWoSequence());
		List feederList = pdServiceMapper.getFeederByFeederNo(paramMap);
		ReturnEntity entity = new ReturnEntity();
		if(null == feederList ||feederList.size()==0){
			entity.setCode("NG");
			entity.setMsg("NG:飞达错误！");
			return entity;
		}
		String  sValue = (String )((Map)feederList.get(0)).get("reel_no");
		List partList=  pdServiceMapper.getPartIdByReelNO(sValue);
		if(null == partList || partList.size()==0){
			entity.setCode("NG");
			entity.setMsg("NG:part_id 为0 ！");
		}else{
			String  partNo = pdServiceMapper.getPartNoByPartId((int)((Map)partList.get(0)).get("PART_ID"));
			entity.setCode("OK");
			entity.setMsg(partNo);
		}
		return entity;
	}

	@Override
	public ReturnEntity changeCheckReel(SmtEntity smtEntity) {
		String strve = smtEntity.getSTrev();
		if(null != strve && strve.contains(",")){
			strve= WmsUtil.formatReelNo(strve);
		}
		ReturnEntity entity = new ReturnEntity();
		checkReelhold(strve,entity);
		if("NG".equals(entity.getCode())){
			return  entity;
		}
		checkReelload(strve,entity);
		if("NG".equals(entity.getCode())){
			return  entity;
		}

		checkPartHold(strve,entity);
		if("NG".equals(entity.getCode())){
			return  entity;
		}
		//todo
		checkChangeInMsl(strve,smtEntity,entity);
		if("NG".equals(entity.getCode())){
			return  entity;
		}
		return entity;
	}

	@Override
	@Transactional
	public ReturnEntity changeSmtLoad(SmtEntity smtEntity) {

		ReturnEntity entity = new ReturnEntity();
		List<Map> terminalList = pdServiceMapper.getSysTerminal(smtEntity.getTerminalId());
		if(null == terminalList||terminalList.size()<=0){
			entity.setCode("NG");
      		entity.setMsg("NG:站点错误！");
      		return entity;
		}
		Map paramMap = new HashMap();
		paramMap.put("woSequence",smtEntity.getWoSequence());
		paramMap.put("feederNo",smtEntity.getFeederNo());
		List<Map> feederList = pdServiceMapper.getFeederByFeederNo(paramMap);
		if(null == feederList || feederList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("NG:飞达错误！");
			return entity;
		}
		if("END".equals(smtEntity.getSTrev())){
			entity.setCode("NG");
			entity.setMsg("NG:站位"+smtEntity.getSTrev()+"不存在！");
			return entity;
		}
		String reelNo =(String)feederList.get(0).get("reel_no");
		Map queryMap = new HashMap();
		queryMap.put("woSequence",smtEntity.getWoSequence());
		queryMap.put("stationNo",smtEntity.getSTrev());
		int detailNum = pdServiceMapper.getgWoMslDetailNumer(paramMap);
		if(detailNum ==0){
			entity.setCode("NG");
			entity.setMsg("NG:站位"+smtEntity.getSTrev()+"不存在！");
			return  entity;
		}

		Map map = new HashMap();
		map.put("reelNo",reelNo);
		map.put("woSequence",smtEntity.getWoSequence());
		map.put("stationNo",smtEntity.getSTrev());
		List<Map> smtList = pdServiceMapper.getGSmtStatusByReelNo(map);
		List<Map> mterialList = pdServiceMapper.getgmaterialByreelno(smtEntity.getReelNo());
		int partId = (int)mterialList.get(0).get("PART_ID");
		int itemPartId = (int)smtList.get(0).get("ITEM_PART_ID");
		String msg = spSmtloadChkPartref(smtEntity.getWoSequence(),partId,smtEntity.getSTrev(),itemPartId);
		if(!"OK".equals(msg)){
			entity.setCode("NG");
			entity.setMsg(msg);
			return  entity;
		}
		Map updateMap = new HashMap();
		updateMap.put("reelNo",reelNo);
		updateMap.put("stationNo",smtEntity.getSTrev());
		updateMap.put("scanPartId",itemPartId);
		updateMap.put("itemPartId",partId);
		updateMap.put("status","CHANGEKP");
		updateMap.put("dateCode",mterialList.get(0).get("DATECODE"));
		updateMap.put("vendorId",mterialList.get(0).get("VENDOR_ID"));
		updateMap.put("reelQtY",mterialList.get(0).get("REEL_QTY"));
		updateMap.put("lotNo",mterialList.get(0).get("lot"));
		updateMap.put("empId",smtEntity.getEmpId());
		updateMap.put("outEmpId",smtEntity.getEmpId());
		updateMap.put("pdlineId",terminalList.get(0).get("PDLINE_ID"));
		updateMap.put("stageId",terminalList.get(0).get("STAGE_ID"));
		updateMap.put("processId",terminalList.get(0).get("PROCESS_ID"));
		updateMap.put("terminalId",smtEntity.getTerminalId());
		updateMap.put("reelNo",reelNo);
		updateMap.put("woSequence",smtEntity.getWoSequence());
		updateMap.put("stationNo",smtEntity.getSTrev());
		pdServiceMapper.insertGSmtTravel(updateMap);
		pdServiceMapper.updateGSmtStatus(updateMap);
		entity.setCode("OK");
		entity.setMsg("换料成功");
		return entity;
	}



	@Override
	public List loadSmtdetail(MslEntity mslEntity) {
		String woSequence = mslEntity.getWoSequence();
		return pdServiceMapper.getSmtDteailByWosequence(woSequence);
	}

	@Override
	public ReturnEntity checkReel(SmtEntity smtEntity) {
		ReturnEntity entity = checkSmtReel(smtEntity);
		if("NG".equals(entity.getCode())){
			return entity;
		}
		//
		checkPartInMsl(smtEntity.getSTrev(),smtEntity.getWoSequence(),entity);
		if("NG".equals(entity.getCode())){
			return  entity;
		}
		Map map = new HashMap();
		map.put("reelNo",smtEntity.getSTrev());
		map.put("woSequence",smtEntity.getWoSequence());
		List<Map> smtList = pdServiceMapper.getGSmtStatusByReelNo(map);
		if(null ==smtList || null ==smtList.get(0).get("STATION_NO")){
			entity.setCode("NG");
			entity.setMsg("NG:料卷"+smtEntity.getSTrev()+"不在此料站表");
		}
		Map insertMap = new HashMap();
		insertMap.put("woSequence",smtEntity.getWoSequence());
		insertMap.put("reelNo",smtEntity.getSTrev());
		insertMap.put("stationNo",smtList.get(0).get("STATION_NO"));
		insertMap.put("pdlineId",smtList.get(0).get("PDLINE_ID"));
		insertMap.put("stageId",smtList.get(0).get("STAGE_ID"));
		insertMap.put("processId",smtList.get(0).get("PROCESS_ID"));
		insertMap.put("terminalId",smtList.get(0).get("TERMINAL_ID"));
		insertMap.put("feederNo",smtList.get(0).get("FEEDER_NO"));
		Map partMap = new HashMap();
		if(StringUtils.isEmpty(smtEntity.getTerminalId())){
			partMap.put("tenantId",1);
		}else{
			partMap.put("tenantId",smtEntity.getTerminalId());
		}
		partMap.put("userName",smtEntity.getEmpNo());
		List<Map> userList = remoteServiceMapper.getUserByUserName(partMap);
		if(null!=userList && userList.size()>0){
			insertMap.put("userId",userList.get(0).get("user_id"));
			insertMap.put("tenantId",userList.get(0).get("tenant_id"));
		}else{
			insertMap.put("userId",0);
			insertMap.put("tenantId",0);
		}
		pdServiceMapper.insertGSmtCheck(insertMap);
		entity.setCode("OK");
		entity.setMsg("OK");
		return entity;
	}



	@Override
	public ReturnEntity checkSmtReel(SmtEntity smtEntity) {

		String strve = smtEntity.getSTrev();
		if(null != strve && strve.contains(",")){
			strve= WmsUtil.formatReelNo(strve);
		}
		ReturnEntity entity = new ReturnEntity();
//		checkReelhold(strve,entity);
//		if("NG".equals(entity.getCode())){
//			return  entity;
//		}
//		checkReelload(strve,entity);
//		if("NG".equals(entity.getCode())){
//			return  entity;
//		}
		List materList = 	pdServiceMapper.getGMateralByReelno(strve);
		if(null != materList && materList.size()>0){
			entity.setCode("OK");
			entity.setMsg("OK！");
			return entity;
		}else{
			entity.setCode("NG");
			entity.setMsg("此料卷未上料！");
			return entity;
		}
	//	checkPartHold(strve,entity);
//		if("NG".equals(entity.getCode())){
//			return  entity;
//		}
//		checkPartInMsl(strve,smtEntity.getWoSequence(),entity);
//		if("NG".equals(entity.getCode())){
//			return  entity;
//		}

	}
	@Override
	public ReturnEntity checkStation(SmtEntity smtEntity){
		String woSequence =smtEntity.getWoSequence();
		String stationNo =smtEntity.getSTrev();
		Map paramMap = new HashMap();
		paramMap.put("woSequence",woSequence);
		paramMap.put("reelNo",smtEntity.getReelNo());
		paramMap.put("stationNo",stationNo);
		List<Map> statusList = pdServiceMapper.getGSmtStatusByReelNo(paramMap);
		ReturnEntity entity  = new ReturnEntity();
		if(null != statusList && statusList.size()>0){
			Map updateMap =new HashMap();
			updateMap.put("userId",smtEntity.getEmpId());
			updateMap.put("woSequence",woSequence);
			updateMap.put("reelNo",smtEntity.getReelNo());
			updateMap.put("stationNo",stationNo);
			pdServiceMapper.updateGSmtStatusCheckEmp(updateMap);
			entity.setCode("OK");
			entity.setMsg("OK！");
			return entity;
		}else{
			entity.setCode("NG");
			entity.setMsg("此料不在此站位！");
			return  entity;
		}
	}

	public ReturnEntity checkStation1(SmtEntity smtEntity) {
		System.out.println("11111");
		String trev = smtEntity.getSTrev();
		ReturnEntity entity = new ReturnEntity();
		if("END".equals(trev)){
			entity.setCode("NG");
			entity.setMsg("NG:站位"+trev+"不存在！");
			return  entity;
		}
		String woSequence = smtEntity.getWoSequence();
		Map paramMap = new HashMap();
		paramMap.put("woSequence",woSequence);
		paramMap.put("stationNo",trev);
		int detailNum = pdServiceMapper.getgWoMslDetailNumer(paramMap);
		if(detailNum ==0){
			entity.setCode("NG");
			entity.setMsg("NG:站位"+trev+"不存在！");
			return  entity;
		}
		String reelNo = smtEntity.getReelNo();
		paramMap.put("reelNo",reelNo);
		List<Map> itemPartList = pdServiceMapper.getItemPartIdFromGSmtStatus(paramMap);
		List<Map> terialList = pdServiceMapper.getgmaterialByreelno(reelNo);
		int partId =(int)terialList.get(0).get("PART_ID");
		int pItemPartId =0;
		String msg = spSmtloadChkPartref(woSequence,partId,trev,pItemPartId);
		if(!"OK".equals(msg)){
			entity.setCode("NG");
			entity.setMsg(msg);
			return  entity;
		}
		int userid = 0;
		if(StringUtils.isEmpty(smtEntity.getEmpNo())){
			Map partMap = new HashMap();
			if(StringUtils.isEmpty(smtEntity.getTerminalId())){
				partMap.put("tenantId",1);
			}else{
				partMap.put("tenantId",smtEntity.getTerminalId());
			}
			partMap.put("userName",smtEntity.getEmpNo());
			List<Map> userList = remoteServiceMapper.getUserByUserName(partMap);
			userid = (Integer) userList.get(0).get("user_id");
		}
		Map updateMap = new HashMap();
		updateMap.put("woSequence",woSequence);
		updateMap.put("stationNo",trev);
		updateMap.put("reelNo",reelNo);
		pdServiceMapper.updateGSmtStatus(updateMap);
		pdServiceMapper.insertGSmtTravel(updateMap);
		//todo  SP_SMTLOAD_CHECK_STATION    UPDATE popularx.G_SMT_STATUS
		List statusList = pdServiceMapper.getItemPartIdFromGSmtStatus(updateMap);
		if(null !=statusList && statusList.size()>0){
			updateMap.put("userId",userid);
			pdServiceMapper.updateGSmtStatusCheckEmp(updateMap);
		}
		entity.setMsg("OK");
		entity.setCode("OK:上料正确！");
		return entity;
	}

	@Override
	public ReturnEntity checkOldFeeder(SmtEntity smtEntity) {
		String woSequence = smtEntity.getWoSequence();
		String feederNo =smtEntity.getFeederNo();

		Map paramMap = new HashMap();
		paramMap.put("woSequence",woSequence);
		paramMap.put("feederNo",feederNo);
		List<Map> feederList = pdServiceMapper.getFeederByFeederNo(paramMap);
		ReturnEntity entity = new ReturnEntity();
		if(null!=feederList && feederList.size()>0){
			entity.setCode("OK");
			entity.setMsg("OK:"+"飞达所在站位为:"+feederList.get(0).get("station_no"));
		}else{
			entity.setCode("NG");
			entity.setMsg("NG:飞达错误！");
		}
		return entity;
	}

	@Override
	public ReturnEntity checkNewFeeder(SmtEntity smtEntity) {
		List feederList = pdServiceMapper.getFeeder(smtEntity.getNewfeederNo());
		ReturnEntity entity = new  ReturnEntity();
		if(null ==feederList || feederList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("NG:飞达"+smtEntity.getFeederNo()+"不存在");
			return entity;
		}
		//检查飞达是否上线
		List<Map> onlineList = pdServiceMapper.checkFeedOnline(smtEntity.getNewfeederNo());
		if(null !=onlineList && onlineList.size()>0&& null !=onlineList.get(0).get("wo_sequence")){
			entity.setCode("NG");
			entity.setMsg("NG:飞达"+smtEntity.getFeederNo()+"已上线!");
			return entity;
		}
		entity.setCode("OK");
		entity.setMsg("OK!");
		return entity;
		//检查旧飞达站位
//		Map paramMap = new HashMap();
//		paramMap.put("woSequence",smtEntity.getWoSequence());
//		paramMap.put("feederNo",smtEntity.getNewfeederNo());
//		List<Map> stationList = pdServiceMapper.getStationNoByFeederNo(paramMap);
//		if(null!= stationList&&stationList.size()>0){
//			entity.setCode("OK");
//			entity.setMsg("OK,飞达所在站位为："+stationList.get(0).get("station_no"));
//			return entity;
//		}else{
//			entity.setCode("NG");
//			entity.setMsg("NG,飞达所在站位错误");
//			return entity;
//		}

	}

	@Override
	@Transactional
	public ReturnEntity changeFeeder(SmtEntity smtEntity) {
		String terminalId =smtEntity.getTerminalId();
		List<Map> terimalList =pdServiceMapper.getSysTerminal(terminalId);
		ReturnEntity entity = new  ReturnEntity();
		if(null ==terimalList ||terimalList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("NG:站点错误！");
			return entity;
		}
		String strev = smtEntity.getSTrev();
		if("END".equals(strev)){
			entity.setCode("NG");
			entity.setMsg("NG:站位"+strev+"不存在！");
			return entity;
		}


		String woSequence =smtEntity.getWoSequence();
		String stationNo = smtEntity.getSTrev();
		String feederNo=smtEntity.getFeederNo();
		Map insertMap  = new HashMap();
		insertMap.put("feederNo",feederNo);
		insertMap.put("woSequence",woSequence);
		insertMap.put("stationNo",stationNo);
		pdServiceMapper.insertGSmtTravelByFeederNo(insertMap);

		Map partMap = new HashMap();
		if(StringUtils.isEmpty(smtEntity.getTerminalId())){
			partMap.put("tenantId",1);
		}else{
			partMap.put("tenantId",smtEntity.getTerminalId());
		}
		partMap.put("userName",smtEntity.getEmpNo());
		List<Map> userList = remoteServiceMapper.getUserByUserName(partMap);
		int userid = (Integer) userList.get(0).get("EMPID");
		Map updateMap = new HashMap();
		updateMap.put("feederNoNew",smtEntity.getNewfeederNo());
		updateMap.put("stationNo",stationNo);
		updateMap.put("empId",userid);
		updateMap.put("pdlineId",terimalList.get(0).get("PDLINE_ID"));
		updateMap.put("stageId",terimalList.get(0).get("STAGE_ID"));
		updateMap.put("processId",terimalList.get(0).get("PROCESS_ID"));
		updateMap.put("terminalId",terminalId);
		updateMap.put("feederNo",feederNo);
		updateMap.put("woSequence",woSequence);
		pdServiceMapper.updateGSmtStatusByFeedNo(updateMap);
		pdServiceMapper.insertSysFeederHt(updateMap);

		Map statusMap = new HashMap();
		statusMap.put("status","D");
		statusMap.put("userId",userid);
		statusMap.put("feederNo",feederNo);
		pdServiceMapper.updateFeederStatus(statusMap);
		statusMap.put("status","U");
		statusMap.put("feederNo",smtEntity.getNewfeederNo());
		pdServiceMapper.updateFeederStatus(statusMap);

		entity.setCode("OK");
		entity.setMsg("切换成功");
		return entity;
	}

	@Override
	public ReturnEntity loadTerminal(TerminalEntity terminalEntity) {
		String factoryId = terminalEntity.getFactoryId();
		String pdlineId =terminalEntity.getPdlineId();
		Map paramMap = new HashMap();
		paramMap.put("factoryId",factoryId);
		paramMap.put("pdlineId",pdlineId);
		List<Map> terminalList =  pdServiceMapper.loadTerminal(paramMap);
		ReturnEntity entity = new  ReturnEntity();
		if(null == terminalList ||  terminalList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("Not Found Terminal!");
		}else{
			entity.setCode("OK");
			entity.setMsg("ok");
			entity.setData(terminalList);
		}
		return entity;
	}

	@Override
	public ReturnEntity downLoadtool(TerminalEntity terminalEntity) {
		List toolList = pdServiceMapper.getStencilAndScraperlistByTerminalId(terminalEntity.getTerminalId());
		ReturnEntity entity = new ReturnEntity();
		if(null == toolList || toolList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("站点还没上治具!");
		}else{
			entity.setCode("OK");
			entity.setMsg("OK");
			entity.setData(toolList);
		}
		return entity;
	}

	@Override
	public ReturnEntity loadTool(ToolEntity toolEntity) {
		String  trev= toolEntity.getSTrev();
		Map isMap = isStencilOrScrap(toolEntity);
		ReturnEntity entity = new ReturnEntity();
		if(isMap.containsKey("code") || !isMap.containsKey("flag") ){
			entity.setCode((String)isMap.get("code"));
			entity.setMsg((String)isMap.get("msg"));
			return  entity;
		}
//		if(!isMap.containsKey("flag")){
//
//		}
		String flag = (String)isMap.get("flag");
		if("1".equals(flag)){
			//刮刀
			List<Map> placeList = pdServiceMapper.getPlaceByTerminalId(toolEntity.getSTerminalid());
			int lineId = (int)placeList.get(0).get("PDLINE_ID");
			int stageId = (int)placeList.get(0).get("STAGE_ID");
			int processId = (int)placeList.get(0).get("PROCESS_ID");
			String scraperCode = toolEntity.getSTrev();

			int count = pdServiceMapper.getGScraperLoadCount(lineId);
			if(count>2){
				entity.setCode("NG");
				entity.setMsg("NG：这条线已上片刮刀！");
				return  entity;
			}else{
				List<Map> scraperList = pdServiceMapper.getSysScraperByScraperCode(scraperCode);
				int scraperId = (int)scraperList.get(0).get("SCRAPER_ID");
				int userCount = ((Long)scraperList.get(0).get("userCount")).intValue();
				List<Map> loadList = pdServiceMapper.getGScraperLoad(scraperId);
				if(null!=loadList && loadList.size()>0){
					int totalCount = ((Long)loadList.get(0).get("totalCount")).intValue();
					String status = (String) loadList.get(0).get("STATUS");
					if(userCount>0 && userCount>totalCount){
						entity.setCode("NG");
						entity.setMsg("NG：刮刀"+scraperCode+"已达到使用寿命");
						return  entity;
					}
					if("L".equals(status)){
						entity.setCode("NG");
						entity.setMsg("NG：刮刀"+scraperCode+"已上线");
						return  entity;
					}
					if(!"C".equals(status)){
						entity.setCode("NG");
						entity.setMsg("NG：刮刀"+scraperCode+"未清洗");
						return  entity;
					}
					Map map = new HashMap();
					map.put("workOrder",toolEntity.getSWo());
					map.put("pdlineId",lineId);
					map.put("stageId",stageId);
					map.put("processId",processId);
					map.put("terminalId",toolEntity.getSTerminalid());
					map.put("userId",toolEntity.getSEmpid());
					map.put("scraperId",scraperId);
					pdServiceMapper.isertScraperLoadHt(scraperId);
					pdServiceMapper.updateGScraperLoad(map);
				}else{
					Map map = new HashMap();
					map.put("workOrder",toolEntity.getSWo());
					map.put("pdlineId",lineId);
					map.put("stageId",stageId);
					map.put("processId",processId);
					map.put("terminalId",toolEntity.getSTerminalid());
					map.put("userId",toolEntity.getSEmpid());
					map.put("scraperId",scraperId);
					pdServiceMapper.insertGScraperLoad(map);
					pdServiceMapper.isertScraperLoadHt(scraperId);
				}
				entity.setCode("OK");
				entity.setMsg("ok：刮刀"+scraperCode+"上线成功");
				return  entity;
			}

		 }else{
			//钢板
			Map paramMap = new HashMap();
			paramMap.put("stencilCode",trev);
			paramMap.put("partId",toolEntity.getSPartid());
			List list = pdServiceMapper.checkStencilpart(paramMap);
			if(null == list || list.size()<=0){
				entity.setCode("NG");
				entity.setMsg("NG：工单使用的钢板错误！");
				return  entity;
			}
			List<Map> sideList = pdServiceMapper.getStencilSide(trev);
			String sideType = (String)sideList.get(0).get("side_type");
			if(!sideType.equals(toolEntity.getStencilSide())){
				entity.setCode("NG");
				entity.setMsg("NG：面别错误！");
				return  entity;
			}
			List<Map> placeList = pdServiceMapper.getPlaceByTerminalId(toolEntity.getSTerminalid());
			int lineId = (int)placeList.get(0).get("PDLINE_ID");
			int stageId = (int)placeList.get(0).get("STAGE_ID");
			int processId = (int)placeList.get(0).get("PROCESS_ID");

			List<Map> stencilList = pdServiceMapper.getSysStencil(trev);
			List<Map> loadList = pdServiceMapper.getGStencilLoad(lineId);
			int stencilId = (int)stencilList.get(0).get("STENCIL_ID");
			int usedCount = (int)stencilList.get(0).get("USEDCOUNT");
			int loadStencilId = (int)loadList.get(0).get("STENCIL_ID");
			if(stencilId!=loadStencilId){
				entity.setCode("NG");
				entity.setMsg("NG:钢网"+trev+"已在其他线");
				return  entity;
			}
			List<Map> loads = pdServiceMapper.getGStencilLoadByStencilId(stencilId);
			if(null != loads && loads.size()>0){
				//load表 有数据 判断钢网使用次数和是否在线
				int totalCount =((Long)loads.get(0).get("totalcount")).intValue();
				if(usedCount>0 && totalCount>usedCount){
					entity.setCode("NG");
					entity.setMsg("NG:钢网"+trev+"已达使用寿命！");
					return  entity;
				}
				String status = (String) loads.get(0).get("STATUS");
				if("L".equals(status)){
					entity.setCode("NG");
					entity.setMsg("NG:钢网"+trev+"已在线！");
					return  entity;
				}
				if("C".equals(status) ||"P".equals(status)){
					//load表 有数据 修改load表状态
					Map updateMap = new HashMap();
					updateMap.put("workOrder",toolEntity.getSWo());
					updateMap.put("pdlineId",lineId);
					updateMap.put("stageId",stageId);
					updateMap.put("processId",processId);
					updateMap.put("terminalId",toolEntity.getSTerminalid());
					updateMap.put("userId",toolEntity.getSEmpid());
					updateMap.put("partId",toolEntity.getSPartid());
					updateMap.put("stencilId",stencilId);
					pdServiceMapper.insertGStencilLoadHt(stencilId);
					pdServiceMapper.updateGStencilLoad(updateMap);
				}else {
					entity.setCode("NG");
					entity.setMsg("NG:钢网"+trev+"状态错误，未领用或清洗！");
					return  entity;
				}
			}else{
				//load表没有数据 第一次使用 直接 插入 然后改钢网表状态
				Map inputMap = new HashMap();
				inputMap.put("workOrder",toolEntity.getSWo());
				inputMap.put("pdlineId",lineId);
				inputMap.put("stageId",stageId);
				inputMap.put("processId",processId);
				inputMap.put("terminalId",toolEntity.getSTerminalid());
				inputMap.put("userId",toolEntity.getSEmpid());
				inputMap.put("partId",toolEntity.getSPartid());
				inputMap.put("stencilId",stencilId);
				pdServiceMapper.insertGStencilLoad(inputMap);
				pdServiceMapper.insertGStencilLoadHt(stencilId);
			}
			Map map = new HashMap();
			map.put("userId",toolEntity.getSEmpid());
			map.put("stencilId",stencilId);
			pdServiceMapper.updateSysStencilStatus(map);
			entity.setCode("OK");
			entity.setMsg("ok：钢网"+trev+"上线成功");
			return  entity;

		}


	}

	@Override
	public ReturnEntity toolUnload(ToolEntity toolEntity) {
		return null;
	}

	@Override
	public ReturnEntity loadCheckFeeder(SmtEntity smtEntity) {
		String strev = smtEntity.getSTrev();
		ReturnEntity entity = new ReturnEntity();
		if("END".equals(strev)){
			entity =loadEnd(smtEntity);
			if("NG".equals(entity.getCode())){
				return entity;
			}
		}
		List feederList = pdServiceMapper.getFeeder(smtEntity.getSTrev());
		if(null ==feederList || feederList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("NG:飞达"+smtEntity.getFeederNo()+"不存在");
			return entity;
		}
		//检查飞达是否上线
		List<Map> onlineList = pdServiceMapper.checkFeedOnline(smtEntity.getSTrev());
		if(null !=onlineList && onlineList.size()>0&& null !=onlineList.get(0).get("wo_sequence")){
			entity.setCode("NG");
			entity.setMsg("NG:飞达"+smtEntity.getSTrev()+"已上线!");
			return entity;
		}
		entity.setCode("OK");
		entity.setMsg("OK");
		return entity;
	}
	private ReturnEntity loadEnd (SmtEntity smtEntity){
		ReturnEntity entity = new ReturnEntity();
		List stationList = pdServiceMapper.getStationNoFromDetail(smtEntity.getWoSequence());
		if(null !=stationList && stationList.size()>0){
			entity.setCode("OK");
			entity.setMsg("OK");
			return  entity;
		}
		try{
			entity=spSmtLoadUpdateMslStatus(smtEntity.getWoSequence(),Integer.valueOf(smtEntity.getEmpId()),"SMTLOADOK");
			if("NG".equals(entity.getCode())){
				return entity;
			}
			pdServiceMapper.updateGSmtStatusInTime(smtEntity.getWoSequence());
		}catch (Exception e){
			entity.setCode("NG");
			entity.setMsg("NG:"+e.getMessage());
			return  entity;
		}
		entity.setCode("OK");
		entity.setMsg("OK");
		return  entity;
	}
	@Override
	public ReturnEntity loadCheckStation(SmtEntity smtEntity) {
		//String reelNo = WmsUtil.formatReelNo(smtEntity.getReelNo());
		String trev = smtEntity.getSTrev();
		String woSequence = smtEntity.getWoSequence();
		Map paramMap = new HashMap();
		paramMap.put("trev",trev);
		paramMap.put("woSequence",woSequence);
		int count1 = pdServiceMapper.getgSmtStatusNumber(paramMap);
		int count2 = pdServiceMapper.getgWoMslDetailNumer(paramMap);
		ReturnEntity entity = new ReturnEntity();
		entity.setCode("OK");
		entity.setMsg("OK");
		if(count2 == 0){
			entity.setCode("NG");
			entity.setMsg("NG:站位:"+trev+"不存在！");
		}
		if(count1>count2){
			entity.setCode("NG");
			entity.setMsg("NG:站位:"+trev+"已上料！");
		}
		return entity;
	}

	@Override
	@Transactional
	public ReturnEntity smtLoad(SmtEntity smtEntity) {
		String reelNo = smtEntity.getReelNo();
		if(reelNo.contains(",")){
			 reelNo = WmsUtil.formatReelNo(smtEntity.getReelNo());
		}
		ReturnEntity entity =new  ReturnEntity();

		smtEntity.setReelNo(reelNo);

		entity =loadCheckStation(smtEntity);
		if("NG".equals(entity.getCode())){
			return  entity;
		}
		List<Map> terminalList = pdServiceMapper.getSysTerminal(smtEntity.getTerminalId());
		if(null == terminalList || terminalList.size() ==0){
			entity.setCode("NG");
			entity.setMsg("NG:站点错误！");
			return  entity;
		}
		List<Map>mslList = pdServiceMapper.getGWoMsl(smtEntity.getWoSequence());
		List<Map>mslHtList = pdServiceMapper.getGWoMslHt((int)mslList.get(0).get("MACHINE_ID"));
		if(null!=mslHtList && mslHtList.size()>0){
			if(null ==mslHtList.get(0).get("WO_SEQUENCE") ) {
				entity.setCode("NG");
				entity.setMsg("WO MSL NOT CREATE！");
				return  entity;
			}
		}
		Map statusMap = new HashMap();
		statusMap.put("woSequnce",smtEntity.getWoSequence());
		statusMap.put("status","SMTCLEAR");
		int ctempcnt =pdServiceMapper.getMslCountByStatus(statusMap);
		if(1==ctempcnt){
			entity.setCode("NG");
			entity.setMsg("WO MSL IS SMTCLEAR！");
			return  entity;
		}
		if(!"SKIP".equals(smtEntity.getFeederNo())){
				List feederList = pdServiceMapper.getFeeder(smtEntity.getFeederNo());
				if(null ==feederList || feederList.size()<=0){
					entity.setCode("NG");
					entity.setMsg("NG:飞达"+smtEntity.getFeederNo()+"不存在");
					return entity;
				}
				//检查飞达是否上线
				List<Map> onlineList = pdServiceMapper.checkFeedOnline(smtEntity.getFeederNo());
				if(null !=onlineList && onlineList.size()>0&& null !=onlineList.get(0).get("wo_sequence")){
					entity.setCode("NG");
					entity.setMsg("NG:飞达"+smtEntity.getFeederNo()+"已上线!");
					return entity;
				}
		}

		List<Map> materialList = pdServiceMapper.getReelNoFromGMaterial(smtEntity.getReelNo());
		if(null == materialList.get(0).get("PART_ID")){
			entity.setCode("NG");
			entity.setMsg("NG:料卷"+smtEntity.getSTrev()+"不存在！");
			return entity;
		}

		Map paramMap = new HashMap();
		paramMap.put("trev",smtEntity.getSTrev());
		paramMap.put("partId", materialList.get(0).get("PART_ID"));
		int count1 = pdServiceMapper.getgSmtStatusNumber(paramMap);
		if(count1>0){
			entity.setCode("NG");
			entity.setMsg("NG:料号已上料！");
			return entity;
		}

		int count2 = pdServiceMapper.getgWoMslDetailNumer(paramMap);
		if(count2==0){
			count2 = pdServiceMapper.getgWoMslSubNum(paramMap);
		}
		if(count2==0){
			entity.setCode("NG");
			entity.setMsg("NG:站位"+smtEntity.getSTrev()+"不能上这个料");
			return entity;
		}

		Map partMap = new HashMap();
		if(StringUtils.isEmpty(smtEntity.getTerminalId())){
			partMap.put("tenantId",1);
		}else{
			partMap.put("tenantId",smtEntity.getTerminalId());
		}
		partMap.put("userName",smtEntity.getEmpNo());
		List<Map> userList = remoteServiceMapper.getUserByUserName(partMap);
		Map map = new HashMap();
		map.put("woSequence",smtEntity.getWoSequence());
		map.put("stationNo",smtEntity.getSTrev());
		map.put("itemPartId",materialList.get(0).get("PART_ID"));
		map.put("userId",userList.get(0).get("EMPID"));
		map.put("reelNo",smtEntity.getReelNo());
		map.put("pdlineId",terminalList.get(0).get("PDLINE_ID"));
		map.put("stageId",terminalList.get(0).get("STAGE_ID"));
		map.put("processId",terminalList.get(0).get("PROCESS_ID"));
		map.put("terminald",smtEntity.getTerminalId());
		map.put("status","LOADKP");
		map.put("scanPartId",materialList.get(0).get("PART_ID"));
		map.put("dateCode",materialList.get(0).get("DATECODE"));
		map.put("lotNo",materialList.get(0).get("LOT"));
		map.put("reelQty",materialList.get(0).get("REEL_QTY"));
		map.put("venorId",materialList.get(0).get("VENDOR_ID"));
		map.put("feederNo",smtEntity.getFeederNo());
		map.put("tenantId",userList.get(0).get("tenantId"));
		pdServiceMapper.insertGSmtStatus(map);
		Map insertMap = new HashMap();
		insertMap.put("feederNo","0");
		insertMap.put("feederNoNew",smtEntity.getFeederNo());
		pdServiceMapper.insertSysFeederHt(insertMap);
		Map feederMap = new HashMap();
		feederMap.put("status","U");
		feederMap.put("userId",userList.get(0).get("user_id"));
		feederMap.put("feederNo",smtEntity.getFeederNo());
		pdServiceMapper.updateFeederStatus(feederMap);

		String status = (String)mslList.get(0).get("STATUS");
		if("SMTCREATE".equals(status)){
			pdServiceMapper.updateGWoMslHt(smtEntity.getWoSequence());
			Map map3= new HashMap();
			map3.put("status","SMTLOADING");
			map3.put("createUserId",userList.get(0).get("user_id"));
			map3.put("woSequence",smtEntity.getWoSequence());
			pdServiceMapper.updateGwoMsl(map3);
			pdServiceMapper.insertGWoMslHt(smtEntity.getWoSequence());
		}

		int cnt1 =pdServiceMapper.getGSmtStatusNumber(smtEntity.getWoSequence());
		int cnt2=pdServiceMapper.getGWoMslDetailNumber(smtEntity.getWoSequence());
		if(cnt1>cnt2){
			Map cntMap = new HashMap();
			cntMap.put("status","Y");
			cntMap.put("machineId",mslList.get(0).get("MACHINE_ID"));
			//todo
			pdServiceMapper.updateGConveyerStatus(cntMap);
		}else{
			int cnt3= pdServiceMapper.getGConveyerStatusNumber((int)mslList.get(0).get("MACHINE_ID"));
			if(cnt3>0){
				Map cntMap = new HashMap();
				cntMap.put("status","N");
				cntMap.put("machineId",mslList.get(0).get("MACHINE_ID"));
				pdServiceMapper.updateGConveyerStatus(cntMap);
			}else{
				Map cntMap =new HashMap();
				cntMap.put("pdlineId",smtEntity.getPdlineId());
				cntMap.put("empId",userList.get(0).get("user_id"));
				cntMap.put("machineId",mslList.get(0).get("MACHINE_ID"));
				pdServiceMapper.insertGConveyerStatus(cntMap);
			}
		}
		entity =loadEnd(smtEntity);
		if("NG".equals(entity.getCode())){
			return entity;
		}

		entity.setMsg("OK:上料成功！");
		entity.setCode("OK");
		return entity;
	}

	@Override
	@Transactional
	public ReturnEntity smtClear(SmtEntity smtEntity) {
		List<Map> mslList = pdServiceMapper.selectGWoMsl(smtEntity.getSTrev());
		ReturnEntity entity = new ReturnEntity();
		if(null != mslList && mslList.size()>0){
					if(null ==mslList.get(0).get("WO_SEQUENCE")){
						entity.setCode("NG");
						entity.setMsg("M/C NOT LOAD");
						return entity;
					}
			List<Map> userList = remoteServiceMapper.getUserByUserId(Integer.valueOf(smtEntity.getEmpId()));
			Map paramMap = new HashMap();
			paramMap.put("userId",userList.get(0).get("user_id"));
			paramMap.put("woSequence",smtEntity.getSTrev());
			pdServiceMapper.updateGSmtStatusEmp(paramMap);
			pdServiceMapper.insertGSmtTravel(paramMap);
			pdServiceMapper.deleteFromGSmtStatus(smtEntity.getSTrev());

			Map feederMap = new HashMap();
			feederMap.put("status","D");
			feederMap.put("userId",userList.get(0).get("EMPID"));
			feederMap.put("woSequence",smtEntity.getSTrev());
			pdServiceMapper.updateFeederStatusByWoSequence(feederMap);
			pdServiceMapper.insertSysFeederHtByWoSequence(feederMap);
			spSmtLoadUpdateMslStatus(smtEntity.getSTrev(),Integer.valueOf(smtEntity.getEmpId()),"SMTCLEAR");
				}else{
					entity.setCode("NG");
					entity.setMsg("M/C NOT LOAD");
					return entity;
				}
		return null;
		}


	private ReturnEntity spSmtLoadUpdateMslStatus(String woSequence ,int empNo,String status){
		ReturnEntity entity  = new ReturnEntity();
		List<Map> userList = remoteServiceMapper.getUserByUserId(empNo);
		if(null == userList || userList.size()<=0){
			entity.setCode("NG");
			entity.setMsg("用户："+empNo+"错误！");
			return  entity;
		}
		Map updateMap = new HashMap();
		updateMap.put("status",status);
		updateMap.put("userId",userList.get(0).get("user_id"));
		updateMap.put("woSequence",woSequence);
		pdServiceMapper.updateGwoMsl(updateMap);

		if("SMTCLEAR".equals(status)){
			pdServiceMapper.insertGWoMslHtAndStatus(woSequence);
		}
		pdServiceMapper.insertGWoMslHt(woSequence);
		entity.setCode("OK");
		entity.setMsg("OK");
		return  entity;
	}

	private Map  isStencilOrScrap(ToolEntity toolEntity){
		String  trev= toolEntity.getSTrev();
		List<Map> scraperList = pdServiceMapper.getScraperByCode(trev);
		Map returnMap = new HashMap();
		if(null !=scraperList && scraperList.size()>0){
			//是刮刀
			returnMap.put("flag","1");
			if("S".equals(String.valueOf(scraperList.get(0).get("STATUS")))){
				returnMap.put("code","NG");
				returnMap.put("msg","NG:刮刀已报废！");
				return  returnMap;
			}
			if("Y".equals(String.valueOf(scraperList.get(0).get("ENABLED")))){
				returnMap.put("code","NG");
				returnMap.put("msg","NG:刮刀已禁用！");
				return  returnMap;
			}
			return  returnMap;
		}
		List<Map> stencilList = pdServiceMapper.getStencilByCode(trev);
		if(null != stencilList && stencilList.size()>0){
			//是钢板
			returnMap.put("flag","2");
			if("S".equals(String.valueOf(stencilList.get(0).get("STATUS")))){
				returnMap.put("code","NG");
				returnMap.put("msg","NG:钢板已报废！");
				return  returnMap;
			}
			if("Y".equals(String.valueOf(stencilList.get(0).get("ENABLED")))){
				returnMap.put("code","NG");
				returnMap.put("msg","NG:钢板已禁用！");
				return  returnMap;
			}
			return  returnMap;
		}
		returnMap.put("code","NG");
		returnMap.put("msg","NG:不是钢板、刮刀条码！");
		return  returnMap;

	}

	private String  spSmtloadChkPartref(String woSequence ,int partId,String stationNo ,int  pItemPartId){
		Map paramMap = new HashMap();
		paramMap.put("woSequence",woSequence);
		paramMap.put("partId",partId);
		paramMap.put("stationNo",stationNo);
		List<Map> detailList = pdServiceMapper.getItemPartIdFromGMsldetail(paramMap);
		if(null != detailList && detailList.size()>0){
			pItemPartId =(Integer) detailList.get(0).get("ITEM_PART_ID");
			if(pItemPartId==0){
				List<Map> subList = pdServiceMapper.getItemPartIdFromGMslSub(paramMap);
				pItemPartId =(Integer) subList.get(0).get("ITEM_PART_ID");
				if(pItemPartId ==0){
					Map map = new HashMap();
					map.put("woSequence",woSequence);
					map.put("partId",partId);
					List<Map> detailList1 = pdServiceMapper.getItemPartIdFromGMsldetail(map);
					pItemPartId =(Integer)detailList1.get(0).get("ITEM_PART_ID");
					if(pItemPartId ==0){
						return "PART NOT IN MSL";
					}
				}
			}
		}
		return "OK";
	}

	private void  checkReelhold(String strve,ReturnEntity returnEntity){
		List<Map> infoList = pdServiceMapper.getMaterialInfobyReelNo(strve);
	//	ReturnEntity returnEntity = new ReturnEntity();
		if(null==infoList || infoList.size()==0){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:未查出material");
			return ;
		}
		Map bean = (Map)infoList.get(0);
		if(null == bean.get("PART_NO")){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:料卷【',TREV,'】不存在！");
			return ;
		}
		int reelQty =(int)bean.get("REEL_QTY");
		if(reelQty<=0){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG 料卷【',TREV,'】已用完！");
			return ;
		}
		Map paramMap = new HashMap();
		paramMap.put("partId",bean.get("PART_ID"));
		paramMap.put("dateCode",bean.get("DATECODE"));
		paramMap.put("lotCode",bean.get("LOT"));
		paramMap.put("vendorId",bean.get("VENDOR_ID"));
		int count = pdServiceMapper.getIqcForbiddenCount(paramMap);
		if(count>0){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG 料卷【',TREV,'】被禁用！");
			return;
		}
		String  partNo = (String)bean.get("PART_NO");
		int lcrCount = pdServiceMapper.getSyslLcrBase(partNo);
		if(lcrCount>0){
			Map parammap= new HashMap();
			parammap.put("partNo",partNo);
			parammap.put("trev",strve);
			int testCount = pdServiceMapper.getGLcrTestCount(parammap);
			if(testCount ==0){
				returnEntity.setCode("NG");
				returnEntity.setMsg("NG 料卷【',TREV,'】LCR测试不通过！");
				return ;
			}
		}
		returnEntity.setCode("OK");
		returnEntity.setMsg("OK");
	}


	private void checkReelload(String strve,ReturnEntity returnEntity){
		Map map = new HashMap();
		map.put("reelNo",strve);
		List smtList = pdServiceMapper.getGSmtStatusByReelNo(map);
		if(null != smtList && smtList.size()>0){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:料盘已上料");
			return;
		}
		returnEntity.setCode("OK");
		returnEntity.setMsg("OK");
	}

	private void checkPartHold(String strve,ReturnEntity returnEntity){
			List materList = 	pdServiceMapper.getGMateralByReelno(strve);
			if(null != materList && materList.size()>0){
				returnEntity.setCode("NG");
				returnEntity.setMsg("NG:此料已上料！");
				return;
			}
		returnEntity.setCode("OK");
		returnEntity.setMsg("OK");
	}

	private void checkChangeInMsl(String strve,SmtEntity smtEntity,ReturnEntity returnEntity){
		List partList = pdServiceMapper.getPartIdByReelNO(strve);
		if(null == partList || partList.size()==0){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:料卷不存在！");
			return;
		}
		int partId = (int)((Map)partList.get(0)).get("PART_ID");
		Map paramMap = new HashMap();
		paramMap.put("partId",partId);
		paramMap.put("woSequence",smtEntity.getWoSequence());
		List<Map> detailList =pdServiceMapper.getStationNoFromDetailBySequence(paramMap);
		if(null !=detailList && detailList.size()>0){
						//检查主替料
						Map feedMap = new HashMap();
						feedMap.put("feederNo",smtEntity.getFeederNo());
						feedMap.put("woSequence",smtEntity.getWoSequence());
					List<Map> statusList =	pdServiceMapper.getItemPartIdFromGSmtStatus(feedMap);
					List<Map> materList  =pdServiceMapper.getgmaterialByreelno(strve);
					int feedPart = (int)(statusList.get(0)).get("ITEM_PART_ID");
					int newPart = (int)(materList.get(0)).get("PART_ID");
					if(feedPart ==newPart){
						returnEntity.setCode("OK");
						returnEntity.setMsg("OK");
						return;
					}else{
						//交替查主替代料
						Map partMap = new HashMap();
						partMap.put("woSequence",smtEntity.getWoSequence());
						partMap.put("stationNo",detailList.get(0).get("station_no"));
						partMap.put("partId",feedPart);
						partMap.put("itemPartId",newPart);
						List<Map> itemList = pdServiceMapper.getItemPartIdFromGMslSub(partMap);
						if(null != itemList && itemList.size()>0){
							returnEntity.setCode("OK");
							returnEntity.setMsg("OK");
							return;
						}
						Map partMap1 = new HashMap();
						partMap1.put("woSequence",smtEntity.getWoSequence());
						partMap1.put("stationNo",detailList.get(0).get("station_no"));
						partMap1.put("partId",newPart);
						partMap1.put("itemPartId",feedPart);
						List<Map> itemList2 = pdServiceMapper.getItemPartIdFromGMslSub(partMap1);
						if(null != itemList2 && itemList2.size()>0){
							returnEntity.setCode("OK");
							returnEntity.setMsg("OK");
							return;
						}

						returnEntity.setCode("NG");
						returnEntity.setMsg("NG:料卷"+strve+"错误");
						return;

					}


		}else{
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:此料不在料站表中！");
			return;
		}
	}

	private  void  checkPartInMsl(String strve,String woSequence,ReturnEntity returnEntity){
		List partList = pdServiceMapper.getPartIdByReelNO(strve);
		if(null == partList || partList.size()==0){
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:料卷不存在！");
			return;
		}
		int partId = (int)((Map)partList.get(0)).get("PART_ID");
		Map paramMap = new HashMap();
		paramMap.put("itempartId",partId);
		paramMap.put("woSequence",woSequence);
		List<Map> stationList = pdServiceMapper.getStationNoBypartIdAndWosequence(paramMap);
		if(null !=stationList && stationList.size()>0){
			String stationNo ="";
			for(int i =0 ;i<=stationList.size()-1;i++){
				if(i==0){
					stationNo = (String)stationList.get(i).get("station_no");
				}else{
					stationNo =stationNo+";"+stationList.get(i).get("station_no");
				}
			}
			returnEntity.setCode("OK");
			returnEntity.setMsg("OK:此料需上在站位："+stationNo);
		}else{
			returnEntity.setCode("NG");
			returnEntity.setMsg("NG:此料不在料站表中！");
		}
	}

}
