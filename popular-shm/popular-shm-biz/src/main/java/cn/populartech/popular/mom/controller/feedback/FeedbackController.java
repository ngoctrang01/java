package cn.populartech.popular.mom.controller.feedback;

import cn.populartech.popular.admin.api.entity.SysTenant;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiDto;
import cn.populartech.popular.mom.dto.feedback.FeedbackBiReq;
import cn.populartech.popular.mom.dto.feedback.FeedbackReq;
import cn.populartech.popular.mom.service.feedback.FeedbackService;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/feedback")
@Tag(description = "feedback", name = "反馈管理")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/post")
    @Operation(summary = "反馈提交", description = "反馈提交")
    @Inner(value = false)
    public R post(@Valid @RequestBody FeedbackReq req) {
        return feedbackService.postFeedback(req);
    }

    @PostMapping(value = "/upload")
    @Inner(value = false)
    public R upload(@RequestPart("file") MultipartFile file) {
        return feedbackService.uploadFile(file);
    }

    @PostMapping("/bi")
    @Operation(summary = "反馈统计", description = "反馈统计")
    public R bi(@RequestBody FeedbackBiReq req) {
        return feedbackService.feedbackBi(req);
    }

    @ResponseExcel
    @GetMapping("/export")
    public List<FeedbackBiDto> export(FeedbackBiReq req) {
        return feedbackService.feedbackBi(req).getData();
    }

}
