package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 检验执行表
 *
 * @author pig
 * @date 2023-09-27 20:51:25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "检验执行表")
public class WmsInspectDto extends WmsInspectEntity {


	/**
	* 检验id
	*/
    @Schema(description="生产日期")
    private String produceDate;

	/**
	* 检验批次
	*/
    @Schema(description="JDE单号")
    private String jdeNo;

	@Schema(description="名称")
	private String partDesc;
}