package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.AttrBena;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysAttributeInfoEntity;
import cn.populartech.popular.mom.mapper.SysAttributeInfoMapper;
import cn.populartech.popular.mom.service.SysAttributeInfoService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 属性维护
 *
 * @author popular
 * @date 2025-05-26 10:28:16
 */
@Service
public class SysAttributeInfoServiceImpl extends ServiceImpl<SysAttributeInfoMapper, SysAttributeInfoEntity> implements SysAttributeInfoService {
	@Override
	public IPage<Map> getSysAttributeInfoPage(Page page, SysAttributeInfoEntity sysAttributeInfo) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap();
		paramMap.put("attributeCode",sysAttributeInfo.getAttributeCode());
		paramMap.put("attributeName",sysAttributeInfo.getAttributeName());
		paramMap.put("attributeType",sysAttributeInfo.getAttributeType());
		paramMap.put("tenantId",user.getTenantId());
		return baseMapper.getSysAttributeInfoPage(page,paramMap);
	}

	@Override
	public List<Map> getAttributeList(AttrBena attrBena) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("typeCode",attrBena.getTypeCode());
		paramMap.put("attributeName",attrBena.getAttributeName());
		return baseMapper.getAttributeList(paramMap);
	}
}