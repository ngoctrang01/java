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

package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageResp;
import cn.populartech.popular.warehouse.dto.app.*;
import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.io.Serializable;

/**
 * 单据扫码记录
 *
 * @author pig
 * @date 2023-05-06 22:44:53
 */
@Mapper
public interface WmsOrderTrackMapper extends PopularBaseMapper<WmsOrderTrackEntity> {

	Page<WmsOrderDetailTrackPageResp> getWmsOrderDetailTrackPage(Page page, @Param("req") WmsOrderDetailTrackPageReq req);

    Page<AppScanPartNoPageResp> getRtnoPartNoPage(Page page);

	Page<AppScanPartNoPageResp> getCommonOrderPartNoPage(Page page, @Param("req") AppCommonPartNoPageReq req);

	Page<AppOrderTrackPageResp> getRtnoOrderTrackPage(Page page, @Param("req")  AppGetRtnoOrderTrackPageReq req);

	Page<AppOrderTrackPageResp> getCommonOrderTrackPage(Page page, @Param("req") CommonOrderTrackPageReq req);

	@Update("insert into wms_order_track_ht select * from wms_order_track where GROUP_ID = #{groupId}")
    void saveToHt(@Param("groupId") Serializable groupId);
}