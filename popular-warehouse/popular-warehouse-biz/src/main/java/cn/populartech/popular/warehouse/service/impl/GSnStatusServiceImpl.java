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
import cn.populartech.popular.warehouse.entity.GSnStatusEntity;
import cn.populartech.popular.warehouse.mapper.GSnStatusMapper;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.List;

/**
 * 成品编号
 *
 * @author pig
 * @date 2023-05-22 15:37:32
 */
@Service
public class GSnStatusServiceImpl extends ServiceImpl<GSnStatusMapper, GSnStatusEntity> {

	/**
	 * 扫码进来的，有可能是盒号，也有可能是箱号，也有可能是托盘号
	 * @param scanNo
	 * @return
	 */
	public List<GSnStatusEntity> getByScanNo(String scanNo){
		return lambdaQuery().eq(GSnStatusEntity::getBoxNo, scanNo)
				.or(e->e.eq(GSnStatusEntity::getCartonNo, scanNo))
				.or(e->e.eq(GSnStatusEntity::getPalletNo, scanNo))
				.list();

	}


}