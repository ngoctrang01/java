package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * eva派工
 *
 * @author popular
 * @date 2026-01-30 11:05:35
 */
@Data
@TableName("order_work_eva")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "eva派工")
public class OrderWorkEvaEntity extends Model<OrderWorkEvaEntity> {

 
	/**
	* evaWorkId
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="evaWorkId")
    private Long evaWorkId;
 
	/**
	* shmNo
	*/

    @Schema(description="shmNo")
    private String shmNo;
 
	/**
	* partId
	*/

    @Schema(description="partId")
    private Long partId;
 
	/**
	* qty
	*/

    @Schema(description="qty")
    private Float qty;
 
	/**
	* jhvNo
	*/

    @Schema(description="jhvNo")
    private String jhvNo;
 
	/**
	* deptId
	*/

    @Schema(description="deptId")
    private Long deptId;
 
	/**
	* createBy
	*/

    @Schema(description="createBy")
    private String createBy;
 
	/**
	* createTime
	*/

    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateBy
	*/

    @Schema(description="updateBy")
    private String updateBy;
 
	/**
	* updateTime
	*/

    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Long tenantId;

	private Long processId;
}