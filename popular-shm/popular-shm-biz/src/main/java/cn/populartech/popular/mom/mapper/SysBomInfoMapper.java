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

package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysBom;
import cn.populartech.popular.mom.entity.SysBomInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-07 17:51:33
 */
@Mapper
public interface SysBomInfoMapper extends PopularBaseMapper<SysBomInfo> {

	List getSysBomInfoByPage(@Param("paramMap") Map paramMap);

	int  getSysBomInfoNum(@Param("paramMap") Map paramMap);

	List  getBomInfoByGroupId(@Param("paramMap") Map paramMap);

	int getMaxItemGroup(@Param("bomId") int  bomId);

	int updateBomInfo(@Param("sysBomInfo")SysBomInfo sysBomInfo);

	List getBomInfoByItemId(@Param("paramMap") Map paramMap);

}
