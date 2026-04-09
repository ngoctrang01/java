package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysParttemplateTerminalEntity;

import java.util.Map;

public interface SysParttemplateTerminalService extends IService<SysParttemplateTerminalEntity> {
	IPage<Map> getSysParttemplateTerminalPage(Page page, SysParttemplateTerminalEntity sysParttemplateTerminal);

	R saveInfo(SysParttemplateTerminalEntity sysParttemplateTerminal);

}