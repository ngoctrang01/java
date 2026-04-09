package cn.populartech.popular.mom.service.impl;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysPartSnRuleEntity;
import cn.populartech.popular.mom.mapper.RemoteServiceMapper;
import cn.populartech.popular.mom.mapper.SequenceMapper;
import cn.populartech.popular.mom.service.RemoteService;
import cn.populartech.popular.mom.service.SysPartSnRuleService;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.*;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Date;


@Service
public class RemoteServiceImpl implements RemoteService {

	private static Logger logger = LoggerFactory.getLogger(RemoteServiceImpl.class);
	@Autowired
	private RemoteServiceMapper remoteServiceMapper;
	@Autowired
	private  SequenceMapper sequenceMapper;
	@Autowired
	private SysPartSnRuleService sysPartSnRuleService;

	@Override
	public String checkStaff(String trev) {
		Map partMap = new HashMap();
		partMap.put("tenantId",1);
		partMap.put("userName",trev);
		List userList = remoteServiceMapper.getUserByUserName(partMap);
		String msg = "";
		if(userList.size()>0){
			msg ="OK:员工号正常";
		}else{
			msg ="NG:系统无此员工，请确认员工号是否正常";
		}
		return msg;
	}

	@Override
	public String sjGo(JSONObject jsonParam) {
		//
		String tterminalid = jsonParam.getString("tterminalid");
		String  tsn = jsonParam.getString("tsn");
		//Date tnow =jsonParam.getDate("tnow");
		Date tnow =new Date();
		String  temp= jsonParam.getString("temp");
		int tenantId = jsonParam.getInteger("tenantId");
		String tres ="OK";

		//查找员工表 返回员工id  cempid
		Map  userMap = getUserByUserName(temp,tenantId);
		if(userMap.size()<=0){
			return "NG:无此员工,请确认输入的员工号是否正确："+temp;
		}
		//查找 sys_terminal 表 入参 tterminalid 返回  pline   pstage     pprocess
		int pline =0;
		int pstage=0;
		int pprocess =0;
		Map map = getTerminalByTerminalId(tterminalid);
		if(null ==map){
			return "NG:站点错误，请确认站点编码是否正确："+tterminalid;
		}
		pline =(int)map.get("pline");
		pstage =(int)map.get("pstage");
		pprocess =(int)map.get("pprocess");

		List snStatusList = remoteServiceMapper.getGSnStatus(tsn);
		if(null==snStatusList || snStatusList.size()==0){
			return "NG:条码错误，请确认条码是否正确："+tsn;
		}
		int pmodelid =0;
		if(null != snStatusList && snStatusList.size()>0){
			pmodelid = (int)((Map)snStatusList.get(0)).get("part_id");
		}

		Date intime =null;
		Date outtime =null;
		//查找 g_sn_status .serial_number = tsn   获取 b.work_order,b.part_id,in_pdline_time,out_pdline_time,rp_route
		boolean inFlag = updateGwoBase(pprocess,tsn,(long)userMap.get("userId"));
		boolean outFlag=false;
		String workOrder="";

		List  gsStausList = remoteServiceMapper.getGSnStatusBySerialNumber(tsn);
		if(null != gsStausList && gsStausList.size()>0){
			Map stausMap = (Map)gsStausList.get(0);
			 workOrder = (String)stausMap.get("work_order");
			String rpRoute = (String)stausMap.get("rp_route");
			if("N".equals(rpRoute)){
				outFlag =	updateOutPutQty(tsn,pprocess,(long)userMap.get("userId"));
			}
			if("Y".equals(rpRoute)){
				spChkLastProcess(tsn,pprocess,outFlag,tres);
			}
		}
		if(inFlag){
			intime =tnow;
		}
		if(outFlag){
			outtime=tnow;
		}
		sjTransationCount(pline,pstage,pprocess,(long)userMap.get("userId"),tnow,tsn,tterminalid,pmodelid,"OK",0,workOrder);
		sjUpdateSn(pline,pstage,pprocess,tterminalid,tsn,"0",tnow,(long)userMap.get("userId"),intime,outtime,(long)userMap.get("tenantId"));
		int  vQty =remoteServiceMapper.getCountFromSysProcess(pprocess);
		if( vQty > 0){
			Map  assymap = new HashMap();
			assymap.put("WORK_ORDER",workOrder);
			assymap.put("serialNumber",tsn);
			assymap.put("PART_ID",pmodelid);
			assymap.put("PDLINE_ID",pline);
			assymap.put("STAGE_ID",pstage);
			assymap.put("PROCESS_ID",pprocess);
			assymap.put("TERMINAL_ID",tterminalid);
			assymap.put("OUT_PROCESS_TIME",tnow);
			assymap.put("EMP_ID",(long)userMap.get("userId"));
			remoteServiceMapper.insertGsnTravelAssy(assymap);
		}
		int cqty = remoteServiceMapper.getcqtyCount(tterminalid);
		if(cqty>0){
			Map sumMap = new HashMap();
			sumMap.put("two",workOrder);
			sumMap.put("tprocessid",pprocess);
			int sunCount = remoteServiceMapper.getSumCountn(sumMap);
			tres =tres+",Pass Qty : "+sunCount;
			//   TRES:=TRES ||',Pass Qty : '||TO_CHAR(v_passqty);
		}

		return tres;
	}

