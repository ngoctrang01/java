package cn.populartech.popular.mom.mapper;



import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.WmsMaterialRecordEntity;
import cn.populartech.popular.mom.entity.WmsStockEntity;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
@DS("popularx-wms_0")
public interface WmsMaterialRecordMapper extends PopularBaseMapper<WmsMaterialRecordEntity> {


	List<Map> getProcessList(@Param("array") String[] array);

	List<Map> getBomInfoList(@Param("partId") Integer partId, @Param("bomType") String bomType);

	Map getMachineIdByCode(@Param("bomCode") String bomCode);

	List<Map> getSysBomInfo(@Param("bomId") Integer bomCode);

	List<Map>  getBomInfoByGroupId(@Param("bomId") Integer bomId, @Param("itemGroup") String itemGroup, @Param("itemPartId") Integer itemPartId);

	List<Map> selectPartByPartNo(@Param("partNo") String partNo);

	List<Map> selectPartByPartId(@Param("partId") Integer partId);

	void updateByRelNo(@Param("relNo") String relNo, @Param("status") Integer status, @Param("qty") BigDecimal qty);

	List<Map> getRecordHisList(@Param("tenantId") Integer tenantId);

	Integer insertStockInfo(@Param("entity") WmsStockEntity entity);

	List<Map> selectStockTmp(@Param("reelNo") String reelNo);

	List<Map> selectVendorByVendorNo(@Param("vendorNo") String vendorNo);

	List<WmsStockEntity> selectStockByReelNo(@Param("relNo") String relNo);

	List<Map> getSysDictListByDictType(@Param("dictType") String dictType,@Param("tenantId")int tenantId);

	List<Map> getWarehouseBean(@Param("warehouseId") Integer warehouseId);

	List<Map> selectMaxDate( @Param("array") List arr);

	Map getWarehouseById( @Param("warehouseId") Integer warehouseId);

	List<Map> selectMaxDateByStock(@Param("partId") Integer partId, @Param("index") Integer index, @Param("warehouseId") Integer warehouseId
	,@Param("statusList") List statusList);

	WmsStockEntity selectStockById(@Param("id") Integer id);

	Integer insertSplitStockInfo(@Param("entity") WmsStockEntity entity);

	void updateSplitStockInfo(@Param("id") Integer id);

	Map getProcessById(@Param("processId") Integer processId);

	Map getMachineByCode(@Param("machineCode") String machineCode);

	List<Map> getFifoByProduceDate(@Param("partId") Integer partId,
								   @Param("warehouseId") Integer warehouseId)
		//@Param("locationId") Integer locationId,
		//@Param("vendorId") Integer vendorId,
		//@Param("lotNo") String lotNo,
		//@Param("start") int start, @Param("end") int end)
	;

	Integer selectRecordCount(@Param("tenantId") Integer tenantId);

}