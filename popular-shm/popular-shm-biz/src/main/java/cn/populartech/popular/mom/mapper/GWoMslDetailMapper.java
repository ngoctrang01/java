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
import cn.populartech.popular.mom.dto.GwoMslDetailDto;
import cn.populartech.popular.mom.dto.SubDetailDto;
import cn.populartech.popular.mom.entity.GWoMslDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 料站表表身
 *
 * @author pigx code generator
 * @date 2023-02-03 15:46:47
 */
@Mapper
public interface GWoMslDetailMapper extends PopularBaseMapper<GWoMslDetail> {
	List getMslDetailByWoSequences(@Param("paramMap") Map paramMap);

	int  getMslDetailByCount(@Param("paramMap") Map paramMap);

	boolean  updateInfo(@Param("gWoMslDetail")GWoMslDetail gWoMslDetail);

	boolean  deleteObjByState(@Param("gWoMslDetail") GwoMslDetailDto gWoMslDetail);

	boolean  deleteSubByState(@Param("gWoMslDetail")GwoMslDetailDto gWoMslDetail);

	void  saveSubDetail(@Param("subDetailDto") SubDetailDto subDetailDto);

	List getPartIdByPartNo(@Param("paramMap")Map paramMap);
}
