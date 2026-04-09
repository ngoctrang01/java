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

package cn.populartech.popular.mom.mapper.materials;

import cn.populartech.popular.mom.dto.materials.solder.MaterialInfoDto;
import cn.populartech.popular.mom.dto.materials.solder.MaterialSearchListResp;
import cn.populartech.popular.mom.dto.materials.solder.MaterialSolderProcessHistoryResp;
import cn.populartech.popular.mom.dto.materials.solder.MaterialsSearchReq;
import cn.populartech.popular.mom.dto.materials.feeder.FeederInfoResp;
import cn.populartech.popular.mom.dto.materials.feeder.FeederMaintainQueryReq;
import cn.populartech.popular.mom.dto.materials.feeder.FeederQueryReq;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:37:08
 */
@Mapper
public interface MaterialCommonMapper {

    List<MaterialSearchListResp> queryMaterialList(@Param("req") MaterialsSearchReq req);
    List<MaterialSearchListResp> queryFMaterialList(@Param("req") MaterialsSearchReq req);
    List<MaterialSolderProcessHistoryResp> queryPartHtList(@Param("req") MaterialsSearchReq req);
    List<FeederInfoResp> getFeederInfo(@Param("req")FeederQueryReq req);
    List<FeederInfoResp> getFeederMaintainInfo(@Param("req") FeederMaintainQueryReq req);

    MaterialInfoDto getMaterialByReelNo(@Param("reelNo")String reelNo);

    Integer clearPdLine(@Param("reelNo")String reelNo);
}
