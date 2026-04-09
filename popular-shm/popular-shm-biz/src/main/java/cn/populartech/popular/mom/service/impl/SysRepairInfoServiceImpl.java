package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.SysRepairInfoVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysRepairInfoEntity;
import cn.populartech.popular.mom.mapper.SysRepairInfoMapper;
import cn.populartech.popular.mom.service.SysRepairInfoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 维修记录
 *
 * @author popular
 * @date 2025-09-03 16:39:52
 */
@Service
public class SysRepairInfoServiceImpl extends ServiceImpl<SysRepairInfoMapper, SysRepairInfoEntity> implements SysRepairInfoService {
	@Override
	public R getSysRepairInfoPage(Page page, SysRepairInfoEntity sysRepairInfo) {
		return R.ok(baseMapper.getSysRepairInfoPage(page,sysRepairInfo));
	}

	@Override
	public List<SysRepairInfoVo> export(SysRepairInfoEntity sysRepairInfo) {
		return baseMapper.export(sysRepairInfo);
	}
}