	@Override
	public R getWoInfoBySerialNumber(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("serialNumber");
		List<Map> list = remoteServiceMapper.getWoInfoBySerialNumber(serialNumber);
		if(null ==list ||list.size()==0){
			return R.failed("序列号错误！");
		}
		return R.ok(list);
	}

	@Override
	public R getBomBySn(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("serialNumber");

		List<Map> list = remoteServiceMapper.getWoInfoBySerialNumber(serialNumber);
		if(null ==list ||list.size()==0){
			return R.failed("序列号错误！");
		}
		int partId =(int)list.get(0).get("part_id");
		//根据料号查BOM
		List<Map> bomList = remoteServiceMapper.getBomByPartId(partId);
		if(null ==bomList || bomList.size()==0){
			return R.failed("工单料号未配置BOM信息！");
		}
		int bomId = (int)bomList.get(0).get("bom_id");
		Map paramMAP = new HashMap();
		paramMAP.put("bomId",bomId);
		if(null != jsonParam.getInteger("processId")){
			paramMAP.put("processId",jsonParam.getInteger("processId"));
		}

		List<Map> bomInfoList = remoteServiceMapper.getBomInfoByBomId(paramMAP);
		if(null ==bomInfoList||bomInfoList.size()==0){
			return R.failed("BOM未配置子料号信息！");
		}
		List<Map> keypartsList = remoteServiceMapper.getgsnkeyparts(serialNumber);
		for(int i = 0;i<bomInfoList.size();i++){
			int itemPartId =(int)bomInfoList.get(i).get("item_part_id");
			int count = (int)bomInfoList.get(i).get("item_count");
			for(int j = 0;j<keypartsList.size();j++){
				if(itemPartId ==(int)keypartsList.get(j).get("item_part_id")){
					count =count-1;
				}
			}
			bomInfoList.get(i).put("item_count",count);
		}
		Map returnMap = new HashMap();
		returnMap.put("workInfo",list.get(0));
		returnMap.put("bomInfo",bomList.get(0));
		returnMap.put("bomInfoList",bomInfoList);
		returnMap.put("alreadyList",keypartsList);
		return R.ok(returnMap);
	}

