package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.warehouse.entity.WmsStockHtEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface HuaQiRemoteMapper {

	List<Map> getPartInfoByCode(@Param("paramMap") Map paramMap);

	List<Map> getDocumentListByType(@Param("paramMap") Map paramMap);

	List<Map> getDocumentDetailList(@Param("paramMap") Map paramMap);

	int getStrockCountByPartAndDocunetId(@Param("paramMap") Map paramMap);

	int  getOutCountByPartAndDocunetId(@Param("paramMap") Map paramMap);

	List<Map> getLocationIdByWarehouse(@Param("warehouserId") long warehouserId);

	void insertStockHtList(@Param("entityList") List<WmsStockHtEntity> entityList);

	void insertStockByDocumentId(@Param("documentId") String documentId);

	void updateStockHtByDocumentId(@Param("documentId") String documentId);

	void updateStockByReelNo(@Param("reelNo") String reelNo);

	void updateStockByOrderNo(@Param("orederNo") String orederNo);
	void updatOutStockByReenNo(@Param("paramMap") Map paramMap);

	void deleStockHtIn(@Param("paramMap") Map paramMap);

	void deleStockOut(@Param("paramMap") Map paramMap);

	List getStockByReelNo(@Param("reelNo") String reelNo);

	List<Map> getWmsOutStockByOrderId(@Param("documentId") int documentId);

	List<Map> getAccessoryDetail(@Param("paramMap") Map paramMap);

	void  updateWmsStockHtById(@Param("id") int id);

	List<Map> getSalesStockHtList(@Param("palletNo") String palletNo);

	List<Map> getAfterSalesStock(@Param("palletNo") String palletNo);

	void clonePallet(@Param("palletNo") String palletNo);

	List<Map> getTransferInfo(@Param("transferId") int transferId);

	int  getTransfeCountByPartId(@Param("paramMap") Map paramMap);

	void insertTransfStock(@Param("paramMap") Map paramMap);

	void deleteTransfer(@Param("paramMap") Map paramMap);

	void  updateTransfStock(@Param("paramMap") Map paramMap);

	void updateTransOrderStaus(@Param("transferId") int transferId);

	List<Map> getOtherOutInfo(@Param("orderId") int orderId);

	void updateStockStaus(@Param("orderId") int orderId);

	void updateWmsOrderStatus(@Param("orderId") int orderId);

	List<Map> getTransferDetailByWarehouse(@Param("paramMap") Map paramMap);

	List<Map> getTransferByReelNo(@Param("paramMap") Map paramMap);

	List<Map> queryPartNumber(@Param("paramMap") Map paramMap);

	List<Map> getGmaterialByReelNo(@Param("serialNumber") String serialNumber);

	List<Map> getGSnStatusByReelNo(@Param("serialNumber") String serialNumber);

	List<Map> getAfterStockByReelNo(@Param("reelNo") String reelNo);

	List<Map> getQcResultByQcNo(@Param("qcNo") String qcNo);

}
