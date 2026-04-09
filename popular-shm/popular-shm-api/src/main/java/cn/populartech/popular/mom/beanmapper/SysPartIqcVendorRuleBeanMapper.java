package cn.populartech.popular.mom.beanmapper;

import cn.populartech.popular.mom.dto.SysPartIqcVendorRulePageResp;
import cn.populartech.popular.mom.entity.SysPartIqcVendorRuleEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/24 5:20 PM
 * @Modified By
 */
@Mapper
public interface SysPartIqcVendorRuleBeanMapper {
	SysPartIqcVendorRuleBeanMapper mapper = Mappers.getMapper(SysPartIqcVendorRuleBeanMapper.class);

	SysPartIqcVendorRulePageResp toResp(SysPartIqcVendorRuleEntity entity);
	List<SysPartIqcVendorRulePageResp> toPageRespList(List<SysPartIqcVendorRuleEntity> entity);
	Page<SysPartIqcVendorRulePageResp> toPage(Page<SysPartIqcVendorRuleEntity> entityPage);
}
