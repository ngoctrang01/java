package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 条码数据源
 *
 * @author pig
 * @date 2024-02-23 10:17:07
 */
@Data
@TableName("sys_barcode_sql")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "取号")
public class SysPrintEntity extends Model<SysPrintEntity> {


	private String partNo;

	private String partDesc;

	private String ruleName;

	private String templateName;

	private String typeCode;

	private String typeName;

	private String typeDesc;
}