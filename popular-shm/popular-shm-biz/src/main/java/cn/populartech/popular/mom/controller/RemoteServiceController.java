package cn.populartech.popular.mom.controller;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.dto.ReportDto;
import cn.populartech.popular.mom.remoteEntity.*;
import cn.populartech.popular.mom.service.PdaService;
import cn.populartech.popular.mom.service.RemoteService;
import cn.populartech.popular.mom.service.ReportSqlService;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSONObject;
import lombok.RequiredArgsConstructor;
import org.jsoup.internal.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/momRemote")
public class RemoteServiceController {
	private static Logger logger = LoggerFactory.getLogger(RemoteServiceController.class);

	@Autowired
	private RemoteService remoteService;
	@Autowired
	private  PdaService pdaService;
	@Autowired
	private ReportSqlService reportSqlService;


	@Inner(value = false)
	@PostMapping("/checkStaff")
	public R checkStaff(@RequestBody JSONObject jsonParam) {
		logger.info("getMission>>>>>>>"+jsonParam.toJSONString());
		String trev =jsonParam.getString("TREV");
		return R.ok( remoteService.checkStaff(trev));
	}


	@Inner(value = false)
	@PostMapping("/getWoInfoBySerialNumber")
	public R getWoInfoBySerialNumber(@RequestBody JSONObject jsonParam){
		logger.info("getWoInfoBySerialNumber>>>>>>>"+jsonParam.toJSONString());
		return R.ok( remoteService.getWoInfoBySerialNumber(jsonParam));
	}



