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
import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.data.datascope.DataScopeFuncEnum;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.dto.TerminalDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.pdline.PullDownTreminalVo;
import cn.populartech.popular.mom.util.I18Utils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.service.SysPdlineService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-11 16:46:39
 */
@Service
public class SysPdlineServiceImpl extends ServiceImpl<SysPdlineMapper, SysPdline> implements SysPdlineService {

	@Autowired
	private SysPdlineHtMapper sysPdlineHtMapper;
	@Autowired
	private SysProcessMapper sysProcessMapper;
	@Autowired
	private SysStageMapper sysStageMapper;
	@Autowired
	private SysTerminalMapper sysTerminalMapper;
	@Override
	public R savePdline(SysPdline sysPdline) {
		PopularUser user = SecurityUtils.getUser();
		SysPdline queryModel = new SysPdline();

		if(StringUtils.isEmpty(sysPdline.getPdlineName())){
			Map map = I18Utils.getMessageI18Info("exception_pdline_001");
			return R.failed(map);
		}
		queryModel.setPdlineName(sysPdline.getPdlineName());
		queryModel.setTenantId(user.getTenantId());
		queryModel.setFactoryId(null);
		QueryWrapper<SysPdline> nameWrapper = Wrappers.query(queryModel);
		List<SysPdline> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			Map map = I18Utils.getMessageI18Info("exception_pdline_002");
			return R.failed(map);
		}

