package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysSopFileEntity;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface SysSopFileService extends IService<SysSopFileEntity> {
	R uploadFile(MultipartFile file,SysSopFileEntity sysSopFile);

	IPage<Map> getSysSopFilePage(Page page, @ParameterObject SysSopFileEntity sysSopFile);
}