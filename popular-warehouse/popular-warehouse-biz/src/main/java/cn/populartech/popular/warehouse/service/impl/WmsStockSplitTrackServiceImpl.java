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
package cn.populartech.popular.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsStockSplitTrackEntity;
import cn.populartech.popular.warehouse.mapper.WmsStockSplitTrackMapper;
import org.springframework.stereotype.Service;

/**
 * 库存拆分记录表
 *
 * @author pig
 * @date 2023-05-09 18:30:37
 */
@Service
public class WmsStockSplitTrackServiceImpl extends ServiceImpl<WmsStockSplitTrackMapper, WmsStockSplitTrackEntity> {

	public Integer getMaxIndex(String reelNo) {
		return getBaseMapper().getMaxIndex(reelNo);
	}
}