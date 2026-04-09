package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.SysMacVo;

import cn.populartech.popular.mom.dto.SysMacInfoDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysMacInfoEntity;
import org.springframework.validation.BindingResult;

import java.util.List;

public interface SysMacInfoService extends IService<SysMacInfoEntity> {
	R importPart(List<SysMacVo> excelVOList, BindingResult bindingResult,int customerId);

	R getSysMacInfoPage(Page page, SysMacInfoDto sysMacInfo);

}