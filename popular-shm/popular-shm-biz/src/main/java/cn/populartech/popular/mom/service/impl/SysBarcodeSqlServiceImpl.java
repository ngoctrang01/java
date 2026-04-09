package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import cn.populartech.popular.mom.mapper.SysBarcodeSqlMapper;
import cn.populartech.popular.mom.service.SysBarcodeSqlService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 条码数据源
 *
 * @author pig
 * @date 2024-02-23 10:17:07
 */
@Service
public class SysBarcodeSqlServiceImpl extends ServiceImpl<SysBarcodeSqlMapper, SysBarcodeSqlEntity> implements SysBarcodeSqlService {
	@Override
	public IPage getAllSysBarcodeSql(Page page, SysBarcodeSqlEntity entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		IPage<Map> ipage = baseMapper.getSysBarcodeSql(page,paramMap);
		return ipage;
	}

	@Override
	public List<SysBarcodeSqlEntity> getListByType(SysBarcodeSqlEntity where) {
		QueryWrapper<SysBarcodeSqlEntity> queryWrapper = Wrappers.query(where);
		return baseMapper.selectList(queryWrapper);
	}
}