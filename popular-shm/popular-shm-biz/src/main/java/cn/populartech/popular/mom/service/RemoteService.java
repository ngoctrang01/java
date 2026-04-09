package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import com.alibaba.fastjson.JSONObject;

import java.util.List;
import java.util.Map;

public interface RemoteService {

	String checkStaff(String trev);

	String sjGo(JSONObject jsonParam);

	R getWoInfoBySerialNumber(JSONObject jsonParam);

	R getBomBySn(JSONObject jsonParam);

	R submitKeyparts(JSONObject jsonParam);


	String  sjnoGo(JSONObject jsonParam);

	List callProcedure(JSONObject jsonParam) throws Exception;

	 Map getTerminalByTerminalId(String tterminalid);

	R checkRoute(JSONObject jsonParam);


	Map getSnInfo(JSONObject jsonParam);

	R querygsndefect(JSONObject jsonParam);

	R updategsnkeyparts(JSONObject jsonParam);

	R updategsndefect(JSONObject jsonParam);

	R updategsnstatue(JSONObject jsonParam);


}
