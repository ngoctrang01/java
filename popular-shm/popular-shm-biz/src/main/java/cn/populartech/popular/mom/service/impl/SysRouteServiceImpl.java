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

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DetailStringDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.SysProcessMapper;
import cn.populartech.popular.mom.mapper.SysRouteDetailJsonstringMapper;
import cn.populartech.popular.mom.mapper.SysRouteDetailMapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.mapper.SysRouteMapper;
import cn.populartech.popular.mom.service.SysRouteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-02-15 15:22:55
 */
@Service
public class SysRouteServiceImpl extends ServiceImpl<SysRouteMapper, SysRoute> implements SysRouteService {
	@Autowired
	private SysRouteDetailMapper sysRouteDetailMapper;
	@Autowired
	private SysRouteDetailJsonstringMapper sysRouteDetailJsonstringMapper;
	@Autowired
	private SysProcessMapper sysProcessMapper;

//	@Override
//	public Map saveModel(JSONObject jsonParam) {
//		int modelId = jsonParam.getInteger("modelId");
//		PopularUser user = SecurityUtils.getUser();
//		List lineList = null;
//		List nodeList =null;
//		lineList =jsonParam.getJSONArray("lineList");
//		nodeList = jsonParam.getJSONArray("nodeList");
//		List<SysRouteDetail> detailList =new ArrayList<>();
//		SysRouteDetailJsonstring sysRouteDetailJsonstring =new  SysRouteDetailJsonstring();
//		sysRouteDetailJsonstring.setCreateTime(LocalDateTime.now());
//		sysRouteDetailJsonstring.setCreateUserid(user.getId().intValue());
//		sysRouteDetailJsonstring.setRouteId(modelId);
//		sysRouteDetailJsonstring.setTenantId(user.getTenantId().intValue());
//		sysRouteDetailJsonstring.setJsonstring(jsonParam.toString());
//		if(null !=lineList && lineList.size()>0 ){
//			 for(int i = 0 ;i<lineList.size();i++){
//			 	Map lineMap = (Map)lineList.get(i);
//			 	String formId = (String) lineMap.get("from");
//			 	String toId =(String)lineMap.get("to");
//			 	String label = (String)lineMap.get("label");
//
//			 	Map nodeDetail =null;
//			 	String nextProcessId ="" ;
//			 	for(int j = 0;j<nodeList.size();j++){
//			 			Map nodeMap =(Map) nodeList.get(j);
//			 			if(formId.equals(nodeMap.get("id")) ){
//							nodeDetail =nodeMap;
//						}
//			 			if(toId.equals(nodeMap.get("id"))){
//			 				if(null ==nodeMap.get("processId") ){
//								nextProcessId ="-1";
//							}else{
//								nextProcessId = String.valueOf(nodeMap.get("processId"));
//							}
//
//						}
//				}
//				 detailList.add(mapToRouteDetail(nodeDetail,modelId,label,formId,nextProcessId,user)) ;
//			 }
//		}
//		for(int i =0 ;i<nodeList.size();i++){
//			Map nodeMap = (Map)nodeList.get(i);
//			String type = (String)nodeMap.get("type");
//			if("end".equals(type)){
//				detailList.add(mapToRouteDetail(nodeMap,modelId,"OK","end","0",user));
//			}
//		}
//		SysRouteDetail  deleteModel =new  SysRouteDetail();
//		deleteModel.setRouteId(modelId);
//		deleteModel.setTenantId(user.getTenantId().intValue());
//		QueryWrapper detailWrapper = Wrappers.query(deleteModel);
//		sysRouteDetailMapper.delete(detailWrapper);
//		if(null != detailList && detailList.size()>0){
//			for(SysRouteDetail sysRouteDetail : detailList){
//				sysRouteDetailMapper.insert(sysRouteDetail);
//			}
//		}
//
//		SysRouteDetailJsonstring queryModel = new  SysRouteDetailJsonstring();
//		queryModel.setTenantId(user.getTenantId().intValue());
//		queryModel.setRouteId(sysRouteDetailJsonstring.getRouteId());
//		QueryWrapper detailJsonstringQueryWrapper = Wrappers.query(queryModel);
//
//		sysRouteDetailJsonstringMapper.delete(detailJsonstringQueryWrapper);
//		sysRouteDetailJsonstringMapper.insert(sysRouteDetailJsonstring);
//		return null;
//	}

