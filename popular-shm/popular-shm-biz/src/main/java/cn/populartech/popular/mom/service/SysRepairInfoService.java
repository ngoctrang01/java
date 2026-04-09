package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.SysRepairInfoVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysRepairInfoEntity;
import org.springdoc.api.annotations.ParameterObject;

import java.util.List;
import java.util.Map;

public interface SysRepairInfoService extends IService<SysRepairInfoEntity> {

	R getSysRepairInfoPage(Page page, SysRepairInfoEntity sysRepairInfo);

	List<SysRepairInfoVo>  export(SysRepairInfoEntity sysRepairInfo);

}