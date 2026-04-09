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

import cn.populartech.popular.warehouse.entity.SysVendor;
import cn.populartech.popular.warehouse.mapper.SysVendorMapper;
import cn.populartech.popular.warehouse.service.SysVendorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-11 16:05:42
 */
@Service
public class SysVendorServiceImpl extends ServiceImpl<SysVendorMapper, SysVendor> implements SysVendorService {


    public SysVendor getOneByVendorCode(String vendorCode) {
		return lambdaQuery().eq(SysVendor::getVendorCode,vendorCode).one();
    }
}
