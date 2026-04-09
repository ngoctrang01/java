package cn.populartech.popular.mom.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@Mapper
public interface RemoteServiceMapper {

		List getUserByUserName(@Param("paramMap") Map paramMap);

		List  getUserByUserId(@Param("userId") int userId);

		List  getGwoBase(@Param("workOrder") String workOrder);

		List  getWoInfoBySerialNumber(@Param("serialNumber") String serialNumber);

		List getTerminalByTerminalId(@Param("tterminalid") String tterminalid);

		List getGwobaseInfoBySerialNumber(@Param("serialNumber") String serialNumber);

		List getGSnStatusBySerialNumber(@Param("serialNumber") String serialNumber);

		List getGSnStatus(@Param("serialNumber") String serialNumber);

		int  updateGwoBaseStatue(@Param("paramMap") Map paramMap);

		int insertGwoBaseHt(@Param("workOrder") String workOrder);

		List getNextProcessIdByRouteid(@Param("routeId") int routeId);

		int  getGSnStatusCount(@Param("workOrder") String workOrder);

		List  getNextProcessIdByProcessId(@Param("paramMap") Map paramMap);

		int  updateGsnStatus(@Param("paramMap") Map paramMap);

		int insertGSnTravel(@Param("serialNumber") String serialNumber);

		List  getTimeSection(@Param("paramName") String paramName);

		List getSysPdline(int tlineid);

		List getgSnTravel(@Param("paramMap") Map paramMap);

		List getGSnCount(@Param("paramMap") Map paramMap);

		void insertGsnCount(@Param("paramMap") Map paramMap);

		void insertGsnCount2(@Param("paramMap") Map paramMap);

		void  updateGsnCount(@Param("paramMap") Map paramMap);

		void updateGsnCountFail(@Param("paramMap") Map paramMap);

		List  getSerialNumber(@Param("paramMap") Map paramMap);

		void updateRepassCount(@Param("paramMap") Map paramMap);

		void updateReFaileCount(@Param("paramMap") Map paramMap);

		int  getCountFromSysProcess(@Param("pprocessId") int pprocessId);
		void insertGsnTravelAssy(@Param("paramMap") Map paramMap);

		int  getcqtyCount(@Param("tterminalid") String tterminalid);

		int getSumCountn(@Param("paramMap") Map paramMap);

		int getStartProcessByRouteId(@Param("routeId") int routeId);

		void insertGSnDefect(@Param("paramMap") Map paramMap);

		List<Map> getBomByPartId(@Param("partId") int partId);

		List<Map> getBomInfoByBomId(@Param("paramMap") Map paramMAP);

		List<Map> getgsnkeyparts(@Param("serialNumber") String serialNumber);

		void insertgsnkeyparts(@Param("paramMap") Map paramMap);

		List<Map> getgsnKeyPartByItemPartSn(@Param("itemPartSn") String itemPartSn);


	    Map getSnInfo(@Param("paramMap") Map paramMap);

		List<Map> querygsndefect(@Param("paramMap") Map paramMap);

		void updategsnkeyparts(@Param("paramMap") Map paramMap);

		void updategsndefect(@Param("paramMap") Map paramMap);

		void updategsnstatue(@Param("paramMap") Map paramMap);




}
