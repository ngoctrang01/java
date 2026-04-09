package cn.populartech.popular.mom.api.feign;




import cn.hutool.json.JSONObject;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.constant.ServiceNameConstants;
import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;
import cn.populartech.popular.mom.remoteEntity.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@FeignClient(contextId = "remoteService", value = ServiceNameConstants.MOM_BIZ)
public interface RemoteService {

	@PostMapping("/momRemote/checkStaff")
	public R checkStaff(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/sjGo")
	public R sjGo(@RequestBody JSONObject jsonParam);


	@PostMapping("/momRemote/sjnoGo")
	public R sjnoGo(@RequestBody JSONObject jsonParam);


	@PostMapping("/momRemote/callProcedure")
	public R callProcedure(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/checkLogin")
	public ReturnEntity checkLogin( EmpEntity empEntity);

	@PostMapping("/momRemote/loadFactory")
	public ReturnEntity loadFactory( );

	@PostMapping("/momRemote/loadMachine")
	public ReturnEntity loadMachine( MachinetypeEntity machinetypeEntity);


	@PostMapping("/momRemote/loadMachineType")
	public ReturnEntity loadMachineType( );

	@PostMapping("/momRemote/loadMsl")
	public ReturnEntity loadMsl( MslEntity mslEntity);


	@PostMapping("/momRemote/checkMsl")
	public ReturnEntity checkMsl( MslEntity mslEntity);

	@PostMapping("/momRemote/querygsndefect")
	public R querygsndefect(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/updategsnkeyparts")
	public R updategsnkeyparts(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/updategsndefect")
	public R updategsndefect(@RequestBody JSONObject jsonParam);


	@PostMapping("/momRemote/updategsnstatue")
	public R updategsnstatue(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/loadMsldetail")
	public ReturnEntity loadMsldetail( MslEntity mslEntity);

	@PostMapping("/momRemote/loadPdline")
	public ReturnEntity loadPdline( PdlineEntity pdlineEntity);

	@PostMapping("/momRemote/changeCheckFeeder")
	public ReturnEntity changeCheckFeeder( SmtEntity smtEntity);

	@PostMapping("/momRemote/changeCheckReel")
	public ReturnEntity changeCheckReel( SmtEntity smtEntity);

	@PostMapping("/momRemote/changeSmtLoad")
	public ReturnEntity changeSmtLoad( SmtEntity smtEntity);


	@PostMapping("/momRemote/loloadSmtdetailadSmtdetail")
	public ReturnEntity loadSmtdetail( MslEntity mslEntity);

	@PostMapping("/momRemote/checkReel")
	public ReturnEntity checkReel( SmtEntity smtEntity);

	@PostMapping("/momRemote/checkSmtReel")
	public ReturnEntity checkSmtReel( SmtEntity smtEntity);

	@PostMapping("/momRemote/checkStation")
	public ReturnEntity checkStation( SmtEntity smtEntity);

	@PostMapping("/momRemote/smtClear")
	public ReturnEntity smtClear( SmtEntity smtEntity);

	@PostMapping("/momRemote/loadCheckFeeder")
	public ReturnEntity loadCheckFeeder( SmtEntity smtEntity);

	@PostMapping("/momRemote/loadCheckStation")
	public ReturnEntity loadCheckStation( SmtEntity smtEntity);

	@PostMapping("/momRemote/smtLoad")
	public ReturnEntity smtLoad( SmtEntity smtEntity);

	@PostMapping("/momRemote/checkOldFeeder")
	public ReturnEntity checkOldFeeder( SmtEntity smtEntity);

	@PostMapping("/momRemote/checkNewFeeder")
	public ReturnEntity checkNewFeeder( SmtEntity smtEntity);

	@PostMapping("/momRemote/changeFeeder")
	public ReturnEntity changeFeeder( SmtEntity smtEntity);

	@PostMapping("/momRemote/loadTerminal")
	public ReturnEntity loadTerminal( TerminalEntity terminalEntity);

	@PostMapping("/momRemote/downLoadtool")
	public ReturnEntity downLoadtool( TerminalEntity terminalEntity);

	@PostMapping("/momRemote/loadTool")
	public ReturnEntity loadTool( ToolEntity toolEntity);

	@PostMapping("/momRemote/toolUnload")
	public ReturnEntity toolUnload( ToolEntity toolEntity);

	@PostMapping("/momRemote/callHistogram")
	public Map callHistogram(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/callTabulation")
	public List callTabulation(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/getWoInfoBySerialNumber")
	public R getWoInfoBySerialNumber(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/checkRoute")
	public R checkRoute(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/getBomBySn")
	public R getBomBySn(@RequestBody JSONObject jsonParam);

	@PostMapping("/momRemote/submitKeyparts")
	public R submitKeyparts(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/produceManage/getProcessList")
	public R getProcessList();

	@PostMapping("/app/produceManage/getMaterialByCode")
	public R getMaterialByCode(@RequestBody JSONObject jsonParam);


	@PutMapping("/orderBaseDetail")
	public R updateOrderBaseDetailById(@RequestBody OrderBaseDetailEntity orderBaseDetailm);
}
