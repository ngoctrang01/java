package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.OrderBaseInfoEntity;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OrderInfoDto extends OrderBaseInfoEntity {

    private List<Map> detailList;
}
