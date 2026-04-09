package cn.populartech.popular.mom.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface PdServiceMapper {

	List loadMsl(@Param("paramMap") Map paramMap);

	List loadPdline(@Param("paramMap") Map paramMap);

	List  loadMachineType();

	List  checkMsl(@Param("woSequence") String woSequence);

	List loadMsldetail(@Param("woSequence") String woSequence);

	List  loadFactory();

	List loadMachine();

	List  getFeederByFeederNo(@Param("paramMap") Map paramMap) ;

	List getPartIdByReelNO(@Param("reelNo") String reelNo);

	String   getPartNoByPartId(@Param("partId") int partId);

	List  getMaterialInfobyReelNo( @Param("strve") String strve);

	int  getIqcForbiddenCount(@Param("paramMap") Map paramMap);

	int getSyslLcrBase( @Param("partNo") String partNo);

	int  getGLcrTestCount(@Param("paramMap") Map paramMap);

	List getGSmtStatusByReelNo(@Param("paramMap") Map paramMap);

	void  insertGSmtCheck(@Param("paramMap") Map paramMap);

	List  getGMateralByReelno(@Param("reelNo") String reelNo);

	List getStationNoBypartIdAndWosequence(@Param("paramMap") Map paramMap);


	int  getgSmtStatusNumber(@Param("paramMap") Map paramMap);

	int getgWoMslDetailNumer(@Param("paramMap") Map paramMap);

	List getSmtDteailByWosequence(@Param("woSequence") String woSequence);

	List  getReelNoFromGMaterial(@Param("reelNo") String reelNo);

	List getItemPartIdFromGSmtStatus(@Param("paramMap") Map paramMap);

	List  getgmaterialByreelno(@Param("reelNo") String reelNo);

	List getItemPartIdFromGMsldetail(@Param("paramMap") Map paramMap);

	List getItemPartIdFromGMslSub(@Param("paramMap") Map paramMap);

	void updateGSmtStatus(@Param("paramMap") Map paramMap);

	void  updateGSmtStatusCheckEmp(@Param("paramMap") Map paramMap);

	void  insertGSmtTravel(@Param("paramMap") Map paramMap);

	List  getFeeder(@Param("feederNo") String feederNo);

	List checkFeedOnline(@Param("feederNo") String feederNo);

	List  getStationNoByFeederNo(@Param("paramMap") Map paramMap);

	List  getSysTerminal(@Param("terminalId") String terminalId);

	void insertGSmtTravelByFeederNo(@Param("paramMap") Map paramMap);

	void  updateGSmtStatusByFeedNo(@Param("paramMap") Map paramMap);

	int  insertSysFeederHt(@Param("paramMap") Map paramMap);

	void  updateFeederStatus(@Param("paramMap") Map paramMap);

	List  loadTerminal(@Param("paramMap") Map paramMap);

	List getStencilAndScraperlistByTerminalId(@Param("terminalId") String terminalId);

	List  getScraperByCode(@Param("scraperCode") String scraperCode);

	List  getStencilByCode(@Param("stencilCode") String stencilCode);

	List checkStencilpart(@Param("paramMap") Map paramMap);

	List  getStencilSide(@Param("stencilCode") String stencilCode);

	List  getPlaceByTerminalId(@Param("terminalid") String terminalid);

	List  getSysStencil(@Param("stencilCode") String stencilCode);
	List  getGStencilLoad(@Param("lineId") int lineId);
	List  getGStencilLoadByStencilId(@Param("stencilId") int stencilId);

	void updateGStencilLoad(@Param("paramMap") Map paramMap);

	void  insertGStencilLoad(@Param("paramMap") Map paramMap);

	void updateSysStencilStatus(@Param("paramMap") Map paramMap);

	void insertGStencilLoadHt(@Param("stencilId") int stencilId);

	List  getSysScraperByScraperCode(@Param("scraperCode") String scraperCode);

	List  getGScraperLoad(@Param("scraperId") int scraperId);

	int  getGScraperLoadCount(@Param("pdlineId") int pdlineId);

	void  updateGScraperLoad(@Param("paramMap") Map paramMap);

	void insertGScraperLoad(@Param("paramMap") Map paramMap);

	void isertScraperLoadHt(@Param("scraperId")  int scraperId);

	List  getStationNoFromDetail(@Param("woSequence")  String woSequence);

	void updateGwoMsl(@Param("paramMap") Map paramMap);

	void  insertGWoMslHt(@Param("woSequence")  String woSequence);

	void insertGWoMslHtAndStatus(@Param("woSequence")  String woSequence);

	void  updateGSmtStatusInTime(@Param("woSequence")  String woSequence);

	List  getGWoMsl(@Param("woSequence")  String woSequence);

	List  getGWoMslHt(@Param("machienId")  int machienId);

	int  getMslCountByStatus(@Param("param")  Map param);

	int  getgWoMslSubNum(@Param("paramMap") Map paramMap);

	void  insertGSmtStatus(@Param("paramMap") Map paramMap);

	void updateGWoMslHt(@Param("woSequence") String woSequence);

	int getGSmtStatusNumber(@Param("woSequence")  String woSequence);

	int getGWoMslDetailNumber(@Param("woSequence")  String woSequence);

	void  updateGConveyerStatus(@Param("paramMap")  Map paramMap);

	int  getGConveyerStatusNumber(@Param("machineId")  int machineId);

	void  insertGConveyerStatus(@Param("paramMap")  Map paramMap);

	List  selectGWoMsl( @Param("woSequence") String woSequence);

	void  updateGSmtStatusEmp(@Param("paramMap")  Map paramMap);

	void  deleteFromGSmtStatus(@Param("woSequence")  String woSequence);

	void  updateFeederStatusByWoSequence(@Param("paramMap")  Map paramMap);

	void  insertSysFeederHtByWoSequence(@Param("paramMap")  Map paramMap);

	List getStationNoFromDetailBySequence(@Param("paramMap")  Map paramMap);
}
