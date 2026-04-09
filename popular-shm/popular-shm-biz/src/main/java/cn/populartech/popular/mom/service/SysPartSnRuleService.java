package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysPartSnRuleEntity;

import java.util.Map;

public interface SysPartSnRuleService extends IService<SysPartSnRuleEntity> {
	IPage<Map>  getSysPartSnRulePage(Page page, SysPartSnRuleEntity sysPartSnRule);
}