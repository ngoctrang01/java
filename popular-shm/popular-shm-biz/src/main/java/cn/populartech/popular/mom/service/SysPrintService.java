package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import cn.populartech.popular.mom.entity.SysPrintEntity;
import cn.populartech.popular.mom.entity.SysRuleGroupParam;
import cn.populartech.popular.mom.entity.SysRuleParam;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface SysPrintService extends IService<SysPrintEntity> {

	IPage getSysPrintPage(Page page, SysPrintEntity entity);

	List<Map> doSql(String sql);

	public String createSequence(List<SysRuleParam> ruleParamList, List<SysRuleGroupParam> ruleList) throws Exception;
}