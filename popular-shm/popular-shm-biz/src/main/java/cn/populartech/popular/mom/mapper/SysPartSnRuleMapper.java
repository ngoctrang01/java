package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysPartSnRuleEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface SysPartSnRuleMapper extends PopularBaseMapper<SysPartSnRuleEntity> {
	IPage<Map> getSysPartSnRulePage(Page page, @Param("sysPartSnRuleEntity")SysPartSnRuleEntity sysPartSnRuleEntity);
}