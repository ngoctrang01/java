package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysPartTemplateEntity;

import java.util.Map;

public interface SysPartTemplateService extends IService<SysPartTemplateEntity> {
	R saveInfo(SysPartTemplateEntity sysPartTemplate);

	R updateInfo(SysPartTemplateEntity sysPartTemplate);

	IPage<Map> getSysPartTemplatePage(Page page, SysPartTemplateEntity sysPartTemplate);
}