package cn.populartech.popular.mom.beanmapper;

import cn.populartech.popular.mom.dto.SysPartIqcTesttypePageResp;
import cn.populartech.popular.mom.dto.SysPartIqcVendorRulePageResp;
import cn.populartech.popular.mom.entity.SysPartIqcTesttypeEntity;
import cn.populartech.popular.mom.entity.SysPartIqcVendorRuleEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/26 5:09 PM
 * @Modified By
 */
@Mapper
public interface SysPartIqcTesttypeBeanMapper {
	SysPartIqcTesttypeBeanMapper INSTANCE =  Mappers.getMapper(SysPartIqcTesttypeBeanMapper.class);

	SysPartIqcTesttypePageResp toResp(SysPartIqcTesttypeEntity entity);
	List<SysPartIqcTesttypePageResp> toPageRespList(List<SysPartIqcTesttypeEntity> list);
	Page<SysPartIqcTesttypePageResp> toPage(Page<SysPartIqcTesttypeEntity> page);

}
