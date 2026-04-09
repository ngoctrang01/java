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

package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.dto.SysProcessDto;
import cn.populartech.popular.mom.entity.SysProcess;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-27 14:34:52
 */
public interface SysProcessService extends IService<SysProcess> {

	boolean haveProcessByStageId(Integer stageId);

	boolean saveSysProcess(SysProcess sysProcess);

	boolean updateSysprocess(SysProcess sysProcess);

	IPage getSysProcessByPage(Page page, SysProcessDto sysProcessDto);

	List getProcessByPdlineId (String pdlineId, String processName);

	List<BasePullDownVo> getListByQcOperateType(BasePullDownVo req);
}
