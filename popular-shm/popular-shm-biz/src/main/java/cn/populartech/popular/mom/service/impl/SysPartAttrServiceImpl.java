package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysPartAttrEntity;
import cn.populartech.popular.mom.mapper.SysPartAttrMapper;
import cn.populartech.popular.mom.service.SysPartAttrService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 料号属性表
 *
 * @author popular
 * @date 2025-05-26 14:59:45
 */
@Service
public class SysPartAttrServiceImpl extends ServiceImpl<SysPartAttrMapper, SysPartAttrEntity> implements SysPartAttrService {

	@Override
	public void deletePartAttrByPartId(long partId) {
       baseMapper.deletePartAttrByPartId(partId);
	}

	@Override
	public List<Map> getPartAttrByPartId(long partId) {
		return baseMapper.getPartAttrByPartId(partId);
	}
}