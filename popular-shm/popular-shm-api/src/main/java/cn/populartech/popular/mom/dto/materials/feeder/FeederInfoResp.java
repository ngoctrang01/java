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

package cn.populartech.popular.mom.dto.materials.feeder;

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
 * @date 2023-01-12 15:05:35
 */
@Data
@Schema(description = "飞达信息")
public class FeederInfoResp {

    /**
     * 飞达ID
     */
    @TableId
    @Schema(description="飞达ID")
    private Integer feederId;

    /**
     * 飞达编号
     */
    @Schema(description="飞达编号")
    private String feederNo;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String feederDesc;

    /**
     * 飞达类型ID（关联sys_feeder_type）
     */
    @Schema(description="飞达类型ID")
    private Integer feederTypeId;

    @Schema(description="飞达类型")
    private String feederType;

    /**
     * 类型描述
     */
    @Schema(description="类型描述")
    private String feederTypeDesc;

    /**
     * 最大使用次数
     */
    @Schema(description="最大使用次数")
    private Integer maxCount;

    /**
     * 最大使用天数
     */
    @Schema(description="最大使用天数")
    private Integer maxDays;


    /**
     * 状态（领用，归还，保养，维修，报废）
     */
    @Schema(description="状态（状态,I:在库,U:下线,C:清洗,P:领用,L:上线,R:归还,M:保养,D:维修,S:报废）")
    private String feederStatus;

    @Schema(description="状态（状态,I:在库,U:下线,C:清洗,P:领用,L:上线,R:归还,M:保养,D:维修,S:报废）")
    private String feederStatusDesc;

    /**
     * 更新员工ID
     */
    @Schema(description="更新员工ID")
    private Integer updateUserid;

    /**
     * 更新员工
     */
    @Schema(description="更新员工姓名")
    private String updateUserName;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
    @Schema(description="租户ID",hidden=true)
    private Integer tenantId;

    /**
     * 最近一次保养时间
     */
    @Schema(description="最近一次保养时间")
    private LocalDateTime lastMaintainTime;

    /**
     * 最大保养次数
     */
    @Schema(description="最大保养次数")
    private String maxMaintainCount;

    @Schema(description="已保养次数")
    private String maintainCount;
}
