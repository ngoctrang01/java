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

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.WmsWarehouse;

import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-10 17:07:50
 */
public interface WmsWarehouseService extends IService<WmsWarehouse> {

	Map saveInfo(WmsWarehouse wmsWarehouse);

	boolean fixTypeCodeOnly(Integer tenantId, String code, Integer typeId);

	boolean updateWmsWarehouse(WmsWarehouse wmsWarehouse);
}
