package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.PartterminalImageDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysPartterminalImageEntity;
import cn.populartech.popular.mom.mapper.SysPartterminalImageMapper;
import cn.populartech.popular.mom.service.SysPartterminalImageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-13 16:44:11
 */
@Service
public class SysPartterminalImageServiceImpl extends ServiceImpl<SysPartterminalImageMapper, SysPartterminalImageEntity> implements SysPartterminalImageService {
	@Override
	public R saveInfo(PartterminalImageDto sysPartterminalImage) {
		PopularUser user = SecurityUtils.getUser();
		List<Integer> imageIds = sysPartterminalImage.getImageIds();
		if(null == imageIds || imageIds.size()<=0){
			return  R.failed("请选择图片");

		}
		for(int i = 0 ;i<=imageIds.size()-1;i++){
			SysPartterminalImageEntity imageEntity = new SysPartterminalImageEntity();
			imageEntity.setTemterminId(sysPartterminalImage.getTemterminId());
			imageEntity.setFileId(sysPartterminalImage.getFileId());
			imageEntity.setImageId(imageIds.get(i));
			imageEntity.setTenantId(user.getTenantId().intValue());
			imageEntity.setDeptId(user.getDeptId());
			baseMapper.insert(imageEntity);
		}
		return R.ok();
	}

	@Override
	public IPage<Map> getSysPartterminalImagePage(Page page, SysPartterminalImageEntity sysPartterminalImage) {
		PopularUser user = SecurityUtils.getUser();
		sysPartterminalImage.setTenantId(user.getTenantId().intValue());

		return baseMapper.getSysPartterminalImagePage(page,sysPartterminalImage);
	}
}