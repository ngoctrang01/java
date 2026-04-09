package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 单据详情
 *
 * @author popular
 * @date 2025-02-23 18:17:59
 */
@Data
@TableName("wms_document_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "单据详情")
public class WmsDocumentDetailEntity extends Model<WmsDocumentDetailEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 单据号编码
	*/

    @Schema(description="单据号编码")
    private Integer documentId;

	/**
	* 料号编码
	*/

    @Schema(description="料号编码")
    private Integer partId;

	/**
	* 数量
	*/

    @Schema(description="数量")
    private Integer number;

	/**
	* 单位
	*/

    @Schema(description="单位")
    private String unit;

	/**
	* 备注
	*/

    @Schema(description="备注")
    private String notes;
 
	/**
	* createId
	*/

    @Schema(description="createId")
    private Integer createId;
 
	/**
	* updateId
	*/

    @Schema(description="updateId")
    private Integer updateId;
 
	/**
	* updateTime
	*/

	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Integer tenantId;

    private String channelCode;

    private String freeItem5;

    private String freeItem6;
}