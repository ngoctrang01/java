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

package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsReelPageReq;
import cn.populartech.popular.warehouse.dto.WmsReelPageResp;
import cn.populartech.popular.warehouse.entity.WmsReelEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 料卷管理
 *
 * @author pig
 * @date 2023-05-09 11:14:24
 */
@Mapper
public interface WmsReelMapper extends PopularBaseMapper<WmsReelEntity> {

	Page<WmsReelPageResp> page(Page page, @Param("req") WmsReelPageReq req);
}