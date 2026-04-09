package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysPartTemplateEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface SysPartTemplateMapper extends PopularBaseMapper<SysPartTemplateEntity> {
	IPage<Map> getSysPartTemplatePage(Page page, @Param("sysPartTemplate")SysPartTemplateEntity sysPartTemplate);
}