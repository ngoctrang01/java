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

package cn.populartech.popular.mom.dto.materials.scraper;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-17 19:19:54
 */
@Data
@Schema(description = "刮刀查询")
public class ScraperProcessReq {

    /**
     * 代码
     */
    @Schema(description="刮刀代码")
    private List<String> scraperCode;

    @Schema(description="刮刀ID")
    private List<Integer> scraperId;

    /**
     * 状态(I:入库,C:清洗,S:报废,L:上线,U:下线）不用维护，后续系统变更
     */
    @Schema(description="状态(I:入库,C:清洗,S:报废,L:上线,U:下线）不用维护，后续系统变更")
    private String status;

    @Schema(description="备注")
    private String scraperDesc;

    @Schema(description="平整度")
    private Double flatness;

}
