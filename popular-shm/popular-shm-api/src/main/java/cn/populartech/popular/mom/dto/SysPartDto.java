package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.SysPart;
import cn.populartech.popular.mom.entity.SysPartAttrEntity;
import com.baomidou.mybatisplus.annotation.TableId;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class SysPartDto extends SysPart {

	private List<Map> attrList ;

}
