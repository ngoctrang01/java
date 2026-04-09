package cn.populartech.popular.mom.mapper.I18;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface I18Mapper {
    List<Map> getMessageI18Info(@Param("messageCode") String messageCode);
}
