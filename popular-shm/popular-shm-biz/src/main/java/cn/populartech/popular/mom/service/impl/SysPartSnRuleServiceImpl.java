package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysPartSnRuleEntity;
import cn.populartech.popular.mom.mapper.SysPartSnRuleMapper;
import cn.populartech.popular.mom.service.SysPartSnRuleService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 条码特征码规则配置
 *
 * @author popular
 * @date 2025-06-14 16:34:58
 */
@Service
public class SysPartSnRuleServiceImpl extends ServiceImpl<SysPartSnRuleMapper, SysPartSnRuleEntity> implements SysPartSnRuleService {
	@Override
	public IPage<Map> getSysPartSnRulePage(Page page, SysPartSnRuleEntity sysPartSnRule) {
		PopularUser user = SecurityUtils.getUser();
		sysPartSnRule.setTenantId(user.getTenantId().intValue());
		return baseMapper.getSysPartSnRulePage(page,sysPartSnRule);
	}
}