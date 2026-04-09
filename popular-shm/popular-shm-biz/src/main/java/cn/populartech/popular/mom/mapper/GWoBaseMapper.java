/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */

package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.GWoBase;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 工单主表
 *
 * @author pigx code generator
 * @date 2023-02-02 10:27:53
 */
@Mapper
public interface GWoBaseMapper extends PopularBaseMapper<GWoBase> {
	List getGWoBasePage(@Param("paramMap") Map paramMap);

	int getGWoBasePageCount(@Param("paramMap") Map paramMap);

	List  getPkspecByPartId(@Param("workOrder") String workOrder);

	List getPkspecByWorkorder(@Param("workOrder") String workOrder);

	List<Map> getGSnStatusBySerialNumber(@Param("paramMap")  Map paramMap);

	void updateSysMacInfoBySerialNumber(@Param("paramMap")  Map paramMap);

	List<Map> getPakeListByWorkorder(@Param("paramMap")  Map paramMap);

	List<Map> querySysMacInfo(@Param("paramMap")  Map paramMap);

	List<Map> querySysMacInfo1(@Param("serialNumber")String serialNumber);

	void updateGSnStatusBySerialNumber(@Param("paramMap")  Map paramMap);

	List<Map> getGSnStatusByCaseMode(@Param("caseMap")Map caseMode);

	void insertGMaterial(@Param("paramMap")  Map paramMap);

	void insertGSnStatus(@Param("paramMap")  Map paramMap);

	void  updateSysMacInfo(@Param("serialNumber")String serialNumber);

	List<Map> queryPartSequence(@Param("paramMap")  Map paramMap);

	List<Map> quertGSnStatusBySN(@Param("serialNumber")String serialNumber);

	List<Map> querySNSequence(@Param("paramMap")  Map paramMap);

	List<Map> queryGWoBaseInfo(@Param("paramMap")  Map paramMap);

	void  updateGMaterial(@Param("list") List reelNoList);

	void  updateGSNStatus(@Param("paramMap") Map paramMap);
	void  updateGMaterialReelQty(@Param("paramMap")  Map paramMap);

	int queryPkspecNumberBySerialNumber(@Param("paramMap")  Map paramMap);

	int queryPkspecNumberByBoxNo(@Param("paramMap")  Map paramMap);

	int  queryPkspecNumberByCaseMode(@Param("paramMap")  Map paramMap);

	int queryPkspecNumberByPalletNo(@Param("paramMap")  Map paramMap);

	List getSnStatusByCondition (@Param("paramMap")  Map paramMap);

	List<Map> getprocessListByRouteId(@Param("routeId")int routeId);

	void removeMacInfo(@Param("serialNumber") String serialNumber);

	void removeKeypart(@Param("serialNumber") String serialNumber);

	void removePartView(@Param("serialNumber") String serialNumber);

	void removePackInfo(@Param("paramMap")  Map paramMap);

	void removeQcNo(@Param("serialNumber") String serialNumber);

	void updateGSnStatus(@Param("paramMap")  Map paramMap);

	int getGSnStatusCount(@Param("workOrder") String workOrder);

}
