package cn.populartech.popular.mom.service.feedback.impl;

import cn.populartech.popular.admin.api.feign.RemoteFileService;

import cn.populartech.popular.common.core.constant.SecurityConstants;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiDto;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiReq;
import cn.populartech.popular.mom.dto.feedback.FeedbackDto;
import cn.populartech.popular.mom.dto.feedback.FeedbackReq;
import cn.populartech.popular.mom.entity.feedback.GFeedback;
import cn.populartech.popular.mom.enums.feedback.BiTypeEnum;
import cn.populartech.popular.mom.mapper.feedback.GFeedbackMapper;
import cn.populartech.popular.mom.service.feedback.FeedbackService;
import com.alibaba.fastjson.JSON;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class FeedbackServiceImpl implements FeedbackService {

    private RemoteFileService remoteFileService;

    private GFeedbackMapper feedbackMapper;

    @Override
    public R postFeedback(FeedbackReq feedbackReq) {
        if (CollectionUtils.isNotEmpty(feedbackReq.getUserAnswerList())) {
            for (FeedbackDto feedbackDto : feedbackReq.getUserAnswerList()) {
                GFeedback feedback = new GFeedback();
                feedback.setAnswerContent(feedbackDto.getUserAnswer());
                if (CollectionUtils.isNotEmpty(feedbackDto.getFileIds())) {
                    feedback.setFileId(StringUtils.join(feedbackDto.getFileIds(), ","));
                }
                feedback.setQuestionId(feedbackDto.getQuestionId());
                feedback.setQuestionType(feedback.getQuestionType());
                feedback.setCreateTime(LocalDateTime.now());
                feedback.setUpdateTime(LocalDateTime.now());
                feedback.setCreateBy("DEFAULT");
                feedback.setUpdateBy("DEFAULT");
                feedbackMapper.insert(feedback);
            }
        }
        return R.ok();
    }

    @Override
    public R uploadFile(MultipartFile file) {
        return remoteFileService.upload(file, SecurityConstants.FROM_IN);
    }

    @Override
    public R<List<FeedbackBiDto>> feedbackBi(FeedbackBiReq req) {
        if (StringUtils.isBlank(req.getBiType())) {
            req.setBiType(BiTypeEnum.DAY.getCode());
        }
        List<FeedbackBiDto> data = feedbackMapper.feedbackBi(req.getBiType());
        for (FeedbackBiDto datum : data) {
            datum.setDateDesc(datum.getDate());
            if(BiTypeEnum.SEASON.getCode().equals(req.getBiType())){
                datum.setDateDesc(datum.getDate() + datum.getSeason() + "季");
            }
        }
        return R.ok(data);
    }
}
