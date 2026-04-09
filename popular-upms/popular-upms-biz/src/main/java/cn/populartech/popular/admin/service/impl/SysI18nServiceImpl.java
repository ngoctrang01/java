/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */
package cn.populartech.popular.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.admin.api.entity.SysI18nEntity;
import cn.populartech.popular.admin.mapper.SysI18nMapper;
import cn.populartech.popular.admin.service.SysI18nService;
import cn.populartech.popular.common.core.constant.CacheConstants;
import cn.populartech.popular.common.core.util.R;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 系统表-国际化
 *
 * @author PIG
 * @date 2023-02-14 09:07:01
 */
@Service
public class SysI18nServiceImpl extends ServiceImpl<SysI18nMapper, SysI18nEntity> implements SysI18nService {

	/**
	 * 生成前段需要的i18n 格式内容
	 * @return
	 */
	@Override
	@Cacheable(value = CacheConstants.I18N_DETAILS)
	public Map listMap() {
		List<SysI18nEntity> sysI18nEntities = baseMapper.selectList(null);
		HashMap<String, List<Map<String, String>>> stringListHashMap = new HashMap<>();
		List<Map<String, String>> zhCh = new ArrayList<>();
		List<Map<String, String>> en = new ArrayList<>();
		List<Map<String, String>> vn = new ArrayList<>();
		List<Map<String, String>> zhHant = new ArrayList<>();
		sysI18nEntities.forEach(item -> {
			HashMap<String, String> zhChMap = new HashMap<>();
			HashMap<String, String> enMap = new HashMap<>();
			HashMap<String, String> vnMap = new HashMap<>();
			HashMap<String, String> zhHandMap = new HashMap<>();
			zhChMap.put(item.getName(), item.getZhCn());
			enMap.put(item.getName(), item.getEn());
			vnMap.put(item.getName(), item.getVi());
			zhHandMap.put(item.getName(), item.getZhHant());
			zhCh.add(zhChMap);
			en.add(enMap);
			vn.add(vnMap);
			zhHant.add(zhHandMap);
		});
		stringListHashMap.put("zh-cn", zhCh);
		stringListHashMap.put("en", en);
		stringListHashMap.put("vi", vn);
		stringListHashMap.put("zh-Hant", zhHant);
		return stringListHashMap;
	}

	/**
	 * 同步数据
	 * @return
	 */
	@Override
	@CacheEvict(value = CacheConstants.I18N_DETAILS, allEntries = true)
	public R syncI18nCache() {
		return R.ok();
	}

}
