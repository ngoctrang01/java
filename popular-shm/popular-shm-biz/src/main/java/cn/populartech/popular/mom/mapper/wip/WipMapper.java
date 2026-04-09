package cn.populartech.popular.mom.mapper.wip;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @author 有点慌
 * @description:
 * @date 2025/6/28 16:33
 */
@Mapper
public interface WipMapper  {

    int getBurnInContainer(@Param("paramMap") Map paramMap);

    Integer getBurnContainerId(@Param("containerNo") String containerNo,@Param("tenantId") Integer tenantId);

    List<Map> getContainerSn(@Param("paramMap") Map paramMap);

    //serialNumber
    List<Map>  checkSnForSn(@Param("paramMap")  Map paramMap);

    //customerSn
    List<Map>  checkSnForcSn(@Param("paramMap")  Map paramMap);

    //keyPartSn
    List<Map>  checkSnForkSn(@Param("paramMap")  Map paramMap);

    void insertBurnIn(@Param("paramMap") Map paramMap);

    void updateBurnOutBySn(@Param("paramMap") Map paramMap);

    void updateBurnOutByContainer(@Param("paramMap") Map paramMap);

    void insertBurnInHt(@Param("paramMap") Map paramMap);

    void deleteBurnOutBySn(@Param("paramMap") Map paramMap);

    void deleteBurnOutByContainer(@Param("paramMap") Map paramMap);

    List<Map> getSnBurIn(@Param("paramMap") Map paramMap);

    List<Map>getContainerBurOut(@Param("paramMap") Map paramMap);

}
