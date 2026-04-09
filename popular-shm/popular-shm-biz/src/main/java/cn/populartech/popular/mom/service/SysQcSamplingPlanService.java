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
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysQcSamplingPlan;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-08 21:51:42
 */
public interface SysQcSamplingPlanService extends IService<SysQcSamplingPlan> {

	Map saveInfo(SysQcSamplingPlan samplingPlan);

	boolean updateSamplingPlan(SysQcSamplingPlan sysQcSamplingPlan);

	void removeSamplingById(Integer samplingId);

	Page<SysQcSamplingPlan> getPage(Page page, SysQcSamplingPlan sysQcSamplingPlan);

    List<BasePullDownVo> pullDown(BasePullDownVo req);

}

