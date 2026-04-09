package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.SysShapeConfigEntity;
import lombok.Data;

import java.util.List;
import java.util.Map;


@Data
public class SysShapeConfigDto extends SysShapeConfigEntity {
    private List<Map> detailList;
}