	@Transactional
	public Map saveModel(JSONObject jsonParam) {
		int routeId = jsonParam.getInteger("routeId");
		PopularUser user = SecurityUtils.getUser();
		List<SysRouteDetail> detailList =new ArrayList<>();
		SysRouteDetailJsonstring sysRouteDetailJsonstring =new  SysRouteDetailJsonstring();
		sysRouteDetailJsonstring.setCreateTime(LocalDateTime.now());
		sysRouteDetailJsonstring.setCreateUserid(user.getId().intValue());
		sysRouteDetailJsonstring.setRouteId(routeId);
		sysRouteDetailJsonstring.setTenantId(user.getTenantId().intValue());
		sysRouteDetailJsonstring.setJsonstring(jsonParam.toString());
		List  nodeList = jsonParam.getJSONArray("list");
		String imageUrl = jsonParam.getString("imageUrl");

		if(null != nodeList && nodeList.size()>0){
				for(int i =0;i<nodeList.size()-1;i++ ){
						Map nodeMap = (Map)nodeList.get(i);
						String name= (String)nodeMap.get("name");
						List<Map> propsList = (List)nodeMap.get("props");
						String processId = "";
						String statusType ="";
						if(null !=  propsList && propsList.size()>0){
							for(Map propsMap : propsList){
								String propName =(String)propsMap.get("name");
								if("processId".equals(propName)){
									processId=String.valueOf(propsMap.get("value"));
								}
								if("statusType".equals(propName)){
									statusType =String.valueOf(propsMap.get("value"));
								}
							}
						}
						List<Map> nextList = (List)nodeMap.get("next");
						if(null != nextList && nextList.size()>0){
							for(Map nextMap : nextList){
								detailList.add(mapToRouteDetail(nextMap,name,nodeList,user,processId,statusType,routeId));
							}
						}
				}
		}

		SysRoute sysRoute =new SysRoute();
		sysRoute.setRouteId(routeId);
		sysRoute.setImageUrl(imageUrl);
		updateSysRoute(sysRoute);

		SysRouteDetail  deleteModel =new  SysRouteDetail();
		deleteModel.setRouteId(routeId);
		deleteModel.setTenantId(user.getTenantId().intValue());
		QueryWrapper detailWrapper = Wrappers.query(deleteModel);
		sysRouteDetailMapper.delete(detailWrapper);
		if(null != detailList && detailList.size()>0){
			for(SysRouteDetail sysRouteDetail : detailList){
				sysRouteDetailMapper.insert(sysRouteDetail);
			}
		}

		SysRouteDetailJsonstring queryModel = new  SysRouteDetailJsonstring();
		queryModel.setTenantId(user.getTenantId().intValue());
		queryModel.setRouteId(sysRouteDetailJsonstring.getRouteId());
		QueryWrapper detailJsonstringQueryWrapper = Wrappers.query(queryModel);

		sysRouteDetailJsonstringMapper.delete(detailJsonstringQueryWrapper);
		sysRouteDetailJsonstringMapper.insert(sysRouteDetailJsonstring);
		return null;

	}

	private SysRouteDetail mapToRouteDetail(Map nextMap ,String name ,List<Map> nodeList,PopularUser user,String processId,String statusType,int routeId){
		SysRouteDetail detail = new SysRouteDetail();
		detail.setRouteId(routeId);
		if("".equals(processId)){
			detail.setProcessId("0");
		}else{
			detail.setProcessId(processId);
		}
		if("1".equals(statusType)|| StringUtils.isEmpty(statusType)){
			detail.setNecessary("Y");
		}else{
			detail.setNecessary("N");
		}
		String tagetId = (String)nextMap.get("targetComponentId");
		detail.setNextProcessId("0");
			for(Map nodeMap : nodeList){
				String id = (String)nodeMap.get("id");
				if(tagetId.equals(id)){
					List<Map> nodePropsList = (List)nodeMap.get("props");
					for(Map propMap : nodePropsList){
						if("processId".equals(propMap.get("name"))){
							detail.setNextProcessId(String.valueOf(propMap.get("value")));
							break;
						}
					}
				}
			}
		List<Map> propsList =(List) nextMap.get("props");
		String resultFlage = (String)propsList.get(0).get("value");
		if("OK".equals(resultFlage)){
			detail.setResult(0);
		}else{
			detail.setResult(1);
		}
		detail.setCreateTime(LocalDateTime.now());
		detail.setCreateUserid(user.getId().intValue());
		detail.setTenantId(user.getTenantId().intValue());
		return detail;
	}


