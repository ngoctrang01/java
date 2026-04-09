package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysMacRuleEntity;
import cn.populartech.popular.mom.mapper.SysMacRuleMapper;
import cn.populartech.popular.mom.service.SysMacRuleService;
import org.springframework.stereotype.Service;
/**
 * mac导入规则
 *
 * @author popular
 * @date 2025-10-14 15:15:20
 */
@Service
public class SysMacRuleServiceImpl extends ServiceImpl<SysMacRuleMapper, SysMacRuleEntity> implements SysMacRuleService {
    @Override
    public R getSysMacRulePage(Page page, SysMacRuleEntity sysMacRule) {
        PopularUser user = SecurityUtils.getUser();
        sysMacRule.setTenantId(user.getTenantId());
        return R.ok(baseMapper.getSysMacRulePage(page,sysMacRule));
    }
}