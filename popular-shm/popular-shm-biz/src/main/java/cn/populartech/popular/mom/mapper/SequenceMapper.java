package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SequenceEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SequenceMapper extends PopularBaseMapper<SequenceEntity> {

	List<Map> getSequence(@Param("seqName") String seqName);

	void updateSequence(@Param("map") Map map);

}