	@Inner(value = false)
	@PostMapping("/sjGo")
	public R sjGo(@RequestBody JSONObject jsonParam) {
		logger.info("sjGo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( remoteService.sjGo(jsonParam));
	}

	@PostMapping("/getBomBySn")
	public R getBomBySn(@RequestBody JSONObject jsonParam){
		logger.info("getBomBySn>>>>>>>"+jsonParam.toJSONString());
		return  remoteService.getBomBySn(jsonParam);
	}

	@PostMapping("/submitKeyparts")
	public R submitKeyparts(@RequestBody JSONObject jsonParam){
		logger.info("submitKeyparts>>>>>>>"+jsonParam.toJSONString()+"time :"+System.currentTimeMillis());
		return  remoteService.submitKeyparts(jsonParam);
	}

	@Inner(value = false)
	@PostMapping("/sjnoGo")
	public R sjnoGo(@RequestBody JSONObject jsonParam) {
		logger.info("getMission>>>>>>>"+jsonParam.toJSONString());
		return R.ok( remoteService.sjnoGo(jsonParam));
	}

	@PostMapping("/checkRoute")
	public R checkRoute(@RequestBody JSONObject jsonParam){
		logger.info("checkRoute>>>>>>>"+jsonParam.toString());
		return remoteService.checkRoute(jsonParam);
	}


	@PostMapping("/querygsndefect")
	public R querygsndefect(@RequestBody JSONObject jsonParam){
		logger.info("querygsndefect>>>>>>>"+jsonParam.toString());
		return remoteService.querygsndefect(jsonParam);
	}

	@PostMapping("/updategsnkeyparts")
	public R updategsnkeyparts(@RequestBody JSONObject jsonParam){
		logger.info("updategsnkeyparts>>>>>>>"+jsonParam.toString());
		return remoteService.updategsnkeyparts(jsonParam);
	}

	@PostMapping("/updategsndefect")
	public R updategsndefect(@RequestBody JSONObject jsonParam){
		logger.info("updategsndefect>>>>>>>"+jsonParam.toString());
		return remoteService.updategsndefect(jsonParam);
	}


	@PostMapping("/updategsnstatue")
	public R updategsnstatue(@RequestBody JSONObject jsonParam){
		logger.info("updategsnstatue>>>>>>>"+jsonParam.toString());
		return remoteService.updategsnstatue(jsonParam);
	}

	@Inner(value = false)
	@PostMapping("/callProcedure")
	public R callProcedure(@RequestBody JSONObject jsonParam) {
		logger.info("callProcedure>>>>>>>"+jsonParam.toJSONString());
		try{
			List returnList= remoteService.callProcedure(jsonParam);
			return R.ok(returnList);
		}catch (Exception e){
			return  R.failed(e.getMessage());
		}
	}

	@Inner(value = false)
	@PostMapping("/checkLogin")
	public ReturnEntity checkLogin(EmpEntity  empEntity){
		logger.info("checkLogin>>>>>>>"+empEntity);
		ReturnEntity entity = pdaService.checkLogin(empEntity);
//		if("OK".endsWith(msg)){
//			entity.setCode("OK");
//			entity.setMsg("OK");
//		}else{
//			entity.setCode("NG");
//			entity.setMsg(msg);
//		}
		return entity;
	}

	@Inner(value = false)
	@PostMapping("/loadFactory")
	public ReturnEntity loadFactory( ){
		logger.info("loadFactory>>>>>>>");
		List factoryList = pdaService.loadFactory();
		ReturnEntity entity = new ReturnEntity();
		if(null != factoryList && factoryList.size()>0){
			entity.setCode("OK");
			entity.setMsg("OK");
			entity.setData(factoryList);
		}else{
			entity.setCode("NG");
			entity.setMsg("Not Found Factory!");
		}
		return entity;
	}

	@Inner(value = false)
	@PostMapping("/loadMachine")
	public R loadMachine( MachinetypeEntity machinetypeEntity){
		logger.info("loadMachine>>>>>>>"+machinetypeEntity);
		List machineList  = pdaService.loadMachine(machinetypeEntity);
		return null;
	}


	@Inner(value = false)
	@PostMapping("/loadMachineType")
	public ReturnEntity loadMachineType() {
		List machineTypeLsit = pdaService.loadMachineType();
		ReturnEntity entity = new ReturnEntity();
		if (null == machineTypeLsit || machineTypeLsit.size() == 0) {
			entity.setCode("NG");
			entity.setMsg("NG:没有可用的机台类型!");

		}else{
			entity.setCode("OK");
			entity.setMsg("OK");
			entity.setData(machineTypeLsit);
		}
		return entity;
	}

	@Inner(value = false)
	@PostMapping("/loadMsl")
	public ReturnEntity loadMsl( MslEntity mslEntity){
		logger.info("loadMsl>>>>>>>"+mslEntity);
		ReturnEntity entity = new ReturnEntity();
		if(StringUtils.isEmpty(mslEntity.getStatus())){
			entity.setCode("NG");
			entity.setMsg("Status is null !");
			return entity;
		}
		List mslList  = pdaService.loadMsl(mslEntity);
		entity.setCode("OK");
		entity.setMsg("OK");

		if(null == mslList || mslList.size()==0){
			entity.setCode("NG");
			entity.setMsg("Not Found MSL!");
		}else{
			entity.setData(mslList);
		}
		return entity;
	}


	@Inner(value = false)
	@PostMapping("/checkMsl")
	public ReturnEntity checkMsl( MslEntity mslEntity){
		logger.info("checkMsl>>>>>>>"+mslEntity);
		ReturnEntity entity = new ReturnEntity();

		List mslList  = pdaService.checkMsl(mslEntity);
		entity.setCode("OK");
		entity.setMsg("OK");

		if(null == mslList || mslList.size()==0){
			entity.setCode("NG");
			entity.setMsg("Not Found MSL!");
		}else{
			entity.setData(mslList);
		}
		return entity;
	}


	@Inner(value = false)
	@PostMapping("/loadMsldetail")
	public ReturnEntity loadMsldetail( MslEntity mslEntity){
		logger.info("loadMsldetail>>>>>>>"+mslEntity);
		ReturnEntity entity = new ReturnEntity();

		List msldetailList  = pdaService.loadMsldetail(mslEntity);
		entity.setCode("OK");
		entity.setMsg("OK:料站表下载成功！");

		if(null == msldetailList || msldetailList.size()==0){
			entity.setCode("NG");
			entity.setMsg("NG:没有料站表数据!");
		}else{
			entity.setData(msldetailList);
		}
		return entity;
	}


	@Inner(value = false)
	@PostMapping("/loadPdline")
	public ReturnEntity loadPdline( PdlineEntity pdlineEntity){
		logger.info("loadPdline>>>>>>>"+pdlineEntity);
		ReturnEntity entity = new ReturnEntity();

		List pdlineList  = pdaService.loadPdline(pdlineEntity);
		entity.setCode("OK");
		entity.setMsg("OK");

		if(null == pdlineList || pdlineList.size()==0){
			entity.setCode("NG");
			entity.setMsg("Not Found Line!");
		}else{
			entity.setData(pdlineList);
		}
		return entity;
	}

	@Inner(value = false)
	@PostMapping("/checkFeeder")
	public ReturnEntity changeCheckFeeder( SmtEntity smtEntity){
		logger.info("changeCheckFeeder>>>>>>>"+smtEntity);
		return pdaService.changeCheckFeeder(smtEntity);
	}
	@Inner(value = false)
	@PostMapping("/changeCheckReel")
	public ReturnEntity changeCheckReel( SmtEntity smtEntity){
		logger.info("changeCheckReel>>>>>>>"+smtEntity);
		return pdaService.changeCheckReel(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/changeSmtLoad")
	public ReturnEntity changeSmtLoad( SmtEntity smtEntity){
		logger.info("changeSmtLoad>>>>>>>"+smtEntity);
		return pdaService.changeSmtLoad(smtEntity);
	}


	@Inner(value = false)
	@PostMapping("/loadSmtdetail")
	public ReturnEntity loadSmtdetail( MslEntity mslEntity){
		logger.info("loadSmtdetail>>>>>>>"+mslEntity);
		List detailList = pdaService.loadSmtdetail(mslEntity);
		ReturnEntity entity = new ReturnEntity();
		if(null !=detailList&& detailList.size()>0){
				entity.setCode("OK");
				entity.setMsg("下载上料信息成功");
			entity.setData(detailList);
		}else{
			entity.setCode("NG");
			entity.setMsg("NG:下载上料信息错误!");
		}
		return entity;
	}

	@Inner(value = false)
	@PostMapping("/checkReel")
	public ReturnEntity checkReel( SmtEntity smtEntity){
		logger.info("checkReel>>>>>>>"+smtEntity);
		return pdaService.checkReel(smtEntity);
	}
	@Inner(value = false)
	@PostMapping("/checkSmtReel")
	public ReturnEntity checkSmtReel( SmtEntity smtEntity){
		logger.info("checkSmtReel>>>>>>>"+smtEntity);
		return pdaService.checkSmtReel(smtEntity);
	}
	@Inner(value = false)
	@PostMapping("/checkStation")
	public ReturnEntity checkStation( SmtEntity smtEntity){
		return pdaService.checkStation(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/loadCheckFeeder")
	public ReturnEntity loadCheckFeeder( SmtEntity smtEntity){
		logger.info("loadCheckFeeder>>>>>>>"+smtEntity);
		return pdaService.loadCheckFeeder(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/loadCheckStation")
	public ReturnEntity loadCheckStation( SmtEntity smtEntity){
		logger.info("loadCheckStation>>>>>>>"+smtEntity);
		return pdaService.loadCheckStation(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/smtLoad")
	public ReturnEntity smtLoad( SmtEntity smtEntity){
		logger.info("smtLoad>>>>>>>"+smtEntity);
		return pdaService.smtLoad(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/smtClear")
	public ReturnEntity smtClear( SmtEntity smtEntity){
		logger.info("smtClear>>>>>>>"+smtEntity);
		return pdaService.smtClear(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/checkOldFeeder")
	public ReturnEntity checkOldFeeder( SmtEntity smtEntity){
		return pdaService.checkOldFeeder(smtEntity);
	}
	@Inner(value = false)
	@PostMapping("/checkNewFeeder")
	public ReturnEntity checkNewFeeder( SmtEntity smtEntity){
		return pdaService.checkNewFeeder(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/changeFeeder")
	public ReturnEntity changeFeeder( SmtEntity smtEntity){
		return pdaService.changeFeeder(smtEntity);
	}

	@Inner(value = false)
	@PostMapping("/loadTerminal")
	public ReturnEntity loadTerminal( TerminalEntity terminalEntity){
		return pdaService.loadTerminal(terminalEntity);
	}

	@Inner(value = false)
	@PostMapping("/downLoadtool")
	public ReturnEntity downLoadtool( TerminalEntity terminalEntity){
		return pdaService.downLoadtool(terminalEntity);
	}

	@Inner(value = false)
	@PostMapping("/loadTool")
	public ReturnEntity loadTool( ToolEntity toolEntity){
		return pdaService.loadTool(toolEntity);
	}

	@Inner(value = false)
	@PostMapping("/toolUnload")
	public ReturnEntity toolUnload( ToolEntity toolEntity){
		return pdaService.toolUnload(toolEntity);
	}

	@Inner(value = false)
	@PostMapping("/callHistogram")
	@ResponseBody
	public Map callHistogram( ReportDto reportDto){
		logger.info("callHistogram>>>>>>>"+reportDto.toString());
		return  reportSqlService.callHistogram(reportDto);
	}

	@Inner(value = false)
	@PostMapping("/callTabulation")
	public List callTabulation(ReportDto reportDto){
		logger.info("callTabulation>>>>>>>"+reportDto.toString());
		return  reportSqlService.callTabulation(reportDto);
	}


	@Inner(value = false)
	@PostMapping("/callSingleValue")
	public String callSingleValue(ReportDto reportDto){
		logger.info("callSingleValue>>>>>>>"+reportDto.toString());
		return  reportSqlService.callSingleValue(reportDto);
	}






}
