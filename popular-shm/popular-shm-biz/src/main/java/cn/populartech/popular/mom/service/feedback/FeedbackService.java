package cn.populartech.popular.mom.service.feedback;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiDto;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiReq;
import cn.populartech.popular.mom.dto.feedback.FeedbackReq;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FeedbackService {

    R postFeedback(FeedbackReq feedbackReq);

    R uploadFile(MultipartFile file);

    R<List<FeedbackBiDto>> feedbackBi(FeedbackBiReq req);
}
