package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysParttemplateTerminalEntity;
import cn.populartech.popular.mom.mapper.SysParttemplateTerminalMapper;
import cn.populartech.popular.mom.service.SysParttemplateTerminalService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-13 16:43:10
 */
@Service
public class SysParttemplateTerminalServiceImpl extends ServiceImpl<SysParttemplateTerminalMapper, SysParttemplateTerminalEntity> implements SysParttemplateTerminalService {
	@Override
	public IPage<Map> getSysParttemplateTerminalPage(Page page, SysParttemplateTerminalEntity sysParttemplateTerminal) {
		return baseMapper.getSysParttemplateTerminalPage(page,sysParttemplateTerminal);
	}

	@Override
	public R saveInfo(SysParttemplateTerminalEntity sysParttemplateTerminal) {
		PopularUser user = SecurityUtils.getUser();
		sysParttemplateTerminal.setTenantId(user.getTenantId().intValue());
		sysParttemplateTerminal.setDeptId(user.getDeptId());
		baseMapper.insert(sysParttemplateTerminal);
		return R.ok();
	}
}