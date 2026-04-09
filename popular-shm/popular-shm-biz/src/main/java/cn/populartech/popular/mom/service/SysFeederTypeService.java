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
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysFeederType;

/**
 * 飞达类型表
 *
 * @author pigx code generator
 * @date 2023-01-12 15:00:56
 */
public interface SysFeederTypeService extends IService<SysFeederType> {
		R saveFeeder(SysFeederType sysFeederType);

		R  updateFeeder(SysFeederType sysFeederType);
}
