package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import lombok.Data;

import java.util.List;

@Data
public class SysBarcodeSqlDto extends SysBarcodeSqlEntity {

	private List fieldList;

}
