package cn.populartech.popular.mom.dto;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WmsOrderInputDto {
    private String inputOrderNo;
    private String workOrder;
    private String createBy;

    private String enabled;

    private LocalDateTime createTime;

    private String status ;

    @TableId(type = IdType.AUTO)
    private Long inputId;

    private Long tenantId;

    private Long deptId;

}
