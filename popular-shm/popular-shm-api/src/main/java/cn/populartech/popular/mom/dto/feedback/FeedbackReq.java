package cn.populartech.popular.mom.dto.feedback;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@Schema(description = "返回提交请求")
public class FeedbackReq {

    private static final long serialVersionUID = 1L;

    @Schema(description = "返回提交请求")
    @NotEmpty(message = "回答不能为空")
    @Valid
    List<FeedbackDto> userAnswerList;
}