	@Override
	public R submitKeyparts(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("tsn");
		jsonParam.put("serialNumber",serialNumber);
		String childSn = jsonParam.getString("childSn");
		String terminalId = jsonParam.getString("tterminalid");
		int tenantId = jsonParam.getIntValue("tenantId");
		List<Map> pkList =remoteServiceMapper.getgsnKeyPartByItemPartSn(childSn);
		if(null !=pkList && pkList.size()>0){
			return R.failed("组装条码："+childSn+"已经组装在FSN:"+pkList.get(0).get("SERIAL_NUMBER"));
		}
		List<Map> list = remoteServiceMapper.getWoInfoBySerialNumber(serialNumber);
		int partId = (int)list.get(0).get("part_id");
		String workOrder = (String)list.get(0).get("WORK_ORDER");
		List<Map> childlist = remoteServiceMapper.getWoInfoBySerialNumber(childSn);
		String itemGroup = "";
		int itemPartId =0;
		int processId = 0;
		processId = (int)list.get(0).get("WIP_PROCESS");

		if(null == childlist||childlist.size()==0){
			//查特征码
			SysPartSnRuleEntity ruleEntity = new SysPartSnRuleEntity();
			ruleEntity.setParentPartId(partId);
			QueryWrapper<SysPartSnRuleEntity> wrapper = Wrappers.query(ruleEntity);
			List<Map<String, Object>> ruleEntityList =sysPartSnRuleService.listMaps(wrapper);
			if(null ==ruleEntityList ||ruleEntityList.size()==0){
				return R.failed("子条码错误！！");
			}
			for(Map map : ruleEntityList){
				boolean isTrue = false;
				String fix1 = (String)map.get("fix1");
				if(StringUtils.isNotBlank(fix1)){
					int from1 = (int)map.get("from1")-1;
					int to1 = (int)map.get("to1");
					if(to1>childSn.length()){
						isTrue =false;
					}else{
						if(fix1.equals(childSn.substring(from1,to1))){
							isTrue=true;
						}else{
							isTrue=false;
						}
					}
				}
				String fix2 = (String)map.get("fix2");
				if(StringUtils.isNotBlank(fix2)){
					int from2 = (int)map.get("from2")-1;
					int to2 = (int)map.get("to2");
					if(fix2.equals(childSn.substring(from2,to2))){
						isTrue=true;
					}else{
						isTrue=false;
					}
				}

				if(isTrue){
					if(childSn.length() != (int)map.get("length1")){
						//isTrue =false;
						return R.failed("子条码错误！！");
					}
					itemPartId =(int)map.get("part_id");
				}
			}
		}else{
			 itemPartId = (int)childlist.get(0).get("part_id");
		}
		if(itemPartId ==0){
			return R.failed("子条码错误！！");
		}
		jsonParam.put("processId",processId);
		R r =getBomBySn(jsonParam);
		boolean isSon= false;
 		List<Map> bomInfoList =(List)((Map)r.getData()).get("bomInfoList");
		for(int i = 0;i<bomInfoList.size();i++){
			if(itemPartId == (int)bomInfoList.get(i).get("item_part_id")){
				isSon =true;
				int itemCount = (int)bomInfoList.get(i).get("item_count");
				itemGroup =(String)bomInfoList.get(i).get("ITEM_GROUP");
				if(itemCount ==0){
					return R.failed("料号组装已满！");
				}
				break;
			}
		}
		if(!isSon){
			return  R.failed("料号不再BOM范围内！");
		}
		List<Map> alreadyList =(List)((Map)r.getData()).get("alreadyList");
		if(null !=alreadyList && alreadyList.size()>0){
			for(Map map : alreadyList){
				String alreSn = (String)map.get("item_part_sn");
				if(childSn.equals(alreSn)){
					return R.failed(childSn +"已经组装！");
				}
			}
		}
		int pline =0;
		int pstage=0;
		int pprocess =0;
		Map map = getTerminalByTerminalId(terminalId);
		if(null ==map){
			return R.failed("NG:站点错误，请确认站点编码是否正确："+terminalId);
		}
		pline =(int)map.get("pline");
		pstage =(int)map.get("pstage");
		pprocess =(int)map.get("pprocess");

		Map map1 = new HashMap();
		map1.put("WORK_ORDER",workOrder);
		map1.put("SERIAL_NUMBER",serialNumber);
		map1.put("PROCESS_ID",pprocess);
		map1.put("ITEM_PART_ID",itemPartId);
		map1.put("ITEM_PART_SN",childSn);
		map1.put("ITEM_GROUP",itemGroup);
		map1.put("PDLINE_ID",pline);
		map1.put("STAGE_ID",pstage);
		map1.put("TERMINAL_ID",terminalId);
		map1.put("TENANT_ID",tenantId);
		logger.error("submitKeyparts:  insert start serialNumber"+serialNumber+"!!"+childSn+"time"+System.currentTimeMillis());
		remoteServiceMapper.insertgsnkeyparts(map1);
		logger.error("submitKeyparts: insert end  serialNumber"+serialNumber+"!!"+childSn+"time"+System.currentTimeMillis());
		return R.ok("OK");
	}

	@Override
	@Transactional
	public String sjnoGo(JSONObject jsonParam) {
		String tterminalid = jsonParam.getString("tterminalid");
		int tenantId = jsonParam.getIntValue("tenantId");
		String  tsn = jsonParam.getString("tsn");
		//Date tnow =jsonParam.getDate("tnow");
		Date tnow =new Date();
		String  temp= jsonParam.getString("temp");
		JSONArray defectList = jsonParam.getJSONArray("defectList");
		Map userMap = getUserByUserName(temp,tenantId);
		if(userMap.size()<=0){
			return "NG:无此员工,请确认输入的员工号是否正确："+temp;
		}
		int pline =0;
		int pstage=0;
		int pprocess =0;
		Map map = getTerminalByTerminalId(tterminalid);
		if(null ==map){
			return "NG:站点错误，请确认站点编码是否正确："+tterminalid;
		}
		pline =(int)map.get("pline");
		pstage =(int)map.get("pstage");
		pprocess =(int)map.get("pprocess");


		List snStatusList = remoteServiceMapper.getGSnStatus(tsn);
		int statusProcessId =0;
		String rpRoute = "";
		String workOrder ="";
		int pmodelid =0;
		int nextProcess =0;
		int wip_process = 0;


		if(null != snStatusList && snStatusList.size()>0){
			pmodelid = (int)((Map)snStatusList.get(0)).get("part_id");
			statusProcessId = (int)((Map)snStatusList.get(0)).get("process_id");
			rpRoute  =(String)((Map)snStatusList.get(0)).get("rp_route");
			workOrder =(String)((Map)snStatusList.get(0)).get("work_order");
			nextProcess =(int)((Map)snStatusList.get(0)).get("next_process");
			wip_process=(int)((Map)snStatusList.get(0)).get("wip_process");
		}

		Map paramMap = new HashMap();
		paramMap.put("SERIAL_NUMBER",tsn);
		paramMap.put("WORK_ORDER",workOrder);
		paramMap.put("PART_ID",pmodelid);
		paramMap.put("TERMINAL_ID",tterminalid);
		paramMap.put("STAGE_ID",pstage);
		paramMap.put("PROCESS_ID",pprocess);
		paramMap.put("PDLINE_ID",pline);
		paramMap.put("TEST_EMP_ID",(long)userMap.get("userId"));
		paramMap.put("RP_STATUS","1");
		paramMap.put("TENANT_ID",tenantId);


		if(pprocess != statusProcessId ||  0 != wip_process){
			if("N".equals(rpRoute)){
//				String flag = sjChkWoInput(workOrder);
//				if("OK".equals(flag)){
					updateGwoBase(pprocess,tsn,(long)userMap.get("userId"));
					sjTransationCount(pline,pstage,pprocess,(long)userMap.get("userId"),tnow,tsn,tterminalid,pmodelid,"OK",1,workOrder);
					sjUpdateSn(pline,pstage,pprocess,tterminalid,tsn,"1",tnow,(long)userMap.get("userId"),tnow,null,tenantId);
					insertGSnDefect(paramMap,defectList);
//				}else{
//					return flag;
//				}
			}
		}
		return null;
	}

