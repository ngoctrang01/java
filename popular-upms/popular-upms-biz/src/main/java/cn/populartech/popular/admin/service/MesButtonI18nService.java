package cn.populartech.popular.admin.service;

import cn.populartech.popular.admin.api.entity.MesButtonI18nEntity;
import cn.populartech.popular.admin.api.entity.SysAreaEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;


public interface MesButtonI18nService extends IService<MesButtonI18nEntity> {
    Map listMap(String platform);
}