package cn.populartech.popular.mom.dto.feedback;

import cn.populartech.popular.mom.enums.feedback.BiTypeEnum;
import lombok.Data;

@Data
public class FeedbackBiReq {

    /**
     * @see BiTypeEnum
     */
    private String biType;
}
