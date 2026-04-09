package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysClassInfoEntity;

public interface SysClassInfoService extends IService<SysClassInfoEntity> {

    void setDefaultClass(SysClassInfoEntity sysClassInfo);

}