	private void insertGSnDefect(Map paramMap ,JSONArray defectList) {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd");
		String dateCode = LocalDateTime.now().format(fmt);
		for(int i = 0;i<defectList.size();i++){
			JSONObject obj = defectList.getJSONObject(i);
			String seq = sequenceMapper.getSequence("seq_defect")+"";
			paramMap.put("RECID",dateCode+fill(seq,'0',5,false));
			paramMap.put("DEFECT_ID",obj.getIntValue("id"));
			remoteServiceMapper.insertGSnDefect(paramMap);
		}
	}

	public static String fill(String src, char fillChar, int len, boolean isRight) {
		if (src == null || fillChar == '\0')
			return null;
		StringBuffer sb = new StringBuffer();
		if (src.getBytes().length >= len)
			return src;
		for (int i = 0; i < len - src.getBytes().length; i++) {
			sb.append(fillChar);
		}
		if (isRight)
			sb.insert(0, src);
		else
			sb.append(src);
		return sb.toString();
	}

	@Override
	public List callProcedure(JSONObject jsonParam) throws Exception {
		String sql = jsonParam.getString("sql");
		Connection connection =getConnection();
		PreparedStatement statement =null;
		List list = new ArrayList();
		ResultSet resultSet =null;
			statement =connection.prepareStatement(sql);
			if((sql.toUpperCase()).contains("SELECT")){
				resultSet =statement.executeQuery();
			}else{
				statement.executeUpdate(sql);
				return new ArrayList();
			}
			ResultSetMetaData md = resultSet.getMetaData();
			int columnCount = md.getColumnCount();
			while (resultSet.next()) {
				Map rowData = new HashMap();
				for (int i = 1; i <= columnCount; i++) {
					rowData.put(md.getColumnName(i), resultSet.getObject(i));
				}
				list.add(rowData);
			}
		closeCoonection(connection,statement,resultSet);
		return list;
	}

