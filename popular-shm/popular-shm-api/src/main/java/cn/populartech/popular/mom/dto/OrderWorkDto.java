package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.OrderWorkInfoEntity;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OrderWorkDto extends OrderWorkInfoEntity {

    private List<Map> detailList;

    private Long stageId;

    private Long processId;

    private List<Map> sizeList;

    private int rotateQty;

    private int insideNo;

    private List<Map> orderDetailList;

    private Long sizeId;

    private Long modelId;

    private int outerLayerNo;

    private Long colorId;

    private Long shapeId;

}
