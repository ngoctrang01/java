package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.remoteEntity.*;

import java.util.List;
import java.util.Map;

public interface PdaService {

	ReturnEntity checkLogin(EmpEntity empEntity);

	List loadFactory ();

	List  loadMachine(MachinetypeEntity machinetypeEntity);

	List loadMachineType();

	List loadMsl(MslEntity mslEntity);

	List checkMsl(MslEntity mslEntity);

	List  loadMsldetail (MslEntity mslEntity);

	List loadPdline( PdlineEntity pdlineEntity);

	ReturnEntity  changeCheckFeeder(SmtEntity smtEntity);

	ReturnEntity  changeCheckReel(SmtEntity smtEntity);

	ReturnEntity  changeSmtLoad(SmtEntity smtEntity);

	List  loadSmtdetail (MslEntity mslEntity);

	ReturnEntity checkReel(SmtEntity smtEntity);

	ReturnEntity checkSmtReel(SmtEntity smtEntity);

	ReturnEntity checkStation(SmtEntity smtEntity);

	ReturnEntity checkOldFeeder(SmtEntity smtEntity);

	ReturnEntity checkNewFeeder(SmtEntity smtEntity);

	ReturnEntity changeFeeder(SmtEntity smtEntity);

	ReturnEntity loadTerminal(TerminalEntity terminalEntity);

	ReturnEntity downLoadtool(TerminalEntity terminalEntity);

	ReturnEntity loadTool(ToolEntity toolEntity);

	ReturnEntity toolUnload(ToolEntity toolEntity);

	ReturnEntity loadCheckFeeder(SmtEntity smtEntity);

	ReturnEntity loadCheckStation(SmtEntity smtEntity);

	ReturnEntity smtLoad(SmtEntity smtEntity);

	ReturnEntity  smtClear(SmtEntity smtEntity);

}
