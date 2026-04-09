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

import cn.populartech.popular.mom.dto.GwoMslDetailDto;
import cn.populartech.popular.mom.dto.SubDetailDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.GWoMslDetail;



/**
 * 料站表表身
 *
 * @author pigx code generator
 * @date 2023-02-03 15:46:47
 */
public interface GWoMslDetailService extends IService<GWoMslDetail> {
	    Page getGWoMslDetailPage(Page page, GWoMslDetail gWoMslDetail);
		boolean updateInfo(GWoMslDetail gWoMslDetail);

		boolean saveInfo(GWoMslDetail gWoMslDetail);

		boolean  deleteObjByState(GwoMslDetailDto gWoMslDetail);

		boolean  saveSubDetail(SubDetailDto subDetailDto);
}
