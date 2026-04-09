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
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysMachineEntity;

/**
 * ${tableComment}
 *
 * @author jiangchao
 * @date 2023-05-18 15:49:29
 */
public interface SysMachineService extends IService<SysMachineEntity> {
		boolean saveInfo(SysMachineEntity sysMachine);

		boolean updateInfo(SysMachineEntity sysMachine);

	    R getsysMachinePage(Page page, SysMachineEntity sysMachine);
}