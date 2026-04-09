package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-11 15:45:32
 */
@Data
@TableName("sys_sopfile_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysSopfileDetailEntity extends Model<SysSopfileDetailEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* file_id
	*/
    @Schema(description="file_id")
    private Integer fileId;

	/**
	* 图片编号
	*/
    @Schema(description="图片编号")
    private Integer serialNumber;

	/**
	* 图片路径
	*/
    @Schema(description="图片路径")
    private String imgUrl;
 
	/**
	* createBy
	*/
    @Schema(description="createBy")
    private Integer createBy;
 
	/**
	* createTime
	*/
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
	/**
	* updateTime
	*/
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

	/**
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Integer tenantId;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String remarks;

	/**
	* 部门编码
	*/
    @Schema(description="部门编码")
    private Long deptId;

    private String  imgName;
}