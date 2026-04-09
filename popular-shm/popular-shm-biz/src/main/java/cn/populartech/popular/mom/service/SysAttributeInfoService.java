package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.dto.AttrBena;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysAttributeInfoEntity;
import org.springdoc.api.annotations.ParameterObject;

import java.util.List;
import java.util.Map;

public interface SysAttributeInfoService extends IService<SysAttributeInfoEntity> {
	IPage<Map> getSysAttributeInfoPage(Page page, SysAttributeInfoEntity sysAttributeInfo);

	List<Map> getAttributeList(AttrBena attrBena);

}