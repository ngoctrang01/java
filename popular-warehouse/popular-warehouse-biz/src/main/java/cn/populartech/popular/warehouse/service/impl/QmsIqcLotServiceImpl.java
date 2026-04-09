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

import cn.populartech.popular.warehouse.constants.Source;
import cn.populartech.popular.warehouse.entity.QmsIqcLotEntity;
import cn.populartech.popular.warehouse.mapper.QmsIqcLotMapper;
import cn.populartech.popular.warehouse.mapper.WmsStockMapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 收料送检批
 *
 * @author pig
 * @date 2023-05-08 15:56:02
 */
@Service
@DS(Source.POPULARX_QMS)
public class QmsIqcLotServiceImpl extends ServiceImpl<QmsIqcLotMapper, QmsIqcLotEntity> {
}