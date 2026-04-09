package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.PartterminalImageDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysPartterminalImageEntity;
import org.springdoc.api.annotations.ParameterObject;

import java.util.Map;

public interface SysPartterminalImageService extends IService<SysPartterminalImageEntity> {
	R saveInfo(PartterminalImageDto sysPartterminalImage);

	IPage<Map> getSysPartterminalImagePage(Page page, SysPartterminalImageEntity sysPartterminalImage);
}