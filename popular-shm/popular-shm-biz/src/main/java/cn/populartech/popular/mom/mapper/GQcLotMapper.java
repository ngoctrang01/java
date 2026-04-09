package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.mom.VO.gQcLot.GQcLotPageReqVo;
import cn.populartech.popular.mom.VO.gQcLot.GQcLotPageRespVo;
import cn.populartech.popular.mom.entity.GQcLot;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author yzf
 * @since 2025-07-21
 */
@Mapper
public interface GQcLotMapper extends BaseMapper<GQcLot> {

    List<GQcLotPageRespVo> pageList(Integer offset, GQcLotPageReqVo req);

    void updateGSnStatusQcNo(@Param("map") Map map );

    void updatePassQty(@Param("qcLotNo") String qcLotNo );

    void updateFailQty(@Param("qcLotNo") String qcLotNo );
}
