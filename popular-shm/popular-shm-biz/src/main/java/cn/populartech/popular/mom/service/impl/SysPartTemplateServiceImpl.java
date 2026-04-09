package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysPartTemplateEntity;
import cn.populartech.popular.mom.mapper.SysPartTemplateMapper;
import cn.populartech.popular.mom.service.SysPartTemplateService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-13 16:39:42
 */
@Service
public class SysPartTemplateServiceImpl extends ServiceImpl<SysPartTemplateMapper, SysPartTemplateEntity> implements SysPartTemplateService {
	@Override
	public R saveInfo(SysPartTemplateEntity sysPartTemplate) {
		PopularUser user = SecurityUtils.getUser();
		sysPartTemplate.setTenantId(user.getTenantId().intValue());
		sysPartTemplate.setCreateBy(user.getId().intValue());
		sysPartTemplate.setCreateTime(LocalDateTime.now());
		sysPartTemplate.setDeptId(user.getDeptId());
		save(sysPartTemplate);
		return R.ok();
	}

	@Override
	public R updateInfo(SysPartTemplateEntity sysPartTemplate) {
		PopularUser user = SecurityUtils.getUser();
		sysPartTemplate.setUpdateUserid(user.getId().intValue());
		sysPartTemplate.setUpdateTime(LocalDateTime.now());
		updateById(sysPartTemplate);
		return  R.ok();
	}

	@Override
	public IPage<Map> getSysPartTemplatePage(Page page, SysPartTemplateEntity sysPartTemplate) {
		PopularUser user = SecurityUtils.getUser();
		sysPartTemplate.setTenantId(user.getTenantId().intValue());
		return baseMapper.getSysPartTemplatePage(page,sysPartTemplate);
	}
}