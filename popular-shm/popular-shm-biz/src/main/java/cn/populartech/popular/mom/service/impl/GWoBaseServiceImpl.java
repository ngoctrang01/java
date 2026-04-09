/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */
package cn.populartech.popular.mom.service.impl;

import com.alibaba.fastjson.JSONObject;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.GWoBaseDto;
import cn.populartech.popular.mom.entity.GWoBaseHt;
import cn.populartech.popular.mom.entity.SysRouteDetail;
import cn.populartech.popular.mom.entity.SysScraper;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.service.RemoteService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.GWoBase;
import cn.populartech.popular.mom.service.GWoBaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 工单主表
 *
 * @author pigx code generator
 * @date 2023-02-02 10:27:53
 */
@Service
public class GWoBaseServiceImpl extends ServiceImpl<GWoBaseMapper, GWoBase> implements GWoBaseService {

	@Autowired
	private GWoBaseHtMapper gWoBaseHtMapper;
	@Autowired
	private SysRouteDetailMapper routeDetailMapper;
	@Autowired
	private RemoteService remoteService;

	private static final Logger LOGGER = LoggerFactory.getLogger(GWoBaseServiceImpl.class);

	@Override
	public R saveInfo(GWoBaseDto gWoBaseDto) {
		GWoBase gWoBase = new GWoBase();
		if(StringUtils.isEmpty(gWoBaseDto.getWorkOrder())){
			return R.failed("工单号不能为空！");
		}
		GWoBase queryModel = new GWoBase();
		queryModel.setWorkOrder(gWoBaseDto.getWorkOrder());
		QueryWrapper<GWoBase> nameWrapper = Wrappers.query(queryModel);
		List<GWoBase> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("工单号重复，请修改！");
		}
		BeanUtils.copyProperties(gWoBaseDto,gWoBase);
		PopularUser user = SecurityUtils.getUser();
		gWoBase.setTenantId(user.getTenantId().intValue());
		gWoBase.setCreateUserid(user.getId().intValue());
		gWoBase.setWoCreateDatetime(LocalDateTime.now());
		try{
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
			if(StringUtil.isNotEmpty(gWoBaseDto.getWoScheduleDatetime())){
				//Date date = sdf.parse(sysFeederDto.getLastMaintainTime());
				gWoBase.setWoScheduleDatetime(LocalDateTime.parse(gWoBaseDto.getWoScheduleDatetime(),formatter));
			}
			if(StringUtil.isNotEmpty(gWoBaseDto.getWoStartDatetime())){
				gWoBase.setWoStartDatetime(LocalDateTime.parse(gWoBaseDto.getWoStartDatetime(),formatter));
			}
			if(StringUtil.isNotEmpty(gWoBaseDto.getWoCloseDatetime())){
				gWoBase.setWoCloseDatetime(LocalDateTime.parse(gWoBaseDto.getWoCloseDatetime(),formatter));
			}
		}catch (Exception e){

		}
		GWoBaseHt baseHt = new GWoBaseHt();
		BeanUtils.copyProperties(gWoBase,baseHt);
		gWoBaseHtMapper.insert(baseHt);
		save(gWoBase);
		return R.ok();
	}

	@Override
	public boolean updateInfo(GWoBaseDto gWoBaseDto) {
		GWoBase gWoBase = new GWoBase();
		BeanUtils.copyProperties(gWoBaseDto,gWoBase);
		PopularUser user = SecurityUtils.getUser();
		gWoBase.setUpdateUserid(user.getId().intValue());
		gWoBase.setUpdateTime(LocalDateTime.now());
		gWoBase.setGroupId(gWoBaseDto.getGroupId());
			if(StringUtil.isNotEmpty(gWoBaseDto.getWoScheduleDatetime())){
				//Date date = sdf.parse(sysFeederDto.getLastMaintainTime());
				gWoBase.setWoScheduleDatetime(getLocalDate(gWoBaseDto.getWoScheduleDatetime()));
			}
			if(StringUtil.isNotEmpty(gWoBaseDto.getWoStartDatetime())){
				gWoBase.setWoStartDatetime(getLocalDate(gWoBaseDto.getWoStartDatetime()));
			}
			if(StringUtil.isNotEmpty(gWoBaseDto.getWoCloseDatetime())){
				gWoBase.setWoCloseDatetime(getLocalDate(gWoBaseDto.getWoCloseDatetime()));
			}
		GWoBaseHt baseHt = new GWoBaseHt();
		BeanUtils.copyProperties(gWoBase,baseHt);
		gWoBaseHtMapper.insert(baseHt);
		updateById(gWoBase);
		return true;
	}

	@Override
	public Page getGWoBasePage(Page page, GWoBase gWoBase) {
		Map paramMap = new HashMap();
		paramMap.put("workOrder",gWoBase.getWorkOrder());
		paramMap.put("workType",gWoBase.getWoType());
		paramMap.put("partId",gWoBase.getPartId());
		paramMap.put("routeId",gWoBase.getRouteId());
		paramMap.put("groupId",gWoBase.getGroupId());
		paramMap.put("pdlineId",gWoBase.getDefaultPdlineId());
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("tenantId",user.getTenantId().intValue());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List baseInfoList = baseMapper.getGWoBasePage(paramMap);
		int count = baseMapper.getGWoBasePageCount(paramMap);
		page.setRecords(baseInfoList);
		page.setTotal(count);
		return page;
	}

	@Override
	public R getPkspecByWorkorder(String workOrder) {
		List<Map> list ;
		//工单绑定包装方式
		list =baseMapper.getPkspecByWorkorder(workOrder);
		if(null == list ||list.size()<=0){
			//料号上绑定
			list =baseMapper.getPkspecByPartId(workOrder);
		}
		return R.ok(list);
	}

	@Override
	@Transactional
	public JSONObject submitPkspecInfo(JSONObject object) {
		JSONObject result = new JSONObject();
		String workOrder = object.getString("workOrder");
		Integer processId = 0;
		String serialNumber =object.getString("serialNumber");
		String colorBoxMode =object.getString("colorBoxMode");
		String caseMode =object.getString("caseMode");
		String stackBoardMode =object.getString("stackBoardMode");
		String tterminalid = object.getString("tterminalid");
		String boxWeight = object.getString("boxWeight");
		String cartonNumber = object.getString("cartonNumber");
		String userName = object.getString("userName");

		double boxDouble = Double.parseDouble(boxWeight);
		Map map = remoteService.getTerminalByTerminalId(tterminalid);
		if(null ==map){
			result.put("code","1");
			result.put("message","NG:站点错误，请确认站点编码是否正确："+tterminalid);
			return result;
		}
		processId =(int)map.get("pprocess");
		int pline =(int)map.get("pline");
		int pstage =(int)map.get("pstage");



		//根据 workOrder 查询工单信息
		GWoBase queryModel = new GWoBase();
		queryModel.setWorkOrder(workOrder);
		QueryWrapper<GWoBase> nameWrapper = Wrappers.query(queryModel);
		List<GWoBase> list = baseMapper.selectList(nameWrapper);
		if(null ==list ||list.size()<=0){
			result.put("code","1");
			result.put("message","工单不存在,"+workOrder+"请确认！");
			return result;
		}
		Integer routeId = list.get(0).getRouteId();
		Integer partId = list.get(0).getPartId();

		//根据途程和制程ID查询途程详情
		SysRouteDetail detail = new SysRouteDetail();
		detail.setRouteId(routeId);
		detail.setProcessId(String.valueOf(processId));
		QueryWrapper<SysRouteDetail> detailQueryWrapper = Wrappers.query(detail);
		List<SysRouteDetail> detailList = routeDetailMapper.selectList(detailQueryWrapper);

		if(null == detailList || detailList.size()<=0){
			result.put("code","1");
			result.put("message","途程配置错误，请检查");
			return result;
		}
		String nextProcess = detailList.get(0).getNextProcessId();
		detail.setProcessId("0");
		detail.setNextProcessId(String.valueOf(processId));
		QueryWrapper<SysRouteDetail> detailQueryWrapper1 = Wrappers.query(detail);
		List<SysRouteDetail> detailList1 = routeDetailMapper.selectList(detailQueryWrapper1);
	//	if(null == detailList1 || detailList1.size()<=0){
			//不是初始化制程 update



	//	}
//		else{
//			//是初始化进程 insert serial_
//			Map statusMap =new HashMap();
//			statusMap.put("WORK_ORDER",workOrder);
//			statusMap.put("SERIAL_NUMBER",serialNumber);
//			statusMap.put("PART_ID",partId);
//			statusMap.put("ROUTE_ID",routeId);
//			statusMap.put("PDLINE_ID",pline);
//			statusMap.put("STAGE_ID",pstage);
//			statusMap.put("PROCESS_ID",processId);
//			statusMap.put("TERMINAL_ID",tterminalid);
//			statusMap.put("NEXT_PROCESS",nextProcess);
//			statusMap.put("TENANT_ID",user.getTenantId().intValue());
//			statusMap.put("EMP_ID",user.getId().intValue());
//			statusMap.put("IN_PDLINE_TIME",new Date());
//			statusMap.put("BOX_NO",colorBoxMode);
//			statusMap.put("print_num",0);
//			statusMap.put("CARTON_NO",caseMode);
//			statusMap.put("PALLET_NO",stackBoardMode);
//			baseMapper.insertGSnStatus(statusMap);
//		}
		//走SJGO
		PopularUser user = SecurityUtils.getUser();
		if(StringUtils.isNotEmpty(caseMode)&&StringUtils.isNotEmpty(stackBoardMode)){
			Map caseMap  = new HashMap();
			caseMap.put("workOrder",workOrder);
			caseMap.put("caseMode",caseMode);
			caseMap.put("tterminalid",tterminalid);
			List<Map> list1 = baseMapper.getGSnStatusByCaseMode(caseMap);
			if(list1.size()>0){
				for(Map map3 :list1){
					object.put("tsn",map3.get("SERIAL_NUMBER"));
					if(null != user){
						object.put("temp",user.getUsername());
					}else{
						object.put("temp",userName);
					}
					remoteService.sjGo(object);
					Map statusMap =new HashMap();
					if(StringUtil.isNotEmpty(colorBoxMode)){
						statusMap.put("colorBoxMode",colorBoxMode);
					}
					if(StringUtil.isNotEmpty(caseMode)){
						statusMap.put("caseMode",caseMode);
					}
					if(StringUtil.isNotEmpty(stackBoardMode)){
						statusMap.put("stackBoardMode",stackBoardMode);
					}
					if(StringUtils.isNotEmpty(boxWeight)&&!"0".equals(boxWeight)){
						statusMap.put("boxWeight",boxDouble);
					}
					if(StringUtils.isNotEmpty(cartonNumber)){
						statusMap.put("cartonNumber",cartonNumber);
					}
					statusMap.put("workOrder",workOrder);
					statusMap.put("serialNumber",map3.get("SERIAL_NUMBER"));
					baseMapper.updateGSnStatusBySerialNumber(statusMap);
				}
			}else{
				result.put("coed","1");
				result.put("message","工单错误，产品序号:"+caseMode+"在工单:"+workOrder+"下未查到数据x序列号");
				return result;
			}
		}else{
			Map queryMap = new HashMap();
			queryMap.put("workOrder",workOrder);
			queryMap.put("serialNumber",serialNumber);
			List<Map> statusList = baseMapper.getGSnStatusBySerialNumber(queryMap);
			if(null == statusList ||statusList.size()<=0){
				result.put("coed","1");
				result.put("message","工单错误，产品序号:"+serialNumber+"在工单:"+workOrder+"下未查到数据");
				return result;
			}
			object.put("tsn",serialNumber);

			if(null != user){
				object.put("temp",user.getUsername());
			}else{
				object.put("temp",userName);
			}
			remoteService.sjGo(object);

			Map statusMap =new HashMap();
			if(StringUtil.isNotEmpty(colorBoxMode)){
				statusMap.put("colorBoxMode",colorBoxMode);
			}
			if(StringUtil.isNotEmpty(caseMode)){
				statusMap.put("caseMode",caseMode);
			}
			if(StringUtil.isNotEmpty(stackBoardMode)){
				statusMap.put("stackBoardMode",stackBoardMode);
			}
			if(StringUtils.isNotEmpty(boxWeight)&&!"0".equals(boxWeight)){
				statusMap.put("boxWeight",boxDouble);
			}
			if(StringUtils.isNotEmpty(cartonNumber)){
				statusMap.put("cartonNumber",cartonNumber);
			}
			statusMap.put("workOrder",workOrder);
			statusMap.put("serialNumber",serialNumber);
			baseMapper.updateGSnStatusBySerialNumber(statusMap);
		}
		result.put("code","0");
		result.put("message","提交成功");
		return result;
	}

	@Override
	public JSONObject getPkspecNumber(JSONObject object) {
		JSONObject result = new JSONObject();
		LOGGER.error(" getPkspecNumber :"+object.toString());
		String workOrder = object.getString("workOrder");
		String serialNumber =object.getString("serialNumber");
		String colorBoxMode =object.getString("colorBoxMode");
		String caseMode =object.getString("caseMode");
		String stackBoardMode =object.getString("stackBoardMode");
		int  count  =0;
		if(StringUtil.isNotEmpty(serialNumber)){
			Map paramMap = new HashMap();
		//	paramMap.put("workOrder",workOrder);
			paramMap.put("serialNumber",serialNumber);
			count  = baseMapper.queryPkspecNumberBySerialNumber(paramMap);
		}

		if(StringUtil.isNotEmpty(colorBoxMode)){
			Map paramMap = new HashMap();
			//paramMap.put("workOrder",workOrder);
			paramMap.put("colorBoxMode",colorBoxMode);
			count  = baseMapper.queryPkspecNumberByBoxNo(paramMap);
		}

		if(StringUtil.isNotEmpty(caseMode)){
			Map paramMap = new HashMap();
		//	paramMap.put("workOrder",workOrder);
			paramMap.put("caseMode",caseMode);
			count  = baseMapper.queryPkspecNumberByCaseMode(paramMap);
		}

		if(StringUtil.isNotEmpty(stackBoardMode)){
			Map paramMap = new HashMap();
			//paramMap.put("workOrder",workOrder);
			paramMap.put("stackBoardMode",stackBoardMode);
			count  =  baseMapper.queryPkspecNumberByPalletNo(paramMap);
		}
		result.put("code",0);
		result.put("number",count);
		result.put("message","成功！");
		return result;
	}

	@Override
	public JSONObject bindingMacInfo(JSONObject object) {
		JSONObject result = new JSONObject();
		String serialNumber =object.getString("serialNumber");
		String workOrder =object.getString("workOrder");
		String fsn =object.getString("fsn");
		Map queryMap = new HashMap();
		queryMap.put("workOrder",workOrder);
		queryMap.put("serialNumber",fsn);
		List<Map> statusList = baseMapper.getGSnStatusBySerialNumber(queryMap);
		if(null == statusList ||statusList.size()<=0){
			result.put("coed","1");
			result.put("message","工单错误，产品序号:"+fsn+"在工单:"+workOrder+"下未查到数据");
			return result;
		}
		List<Map> list2q = baseMapper.querySysMacInfo1(serialNumber);
		if(null == list2q || list2q.size()==0){
			result.put("coed","1");
			result.put("message","云盒SN："+serialNumber+"未导入系统！");
			return result;
		}

		Map partMap = new HashMap();
		partMap.put("serialNumber",serialNumber);
		List<Map> list1q = baseMapper.querySysMacInfo(partMap);
		if(null != list1q && list1q.size()>0){
			result.put("coed","1");
			result.put("message","云盒:"+serialNumber+"已绑定");
			return result;
		}

		Map partMap2 = new HashMap();
		partMap2.put("fsn",fsn);
		List<Map> list2 = baseMapper.querySysMacInfo(partMap2);
		if(null != list2 && list2.size()>0){
			result.put("coed","1");
			result.put("message","厂内:"+fsn+"已绑定");
			return result;
		}

		queryMap.put("serialNumber",serialNumber);
		queryMap.put("fsn",fsn);
		baseMapper.updateSysMacInfoBySerialNumber(queryMap);
		result.put("coed","0");
		result.put("message","成功");
		return result;
	}

	@Override
	public JSONObject getPakeListByWorkorder(JSONObject object) {
		String workOrder =object.getString("workOrder");
		long terminalId =object.getLong("terminalId");
		Map paramMap = new HashMap();
		paramMap.put("workOrder",workOrder);
		paramMap.put("terminalId",terminalId);
		List<Map> list = baseMapper.getPakeListByWorkorder(paramMap);
		JSONObject result = new JSONObject();
		result.put("code","0");
		result.put("data",list);
		result.put("message","成功");
		return result;
	}


	private LocalDateTime getLocalDate(String  dateString){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
		LocalDateTime returnTime = null;
		try{
			returnTime =LocalDateTime.parse(dateString,formatter);
		}catch (Exception e){
			 formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			returnTime =LocalDateTime.parse(dateString,formatter);
		}
		return returnTime ;
	}
}
