package cn.populartech.popular.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.admin.api.entity.SysI18nEntity;
import cn.populartech.popular.common.core.util.R;

import java.util.Map;

public interface SysI18nService extends IService<SysI18nEntity> {

	Map listMap();

	/**
	 * 同步数据
	 * @return R
	 */
	R syncI18nCache();

}
