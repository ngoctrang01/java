package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.MachineInfoEntity;
import org.springdoc.api.annotations.ParameterObject;

public interface MachineInfoService extends IService<MachineInfoEntity> {
        IPage getMachineInfoPage(Page page,  MachineInfoEntity machineInfo);
}