	private void closeCoonection(Connection connection,PreparedStatement statement,ResultSet resultSet){
		try {
			resultSet.close();
			statement.close();
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
	private Connection getConnection(){
		Connection connection=null;
		String driverName="com.mysql.cj.jdbc.Driver";//SQL数据库引擎
		String dbURL="jdbc:mysql://127.0.0.1:3306/popularx?useSSL=false&useServerPrepStmts=true";//数据源  ！！！注意若出现加载或者连接数据库失败一般是这里出现问题
		String Name="root";
		String Pwd="Popular@123";
		try{
			Class.forName(driverName);
			connection= DriverManager.getConnection(dbURL,Name,Pwd);
		}catch(Exception e){
			logger.error("获取CAPP数据库连接失败"+e.toString());
		}
		return  connection;
	}

	private String sjChkWoInput(String workOrder){
		List baseList = remoteServiceMapper.getGwoBase(workOrder);
		String  returnString ="OK";
		if(null != baseList && baseList.size()>0){
			 String woStatus = (String)((Map)baseList.get(0)).get("WO_STATUS");
			 if("0".equals(woStatus)){
				 returnString ="WO INIT";
			 }
			if("1".equals(woStatus)){
				returnString ="WO PREPARE";
			}
			if("4".equals(woStatus)){
				returnString ="WO HOLD";
			}
			if("5".equals(woStatus)){
				returnString ="WO CANCEL";
			}
			if("6".equals(woStatus)){
				returnString ="WO COMPLETE "+workOrder;
			}
		}else{
			returnString ="WO ERR";
		}
		return  returnString;
	}

	public Map getUserByUserName(String userName,int tenantId){
		Map partMap = new HashMap();
		partMap.put("tenantId",tenantId);
		partMap.put("userName",userName);
		List userList = remoteServiceMapper.getUserByUserName(partMap);
		Map returnMap = new HashMap();
		if(null != userList && userList.size()>0){
			returnMap.put("userId",(long)((Map)userList.get(0)).get("EMPID"));
			returnMap.put("tenantId",((Map)userList.get(0)).get("tenantId"));
		}
		return returnMap;
	}

	public Map getTerminalByTerminalId(String tterminalid){
		int pline =0;int pstage=0;int pprocess=0;
		List terminalList = remoteServiceMapper.getTerminalByTerminalId(tterminalid);
		Map map = new HashMap();
		if(null !=terminalList && terminalList.size()>0 ){
			Map terminalBean = (Map)terminalList.get(0);
			pline =(int)terminalBean.get("PDLINE_ID");
			pstage =(int)terminalBean.get("STAGE_ID");
			pprocess =(int)terminalBean.get("PROCESS_ID");
			map.put("pline",pline);
			map.put("pstage",pstage);
			map.put("pprocess",pprocess);
		}else{
			return null;
		}
		return map;
	}

	@Override
	public R checkRoute(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("serialNumber");

		///add by hua 2025、07、04
		if (StringUtils.isEmpty(serialNumber))
		{
			serialNumber = jsonParam.getString("trev");
		}
		int terminalId = jsonParam.getIntValue("terminalId");
		int processId = jsonParam.getIntValue("processId");
		List<Map> list = remoteServiceMapper.getWoInfoBySerialNumber(serialNumber);
		if(null ==list || list.size()==0){
			return R.failed("序列号不存在！");
		}
		if("9".equals(list.get(0).get("wo_status"))){
			return R.failed("订单已经锁定，不能进行过站操作！");
		}
		int routeId=0;

		if(null != list.get(0).get("ROUTE_ID")){
			 routeId = (int)list.get(0).get("ROUTE_ID");
		}else if (null !=list.get(0).get("part_route_id") ){
			routeId = (int)list.get(0).get("part_route_id");
		}else if(null !=list.get(0).get("model_route_id") ){
			routeId = (int)list.get(0).get("model_route_id");
		}
		if(routeId ==0){
			return R.failed("NG：未绑定工艺流程。");
		}
		int wipProcess= 0;
		int startProcess = remoteServiceMapper.getStartProcessByRouteId(routeId);
		if(null !=list.get(0).get("WIP_PROCESS")){
			wipProcess =(int)list.get(0).get("WIP_PROCESS");
			if(processId !=startProcess){
				if(processId != wipProcess){
					return R.failed("NG：制程不对应！");
				}
			}else{
				if(wipProcess!=0){
					return R.failed("NG：序列号已投入过站，请勿重复操作！");
				}
			}
		}

//		if(null !=list.get(0).get("TERMINAL_ID")){
//				if(terminalId != (int)list.get(0).get("TERMINAL_ID")){
//					return R.failed("站点不匹配！");
//				}
//		}else {
//			return R.failed("站点错误！");
//		}
		return R.ok(list);
	}

	@Override
	public R querygsndefect(JSONObject jsonParam) {
		Map paramMap = new HashMap();
		String serialNumber = jsonParam.getString("serialNumber");
		String queryFlag = jsonParam.getString("queryFlag");
		int tenantId = jsonParam.getIntValue("tenantId");
		paramMap.put("serialNumber",serialNumber);
		paramMap.put("tenantId",tenantId);
		List<Map> list = remoteServiceMapper.querygsndefect(paramMap);
		if(StringUtils.isNotBlank(queryFlag)){
			return  R.ok(list);
		}
		Map<String,Map> map = new HashMap<>();
		if(list != null && list.size()>0){
			for(Map map1 :list ){
				String sn =(String)map1.get("SERIAL_NUMBER");
				if(map.containsKey(sn)){
					String a= 	(String)map.get(sn).get("defect_name");
					a =a+","+map1.get("defect_name");
					map.get(sn).put("defect_name",a);
				}else{
					map.put(sn,map1);
				}
			}
		}
		List<Map> lsit = new ArrayList<>(map.values());
		return R.ok(lsit);
	}

	@Override
	public R updategsnkeyparts(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("serialNumber");
		int  itemPartId = jsonParam.getIntValue("itemPartId");
		String newSn = jsonParam.getString("newSn");
		Map map = new HashMap();
		map.put("serialNumber",serialNumber);
		map.put("itemPartId",itemPartId);
		map.put("newSn",newSn);
		remoteServiceMapper.updategsnkeyparts(map);
		return R.ok("OK");
	}

	@Override
	public R updategsndefect(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("serialNumber");
		int  defectId = jsonParam.getIntValue("defectId");
		String rpStatus = jsonParam.getString("rpStatus"); //ok 0 NG 1
		Map map = new HashMap();
		map.put("serialNumber",serialNumber);
		map.put("defectId",defectId);
		map.put("rpStatus",rpStatus);
		remoteServiceMapper.updategsndefect(map);
		Map paramMap =new HashMap();
		paramMap.put("serialNumber",serialNumber);
		List<Map> list = remoteServiceMapper.querygsndefect(paramMap);
		if(null ==list || list.size()==0){
			PopularUser user =SecurityUtils.getUser();
			jsonParam.put("tsn",serialNumber);
			jsonParam.put("temp",user.getName());
			jsonParam.put("tenantId",user.getTenantId());
			sjGo(jsonParam);
		}
		return R.ok("OK");
	}

	@Override
	public R updategsnstatue(JSONObject jsonParam) {
		String serialNumber = jsonParam.getString("serialNumber");
		String workFlag = jsonParam.getString("workFlag"); //报废 1
		Map map = new HashMap();
		map.put("serialNumber",serialNumber);
		map.put("workFlag",workFlag);
		remoteServiceMapper.updategsnstatue(map);
		return R.ok("OK");
	}

	public boolean updateGwoBase(int tprocessid , String tsn,long  cempid ){
		 List baseInfoList = remoteServiceMapper.getGwobaseInfoBySerialNumber(tsn);
		 boolean flag = false;
		 String woStatus = "";
		 String workOrder ="";
		 if(null != baseInfoList && baseInfoList.size()>0){
		 	Map map = (Map)baseInfoList.get(0);
			int routeId = (int)map.get("route_id");
			int stateRouteId = (int)map.get("state_route_id");
			int processId =(int)map.get("process_id");
			int startProcessId = (int)map.get("start_process_id");
		//	Date inPdlineTime = (Date) map.get("in_pdline_time");
			woStatus =(String) map.get("wo_status");
			workOrder =(String)map.get("work_order");
			if(routeId !=stateRouteId){
				if(processId ==0 && null== map.get("in_pdline_time") ){
					flag=true;
				}
			}else{
				if(startProcessId ==tprocessid && null == map.get("in_pdline_time")){
					flag=true;
				}
			}
		}

		if(flag){
				if("2".equals(woStatus)){
					Map paramMap = new HashMap();
					paramMap.put("status","3");
					paramMap.put("workOrder",workOrder);
					paramMap.put("userId",cempid);
					remoteServiceMapper.updateGwoBaseStatue(paramMap);
					remoteServiceMapper.insertGwoBaseHt(workOrder);
				}else{
					Map paramMap = new HashMap();
					paramMap.put("workOrder",workOrder);
					remoteServiceMapper.updateGwoBaseStatue(paramMap);
				}
		}

		return flag;

	}

	public boolean updateOutPutQty( String tsn,int pprocess,long cempid){
		List baseInfoList = remoteServiceMapper.getGwobaseInfoBySerialNumber(tsn);
		boolean flag = false;
		String workOrder ="";
		int  outPutQty =0;
		int errorQty =0;
		int  targetQty= 0;
		if(null != baseInfoList&& baseInfoList.size()>0){
			Map map = (Map)baseInfoList.get(0);
			int routeId = (int)map.get("route_id");
			int stateRouteId = (int)map.get("state_route_id");
			int endProcessId = (int)map.get("end_process_id");
			if(null !=map.get("output_qty")){
				outPutQty = (int)map.get("output_qty");
			}
			if(null !=map.get("target_qty")){
				targetQty = (int)map.get("target_qty");
			}

			if(null !=map.get("error_qty")){
				errorQty = (int)map.get("error_qty");
			}
			workOrder =(String)map.get("work_order");

			if(routeId !=stateRouteId){
				List<Map> processList = remoteServiceMapper.getNextProcessIdByRouteid(stateRouteId);
				if(null == processList||processList.size()<=0){
					flag =false;
				}else{
					Map processMap = (Map)processList.get(0);
					int nextProcessId = Integer.valueOf((String)processMap.get("PROCESS_ID"));
					if(pprocess ==nextProcessId && null ==map.get("out_pdline_time")){
						flag =true;
					}
				}
			}else{
				//cendp = tprocessid) AND (coutpdline IS NULL
				if(endProcessId ==pprocess && null ==map.get("out_pdline_time")){
					flag =true;
				}
			}
		}

		if(flag){
			int count = remoteServiceMapper.getGSnStatusCount(workOrder);
			int total = outPutQty+count+errorQty+1;
			if(total>targetQty){
				Map paramMap = new HashMap();
				paramMap.put("status","6");
				paramMap.put("workOrder",workOrder);
				paramMap.put("userId",cempid);
				remoteServiceMapper.updateGwoBaseStatue(paramMap);
				remoteServiceMapper.insertGwoBaseHt(workOrder);
			}else{
				Map paramMap = new HashMap();
				paramMap.put("workOrder",workOrder);
				remoteServiceMapper.updateGwoBaseStatue(paramMap);
			}
		}
		return  flag;
	}

	public void  spChkLastProcess(String tsn, int tprocessId,boolean outFlag,String tres){
		tres    = "OK";
		outFlag = false;
		int vprocessId =0;
		List baseInfoList = remoteServiceMapper.getGwobaseInfoBySerialNumber(tsn);
		if(null != baseInfoList && baseInfoList.size()>0){
			Map map = (Map)baseInfoList.get(0);
			int routeId = (int)map.get("route_id");
			List<Map> processList = 	remoteServiceMapper.getNextProcessIdByRouteid(routeId);
			if(null !=processList && processList.size()>0 ){
				Map processMap = (Map)processList.get(0);
				vprocessId = (int)processMap.get("next_process_id");
			}else{
				vprocessId =0;
			}
			if(vprocessId ==tprocessId){
				outFlag=true;
			}
		}else{
			tres = "NO SN";
		}
	}

	public void  sjTransationCount(int tlineId ,int tstageid ,int tprocessId ,long temp,
								   Date tnow,String tsn,String pwo ,int pmodelid,String tres, int flag ,String workOrder){
		String cTime="";
		int cCount =0;
		int  crework =0;
		String  crowid ="0";
		SimpleDateFormat formatter = new SimpleDateFormat( "yyyyMMdd");
		String cworkdate = formatter.format(tnow);
		List<Map> timeList = remoteServiceMapper.getTimeSection("TIME_SECTION");
		if(null !=timeList && timeList.size()>0){
			cTime =(String)((Map)(timeList.get(0))).get("param_value");
		}else{
			cTime="60";
		}
		cCount =Integer.parseInt(cTime);
		int hours = tnow.getHours();
		Map map = new HashMap();
		map.put("workOrder",workOrder);
		map.put("serialNumber",tsn);
		map.put("processId",tprocessId);
		List travelList = remoteServiceMapper.getgSnTravel(map);
		if(null != travelList && travelList.size()>0){
			crework =1;
			crowid="1";
		}
		Map countMap = new HashMap();
		countMap.put("workOrder",workOrder);
		countMap.put("pdlineId",tlineId);
		countMap.put("stageId",tstageid);
		countMap.put("partId",pmodelid);
		countMap.put("processId",tprocessId);
		List snCountList = remoteServiceMapper.getGSnCount(countMap);
		if(null !=snCountList && snCountList.size()>0){
			crowid ="1";
		}else{
			crowid ="0";
		}

		if(crework ==0){
			 if(flag ==0){
					if("0".equals(crowid)){
						Map insertMap = new HashMap();
						insertMap.put("workOrder",workOrder);
						insertMap.put("partId",pmodelid);
						insertMap.put("pdlineId",tlineId);
						insertMap.put("stageId",tstageid);
						insertMap.put("processId",tprocessId);
						insertMap.put("workDate",cworkdate);
						insertMap.put("workTime",hours);
						insertMap.put("passQty",1);
						insertMap.put("failQty",0);
						insertMap.put("repassQty",0);
						insertMap.put("refailQty",0);
						insertMap.put("outputQty",1);
						remoteServiceMapper.insertGsnCount(insertMap);
					}else{
						Map updateMap = new HashMap();
						updateMap.put("workOrder",workOrder);
						updateMap.put("pdlineId",tlineId);
						updateMap.put("stageId",tstageid);
						updateMap.put("partId",pmodelid);
						updateMap.put("processId",tprocessId);
						remoteServiceMapper.updateGsnCount(updateMap);
					}
			 }else{
				 if("0".equals(crowid)){
					 Map insertMap = new HashMap();
					 insertMap.put("workOrder",workOrder);
					 insertMap.put("partId",pmodelid);
					 insertMap.put("pdlineId",tlineId);
					 insertMap.put("stageId",tstageid);
					 insertMap.put("processId",tprocessId);
					 insertMap.put("workDate",cworkdate);
					 insertMap.put("workTime",hours);
					 insertMap.put("passQty",0);
					 insertMap.put("failQty",1);
					 insertMap.put("repassQty",0);
					 insertMap.put("refailQty",0);
					 insertMap.put("outputQty",0);
					 remoteServiceMapper.insertGsnCount(insertMap);
				 }else{
					 Map updateMap = new HashMap();
					 updateMap.put("workOrder",workOrder);
					 updateMap.put("pdlineId",tlineId);
					 updateMap.put("stageId",tstageid);
					 updateMap.put("partId",pmodelid);
					 updateMap.put("processId",tprocessId);
					 remoteServiceMapper.updateGsnCountFail(updateMap);
				 }
			 }
		}else{
			int cOutputQty =0;
				if(flag ==0){
					Map querymap = new HashMap();
					querymap.put("workOrder",workOrder);
					querymap.put("serialNumber",tsn);
					querymap.put("processId",tprocessId);
					List serverList = remoteServiceMapper.getSerialNumber(querymap);
					if(null ==serverList||serverList.size()<=0){
						cOutputQty =1;
					}
					if("0".equals(crowid)){
						Map insertMap = new HashMap();
						insertMap.put("workOrder",workOrder);
						insertMap.put("partId",pmodelid);
						insertMap.put("pdlineId",tlineId);
						insertMap.put("stageId",tstageid);
						insertMap.put("processId",tprocessId);
						insertMap.put("workDate",cworkdate);
						insertMap.put("workTime",hours);
						insertMap.put("passQty",0);
						insertMap.put("failQty",0);
						insertMap.put("repassQty",1);
						insertMap.put("refailQty",0);
						insertMap.put("outputQty",cOutputQty);
						remoteServiceMapper.insertGsnCount(insertMap);
					}else{
						Map updateMap = new HashMap();
						updateMap.put("workOrder",workOrder);
						updateMap.put("pdlineId",tlineId);
						updateMap.put("stageId",tstageid);
						updateMap.put("partId",pmodelid);
						updateMap.put("processId",tprocessId);
						updateMap.put("count",cOutputQty);
						remoteServiceMapper.updateRepassCount(updateMap);
					}
				}else{
					if("0".equals(crowid)){
						Map insertMap = new HashMap();
						insertMap.put("workOrder",workOrder);
						insertMap.put("partId",pmodelid);
						insertMap.put("pdlineId",tlineId);
						insertMap.put("stageId",tstageid);
						insertMap.put("processId",tprocessId);
						insertMap.put("workDate",cworkdate);
						insertMap.put("workTime",hours);
						insertMap.put("passQty",0);
						insertMap.put("failQty",0);
						insertMap.put("repassQty",0);
						insertMap.put("refailQty",1);
						insertMap.put("outputQty",0);
						remoteServiceMapper.insertGsnCount(insertMap);
					}else{
						Map updateMap = new HashMap();
						updateMap.put("workOrder",workOrder);
						updateMap.put("pdlineId",tlineId);
						updateMap.put("stageId",tstageid);
						updateMap.put("partId",pmodelid);
						updateMap.put("processId",tprocessId);
						remoteServiceMapper.updateReFaileCount(updateMap);
					}

				}
		}

	}


	private void getPdlineShift(int tlineid ,Date tnow,int pshiftId,int pworkDay){
		remoteServiceMapper.getSysPdline(tlineid);
	}

	private void sjUpdateSn(int tlineid, int tstageid,int tprocessid,String tterminalid,String tsn,String tStatus,
				Date tnow, long tempid,Date intime ,Date outtime,long tenantId){
		List snStatusList = remoteServiceMapper.getGSnStatusBySerialNumber(tsn);
		int nextProcessId = 0;
		String rpRouteId="";
		String workOrder="";
		if(null != snStatusList && snStatusList.size()>0){
			Map map = (Map)snStatusList.get(0);
			int routeId = (int)map.get("route_id");
			 workOrder =(String)map.get("work_order");
			 rpRouteId = (String)map.get("rp_route");
			Map paramMap = new HashMap();
			paramMap.put("routeId",routeId);
			paramMap.put("processId",tprocessid);
			paramMap.put("result",tStatus);
			List lsit =remoteServiceMapper.getNextProcessIdByProcessId(paramMap);
			if(null!=lsit&&lsit.size()>0){
				nextProcessId =Integer.valueOf((String)((Map)lsit.get(0)).get("next_process_id"));
			}
			if(tnow ==outtime){
				nextProcessId =0;
			}
		}
		Map paramMap = new HashMap();
		paramMap.put("pdlineId",tlineid);
		paramMap.put("stageId",tstageid);
		paramMap.put("processId",tprocessid);
		paramMap.put("terminalId",tterminalid);
		paramMap.put("currentStatus",tStatus);
		paramMap.put("inProcessTime",tnow); //todo
		paramMap.put("outProcessTime",tnow);
		paramMap.put("inPdlineTime",intime);
		paramMap.put("outPdlineTime",outtime);
		paramMap.put("empId",tempid);
		paramMap.put("wipProcess",nextProcessId);
		paramMap.put("rpRoute",rpRouteId);
		paramMap.put("serialNumber",tsn);
		paramMap.put("TENANT_ID",tenantId);
		remoteServiceMapper.updateGsnStatus(paramMap);
		remoteServiceMapper.insertGSnTravel(tsn);

	}

	 /*
	  * @description: Sn 详细信息
	  * @author 有点慌
	  * @date 2025/7/3 18:01
	  * @version 1.0
	  */
	public Map getSnInfo(JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		Integer tenantId =user.getTenantId().intValue();
		Map snMap=new HashMap();
		snMap.put("serialNumber",jsonParam.get("serialNumber"));
		snMap.put("tenantId",tenantId);
		return  remoteServiceMapper.getSnInfo(snMap);
	}



}
