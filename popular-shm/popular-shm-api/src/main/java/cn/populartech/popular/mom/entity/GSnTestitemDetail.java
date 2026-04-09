package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * <p>
 * 
 * </p>
 *
 * @author yzf
 * @since 2025-07-25
 */
@Getter
@Setter
@ToString
@TableName("g_sn_testitem_detail")
public class GSnTestitemDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.ASSIGN_ID)
    private Integer id;

    @TableField("recid")
    private String recid;

    @TableField("item_id")
    private Integer itemId;

    @TableField("insp_value")
    private String inspValue;

    @TableField("insp_result")
    private String inspResult;
}