	@Override
	public DetailStringDto queryModel(int id) {
		SysRouteDetailJsonstring queryModel = new  SysRouteDetailJsonstring();
		PopularUser user = SecurityUtils.getUser();
		queryModel.setTenantId(user.getTenantId().intValue());
		queryModel.setRouteId(id);
		QueryWrapper detailJsonstringQueryWrapper = Wrappers.query(queryModel);
		List<SysRouteDetailJsonstring> list = sysRouteDetailJsonstringMapper.selectList(detailJsonstringQueryWrapper);
		if(null !=list && list.size()>0){
			DetailStringDto dto =new DetailStringDto();
			dto.setJsonString(list.get(0).getJsonstring());
			return  dto;
		}
		return null;
	}

	@Override
	public R saveSysRouet(SysRoute sysRoute) {
		PopularUser user = SecurityUtils.getUser();
		SysRoute queryModel = new SysRoute();
		if(StringUtils.isEmpty(sysRoute.getRouteName())){
			return R.failed("途程名称不能为空！");
		}
		queryModel.setRouteName(sysRoute.getRouteName());
		QueryWrapper<SysRoute> nameWrapper = Wrappers.query(queryModel);
		List<SysRoute> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("途程名称已录入，请勿重复使用！");
		}
		sysRoute.setTenantId(user.getTenantId());
		sysRoute.setCreateTime(LocalDateTime.now());
		sysRoute.setCreateBy(user.getUsername());
		save(sysRoute);
		return R.ok();
	}

	@Override
	public boolean updateSysRoute(SysRoute sysRoute) {
		PopularUser user = SecurityUtils.getUser();
		sysRoute.setUpdateTime(LocalDateTime.now());
		sysRoute.setUpdateBy(user.getUsername());
		updateById(sysRoute);
		return true;
	}

	@Override
	public List getStartProcessId(Object routeId) {
//		PopularUser user = SecurityUtils.getUser();
//		SysRouteDetail routeDetail = new SysRouteDetail();
//		routeDetail.setRouteId(Integer.valueOf((String) routeId));
//		routeDetail.setTenantId(user.getTenantId().intValue());
//		QueryWrapper<SysRouteDetail> wrapper = Wrappers.query(routeDetail);
//		List<SysRouteDetail> routeList =sysRouteDetailMapper.selectList(wrapper);
//		String startProcessId = "";
//		if(null != routeList && routeList.size()>0){
//				String  startId= "";
//				for(SysRouteDetail routeMap : routeList){
//					String nodeContent  =routeMap.getNodeContent();
//						if("Start".equals(nodeContent)){
//							startId =routeMap.getNextProcessId();
//							break;
//						}
//				}
//
//			for(SysRouteDetail routeBean : routeList){
//					String processId = routeBean.getProcessId();
//					String necessary = routeBean.getNecessary();
//					int result =routeBean.getResult();
//					if(0==result){
//						if(processId .equals(startId)  && "Y".equals(necessary) ){
//							startProcessId=processId;
//							break;
//						}else{
//							startId =routeBean.getNextProcessId();
//						}
//					}else{
//						continue;
//					}
//			}
//
//		}
//		SysProcess sysProcess = new SysProcess();
//		sysProcess.setProcessId(Integer.valueOf(startProcessId));
//		QueryWrapper<SysProcess> processWrapper = Wrappers.query(sysProcess);
//		List<SysProcess> processList =sysProcessMapper.selectList(processWrapper);

		return sysRouteDetailMapper.getProcessByRouteId(Integer.valueOf((String) routeId));
	}






}
