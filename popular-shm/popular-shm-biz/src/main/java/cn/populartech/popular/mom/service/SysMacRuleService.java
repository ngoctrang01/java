package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.SysMacInfoDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysMacRuleEntity;

public interface SysMacRuleService extends IService<SysMacRuleEntity> {

    R getSysMacRulePage(Page page, SysMacRuleEntity sysMacRule);

}