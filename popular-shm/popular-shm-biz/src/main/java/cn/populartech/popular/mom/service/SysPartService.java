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

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.SysPartVO;
import cn.populartech.popular.mom.dto.SysPartDto;
import cn.populartech.popular.mom.entity.SysPart;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-28 15:53:01
 */
public interface SysPartService extends IService<SysPart> {
	boolean savePart(SysPartDto sysPart);
	boolean updatePart(SysPartDto sysPart);

	IPage<Map> getAllPartByPage(Page page, SysPartDto sysPart);

	R importPart(List<SysPartVO> excelVOList, BindingResult bindingResult);

	SysPartDto getInfoById( Integer partId);
}
