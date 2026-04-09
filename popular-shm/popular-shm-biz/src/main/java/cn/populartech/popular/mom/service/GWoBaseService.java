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

import com.alibaba.fastjson.JSONObject;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.GWoBaseDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.GWoBase;

import java.util.List;

/**
 * 工单主表
 *
 * @author pigx code generator
 * @date 2023-02-02 10:27:53
 */
public interface GWoBaseService extends IService<GWoBase> {
	R saveInfo(GWoBaseDto gWoBaseDto);

	boolean updateInfo(GWoBaseDto gWoBaseDto);

	Page getGWoBasePage(Page page, GWoBase gWoBase);

	R getPkspecByWorkorder( String workOrder);
	JSONObject submitPkspecInfo( JSONObject object);

	JSONObject getPkspecNumber(JSONObject object);

	JSONObject bindingMacInfo(JSONObject object);

	JSONObject getPakeListByWorkorder(JSONObject object);

}
