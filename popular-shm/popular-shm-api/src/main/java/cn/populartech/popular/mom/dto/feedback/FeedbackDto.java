package cn.populartech.popular.mom.dto.feedback;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class FeedbackDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 主键ID
     */
    @Schema(description = "主键ID")
    private Integer id;

    /**
     * 问题ID
     */
    @Schema(description = "问题ID")
    @NotBlank(message = "问题ID不能为空")
    private String questionId;

    @Schema(description = "问题类型")
    private String questionType;

    /**
     * 回答内容
     */
    @Schema(description = "回答内容")
    @Size(max = 500, message = "回答长度过长，不能大于500字")
    private String userAnswer;

    /**
     * 文件ID
     */
    @Schema(description = "文件ID")
    private List<String> fileIds;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    private String userId;

}
