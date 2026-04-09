package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.WmsSplitRecordEntity;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;

@Mapper
@DS("popularx-wms_0")
public interface WmsSplitRecordMapper extends PopularBaseMapper<WmsSplitRecordEntity> {

}