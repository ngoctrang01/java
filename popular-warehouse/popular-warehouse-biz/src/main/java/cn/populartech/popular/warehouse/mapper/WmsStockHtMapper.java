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
import cn.populartech.popular.warehouse.dto.WmsStockDetail;
import cn.populartech.popular.warehouse.dto.WmsStockPageReq;
import cn.populartech.popular.warehouse.dto.WmsStockPageResp;
import cn.populartech.popular.warehouse.entity.WmsInspectEntity;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import cn.populartech.popular.warehouse.entity.WmsStockHtEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 禁用与解禁
 *
 * @author pig
 * @date 2023-05-04 12:16:12
 */
@Mapper
public interface WmsStockHtMapper extends PopularBaseMapper<WmsStockHtEntity> {

	List<Map> getHtList(@Param("userId")int userId,@Param("operateId") String operateId, @Param("stockType") String stockType, @Param("status") Integer status);

	List<Map> getWarehousingHtList(@Param("userId")int userId ,@Param("operateId") String operateId, @Param("stockType") String stockType, @Param("status") Integer status);
}