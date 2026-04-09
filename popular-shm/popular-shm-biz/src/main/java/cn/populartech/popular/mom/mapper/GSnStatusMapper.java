package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.mom.VO.rework.GSnReworkRespVo;
import cn.populartech.popular.mom.entity.GSnStatus;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 成品编号 Mapper 接口
 * </p>
 *
 * @author yzf
 * @since 2025-07-18
 */
@Mapper
public interface GSnStatusMapper extends BaseMapper<GSnStatus> {

    List<GSnReworkRespVo> getGSnReworkRespVoListBySnList(List<String> gSnStatuses);
}
