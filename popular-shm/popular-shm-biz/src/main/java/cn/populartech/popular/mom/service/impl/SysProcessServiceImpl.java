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

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.dto.SysProcessDto;
import cn.populartech.popular.mom.entity.SysOperateType;
import cn.populartech.popular.mom.entity.SysProcess;
import cn.populartech.popular.mom.entity.SysProcessHt;
import cn.populartech.popular.mom.mapper.SysProcessHtMapper;
import cn.populartech.popular.mom.mapper.SysProcessMapper;
import cn.populartech.popular.mom.service.SysOperateTypeService;
import cn.populartech.popular.mom.service.SysProcessService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-27 14:34:52
 */
@Service
public class SysProcessServiceImpl extends ServiceImpl<SysProcessMapper, SysProcess> implements SysProcessService {

	@Autowired
	private SysProcessHtMapper htMapper;

	@Autowired
	private SysOperateTypeService operateTypeService;

	@Override
	public boolean haveProcessByStageId(Integer stageId) {
		List processList = baseMapper.getProcessByStageIdnew(stageId);
		if(processList.size()>0){
			return true;
		}
		return false;
	}

	@Override
	public boolean saveSysProcess(SysProcess sysProcess) {
		PopularUser user = SecurityUtils.getUser();
		sysProcess.setTenantId(user.getTenantId());
		sysProcess.setCreateTime(LocalDateTime.now());
		sysProcess.setCreateBy(user.getUsername());
		save(sysProcess);
		SysProcessHt sysProcessHt = new SysProcessHt();
		BeanUtils.copyProperties(sysProcess,sysProcessHt);
		htMapper.insert(sysProcessHt);
		return true;
	}

	@Override
	public boolean updateSysprocess(SysProcess sysProcess) {
		PopularUser user = SecurityUtils.getUser();
		sysProcess.setUpdateTime(LocalDateTime.now());
		sysProcess.setUpdateBy(user.getUsername());
		SysProcessHt stageHt = new SysProcessHt();
		BeanUtils.copyProperties(sysProcess,stageHt);
		htMapper.insert(stageHt);
		updateById(sysProcess);
		return true;
	}

	@Override
	public IPage getSysProcessByPage(Page page, SysProcessDto sysProcessDto) {
		PopularUser user = SecurityUtils.getUser();
		sysProcessDto.setTenantId(user.getTenantId());
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("stageId",sysProcessDto.getStageId());

		IPage<Map> returnPage  = baseMapper.getSysProcessByPageNew(page,paramMap);
		return returnPage;
	}

	@Override
	public List getProcessByPdlineId(String pdlineId, String processName) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("processName",processName);
		paramMap.put("pdlineId",pdlineId);
		return baseMapper.getProcessByPdlineId(paramMap);
	}


	//获取qc类型的制程下拉
	@Override
	public List<BasePullDownVo> getListByQcOperateType(BasePullDownVo req) {
		Integer operateId = operateTypeService.lambdaQuery()
				.eq(SysOperateType::getTypeName, "QC").list().get(0).getOperateId();
		return this.lambdaQuery()
				.eq(SysProcess::getOperateId, operateId)
				.eq(req.getId()!=null,SysProcess::getProcessId,req.getId())
				.like(req.getName()!=null,SysProcess::getProcessName,req.getName())
				.list().stream().map(e->{
			BasePullDownVo vo = new BasePullDownVo();
			vo.setId(e.getProcessId());
			vo.setName(e.getProcessName());
			return vo;
		}).collect(Collectors.toList());
	}

}
