package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.SysMacInfoDto;
import cn.populartech.popular.mom.entity.SysMacRuleEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface SysMacRuleMapper extends PopularBaseMapper<SysMacRuleEntity> {

    IPage<Map>  getSysMacRulePage(Page page, @Param("bean") SysMacRuleEntity sysMacInfo);

}