package cn.populartech.popular.daemon.quartz.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface RestSquenceMapper {
	void restSquence();

	List<Map> selectKeyParts();

	void insertPartView(@Param("list") List<Map>  list );

	void updateGsnkeyparts(@Param("list") List<Map>  list);
}
