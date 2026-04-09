package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.VO.gQcLot.TypeAndItemReqVo;
import cn.populartech.popular.mom.VO.gQcLot.TypeAndItemSaveReqVo;
import cn.populartech.popular.mom.VO.gQcLot.*;
import cn.populartech.popular.mom.entity.GQcLot;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author yzf
 * @since 2025-07-21
 */
public interface GQcLotService extends IService<GQcLot> {

    Page<GQcLotPageRespVo> pageList(GQcLotPageReqVo req);

    QualityInspectRespVo qualityInspect(String lotNo);

    TypeAndItemRespVo getTypeItemBySn(TypeAndItemReqVo req);

    void saveTypeItemBySn(TypeAndItemSaveReqVo req);

    void batchAcceptable(BatchInspectReqVo req);

    void batchBatchReturn(BatchInspectReqVo req);

    void typeAcceptable(TypeInspectReqVo req);

    void typeBatchReturn(TypeInspectReqVo req);

    List<String> pullDown(String req);

    List<String> pullDownSnByLotNo(String lotNo);
}
