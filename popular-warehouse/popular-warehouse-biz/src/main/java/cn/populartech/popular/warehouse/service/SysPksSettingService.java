package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.common.core.util.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.SysPksSettingEntity;
import org.springdoc.api.annotations.ParameterObject;

public interface SysPksSettingService extends IService<SysPksSettingEntity> {
		R getSysPksSettingPage(Page page,  SysPksSettingEntity sysPksSetting);
		}