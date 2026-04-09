package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.OrderBaseEvaEntity;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OrderEvaDto  extends OrderBaseEvaEntity {

    private List<Map> detailList;
}
