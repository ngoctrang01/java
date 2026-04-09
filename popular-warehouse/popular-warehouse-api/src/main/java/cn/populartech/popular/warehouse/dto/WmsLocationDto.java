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

package cn.populartech.popular.warehouse.dto;


import lombok.Data;

import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:25:49
 */
@Data
public class WmsLocationDto {

    private Integer warehouseId;

    private Integer locationId;

    private String locationNo;

    private String locationName;

    private String enabled;

    private String description;

    private Integer createUserid;

    private LocalDateTime createTime;

    private Integer updateUserid;

    private LocalDateTime updateTime;

    private Integer tenantId;

    private Long unitId;

    private Integer maxSize;

}
