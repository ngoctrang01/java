package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.DefectRecordDto;
import cn.populartech.popular.mom.entity.ProcessDefectInfoEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ProcessDefectInfoMapper extends PopularBaseMapper<ProcessDefectInfoEntity> {

    List<Map> getDefectByProcessId(@Param("processId")long processId);

    int getDefectCount(@Param("map")Map map);

    void addDefect(@Param("bean")DefectRecordDto dto);

    List<Map> getDefctList(@Param("bean")DefectRecordDto dto);

    void deleteDefect(@Param("recordId")long recordId);

}