		sysPdline.setCreateTime(LocalDateTime.now());
		sysPdline.setCreateBy(user.getUsername());
		sysPdline.setDeptId(user.getDeptId());
		sysPdline.setTenantId(user.getTenantId());
		sysPdline.setPdlineId(null);
		save(sysPdline);
		SysPdlineHt pdlineHt = new SysPdlineHt();
		BeanUtils.copyProperties(sysPdline,pdlineHt);
		pdlineHt.setOperation("ADD");
		sysPdlineHtMapper.insert(pdlineHt);
		return R.ok();
	}

	@Override
	public boolean updatePdline(SysPdline sysPdline) {
		PopularUser user = SecurityUtils.getUser();
		sysPdline.setUpdateTime(LocalDateTime.now());
		sysPdline.setUpdateBy(user.getUsername());
		sysPdline.setDeptId(user.getDeptId());
		SysPdlineHt pdlineHt = new SysPdlineHt();
		BeanUtils.copyProperties(sysPdline,pdlineHt);
		pdlineHt.setOperation("UPDATE");
		sysPdlineHtMapper.insert(pdlineHt);
		updateById(sysPdline);
		return true;
	}

	@Override
	public List getAllProcess() {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap();
		List returnList= new ArrayList();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("enabled","Y");
		List<Map> stageList = sysStageMapper.getStageByTenantId(paramMap);
		for(Map stageMap : stageList){
			Map map = new HashMap();
			 long stageId = (long)stageMap.get("stage_id");
			map.put("id",stageId);
			map.put("label",stageMap.get("stage_name"));
			map.put("isChild",0);
			List chindrenList = new ArrayList();
			List<SysProcess> processList =   sysProcessMapper.getProcessByStageIdnew(stageId);
			if(null== processList ||processList.size()<=0){
				continue;
			}
			for(SysProcess process : processList){
				Map processBean  = new HashMap();
				processBean.put("id",process.getProcessId());
				processBean.put("label",process.getProcessName());
				processBean.put("isChild",1);
				chindrenList.add(processBean);
			}
			map.put("children",chindrenList);
			returnList.add(map);
		}

		return returnList;
	}

	@Override
	public List getAllTerminal(JSONObject jsonParam) {
		//PopularUser user = SecurityUtils.getUser();
		int pdlineId = jsonParam.getInteger("pdlineId");
		Map parmamMap = new HashMap();
		parmamMap.put("pdlineId",pdlineId);
		//parmamMap.put("tenantId",jsonParam.getIntValue("tenantId"));
		List terminalList = sysTerminalMapper.getTerminalByPdlineId(parmamMap);
		Map terminaMap = new HashMap();
		if(null!=terminalList && terminalList.size()>0){
			for(int i = 0 ;i<terminalList.size();i++){
				Map terminaBean = (Map)terminalList.get(i);
				int stageId = (int)terminaBean.get("STAGE_ID");
				int processId = (int)terminaBean.get("PROCESS_ID");
				if(terminaMap.containsKey(stageId)){
					Map processMap = (Map)terminaMap.get(stageId);
					if(processMap.containsKey(processId)){
						((List)processMap.get(processId)).add(terminaBean);
					}else{
						List processList  = new ArrayList();
						processList.add(terminaBean);
						processMap.put(processId,processList);
					}

				}else{
					List processList = new ArrayList();
					Map processMap = new HashMap();
					processList.add(terminaBean);
					processMap.put(processId,processList);
					terminaMap.put(stageId,processMap);
				}
			}
		}
		List returnList = new ArrayList();

	    for(Object stageId :terminaMap.keySet() ){
	    	Map noedeMap  = new HashMap();
	    	Map paramMap = new HashMap();
			paramMap.put("stageId",stageId);
			List stageList = sysStageMapper.getStageByTenantId(paramMap);
			if(null ==stageList||stageList.size()==0){
				continue;
			}
			noedeMap.put("id",stageId);
			Map stageBean = (Map)stageList.get(0);
			noedeMap.put("label",stageBean.get("stage_name"));
			List ChildList = new ArrayList();
			Map processMap = (Map)terminaMap.get(stageId);
			for(Object processId :processMap.keySet() ){
				List<Map> machineList = (List)processMap.get(processId);
				List<SysProcess> procesList1 = sysProcessMapper.getSysProcessByProcessId((int)processId);
				if(null ==procesList1 ||procesList1.size()==0){
					continue;
				}
				Map processNode = new HashMap();
				processNode.put("id",processId);
				processNode.put("label",procesList1.get(0).getProcessName());
				List thirdlist   =new ArrayList();
				if(machineList.size()>0){
					for(Map machineMap :machineList){
						Map thirdMap = new HashMap();
						//thirdMap.put("TERMINAL_ID",machineMap.get("TERMINAL_ID"));
						thirdMap.put("id",machineMap.get("TERMINAL_ID"));
						thirdMap.put("machineId",machineMap.get("MACHINE_ID"));
						thirdMap.put("terminalTime",machineMap.get("TERMINAL_TIME"));
						thirdMap.put("label",machineMap.get("TERMINAL_NAME"));
						thirdlist.add(thirdMap);
					}
				}
				processNode.put("children",thirdlist);
				ChildList.add(processNode);
			}
			noedeMap.put("children",ChildList);
			returnList.add(noedeMap);
		}
	return returnList;
	}

	@Override
	public List getTerminalByProcess(JSONObject jsonParam) {
		PopularUser user = SecurityUtils.getUser();
		int pdlineId = jsonParam.getInteger("pdlineId");
		return sysProcessMapper.getTerminalByProcess(pdlineId);
	}


	@Override
	public boolean saveTerminal(JSONObject jsonParam) {
		PopularUser user = SecurityUtils.getUser();
		int pdlineId = jsonParam.getInteger("pdlineId");


		List terminalList =jsonParam.getJSONArray("terminalList");
		List<SysTerminal> sysTerminals =new ArrayList<>();
		for(int i = 0 ;i<terminalList.size();i++){
			Map terminalMap = (Map)terminalList.get(i);
			int stageId = Integer.parseInt((String)terminalMap.get("id"));
			List processList = (List) terminalMap.get("children");
			if(null !=processList && processList.size()>0){
				for(int j=0;j<processList.size();j++){
					Map processMap = (Map)processList.get(j);
					int processId = (int)processMap.get("id");
					List machineList = (List)processMap.get("children");

					if(null !=machineList && machineList.size()>0){
						for(int k =0 ;k<machineList.size();k++){
							Map machienMap = (Map)machineList.get(k);
							SysTerminal sysTerminal = new SysTerminal();
							//String machienId =String.valueOf(machienMap.get("id"));
							sysTerminal.setControlId(0);
							sysTerminal.setStageId(stageId);
							sysTerminal.setProcessId(processId);
							sysTerminal.setPdlineId(pdlineId);
							sysTerminal.setTenantId(user.getTenantId());
							if(null !=  machienMap.get("machineId")){
								sysTerminal.setMachineId(String.valueOf(machienMap.get("machineId")));
							}
							if(null != machienMap.get("terminalTime")){
								sysTerminal.setTerminalTime((int)machienMap.get("terminalTime"));
							}
							sysTerminal.setEnabled("Y");
							sysTerminal.setTerminalName((String)machienMap.get("label"));
							sysTerminals.add(sysTerminal);
						}
					}

				}
			}
		}

		if(sysTerminals.size()>0){
			SysTerminal  sysTerminal1 =new  SysTerminal();
			sysTerminal1.setPdlineId(pdlineId);
			sysTerminal1.setTenantId(user.getTenantId());
			QueryWrapper terminalWrapper = Wrappers.query(sysTerminal1);
			sysTerminalMapper.delete(terminalWrapper);
		//	sysTerminalMapper.insertBatchSomeColumn(sysTerminals);
			for(SysTerminal sysTerminal :sysTerminals){
				sysTerminalMapper.insert(sysTerminal);
			}

		}

		return true;
	}

	@Override
	public R getSysPdlinePage(Page page, SysPdline sysPdline) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("pdlineName",sysPdline.getPdlineName());
		paramMap.put("enabled",sysPdline.getEnabled());
		return R.ok(baseMapper.getSysPdlinePage(page,paramMap,new DataScope()));
	}

	@Override
	public List getTreminalByPdlineId(Object pdlineId) {
		return baseMapper.getTreminalByPdlineId(Integer.valueOf(pdlineId.toString()));
	}

	@Override
	public List getOperTypeList() {
		PopularUser user = SecurityUtils.getUser();
		return  baseMapper.getOperTypeList(user.getTenantId().intValue());
	}

	@Override
	public List<BasePullDownVo> pullDownTreminal(PullDownTreminalVo req) {
		List<SysTerminal> sysTerminals = sysTerminalMapper.selectList(Wrappers.<SysTerminal>lambdaQuery()
				.eq(req.getPdlineId() != null, SysTerminal::getPdlineId, req.getPdlineId())
				.eq(req.getProcessId() != null, SysTerminal::getProcessId, req.getProcessId())
				.like(req.getTreminalName() != null, SysTerminal::getTerminalName, req.getTreminalName())
		);
		return sysTerminals.stream().map(e -> {
			BasePullDownVo vo = new BasePullDownVo();
			vo.setId(e.getTerminalId());
			vo.setName(e.getTerminalName());
			return vo;
		}).collect(Collectors.toList());
	}
}
