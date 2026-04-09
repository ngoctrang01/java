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

package cn.populartech.popular.mom.mapper.feedback;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiDto;
import cn.populartech.popular.mom.entity.feedback.GFeedback;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:37:42
 */
@Mapper
public interface GFeedbackMapper extends PopularBaseMapper<GFeedback> {


    /**
     * 按照日周月季年统计
     * @param biType
     * @return
     */
    List<FeedbackBiDto> feedbackBi(@Param("biType") String biType);
}
