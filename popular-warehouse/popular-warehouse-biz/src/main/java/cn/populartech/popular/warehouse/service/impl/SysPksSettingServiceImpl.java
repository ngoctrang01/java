package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.SysPksSettingEntity;
import cn.populartech.popular.warehouse.mapper.SysPksSettingMapper;
import cn.populartech.popular.warehouse.service.SysPksSettingService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 包装设定
 *
 * @author popular
 * @date 2024-10-22 14:52:54
 */
@Service
public class SysPksSettingServiceImpl extends ServiceImpl<SysPksSettingMapper, SysPksSettingEntity> implements SysPksSettingService {
	@Override
	public R getSysPksSettingPage(Page page, SysPksSettingEntity sysPksSetting) {
		Map paramMap = new HashMap<>();
		PopularUser user = SecurityUtils.getUser();
		if(null != user ){
			paramMap.put("tenantId",user.getTenantId().intValue());
		}
		paramMap.put("pdlineId",sysPksSetting.getPdlineId());
		paramMap.put("terminalId",sysPksSetting.getTerminalId());

		return R.ok(baseMapper.getSysPksSettingPage(page,paramMap));
	}
}