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

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-17 19:19:54
 */
@Data
@Schema(description = "刮刀详情")
public class ScraperInfoResp{

    /**
     * 刮刀ID
     */
    @Schema(description="刮刀ID")
    private Integer scraperId;

    /**
     * 代码
     */
    @Schema(description="代码")
    private String scraperCode;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String scraperDesc;

    /**
     * 使用次数
     */
    @Schema(description="使用次数")
    private Integer usedCount;

    /**
     * 状态(I:入库,C:清洗,S:报废,L:上线,U:下线）不用维护，后续系统变更
     */
    @Schema(description="状态(I:入库,C:清洗,S:报废,L:上线,U:下线）不用维护，后续系统变更")
    private String status;

    @Schema(description="状态描述")
    private String statusDesc;

    @Schema(description="平整度")
    private Double flatness;

    /**
     * 最大使用次数
     */
    @Schema(description="最大使用次数")
    private Integer maxUsedCount;

}
