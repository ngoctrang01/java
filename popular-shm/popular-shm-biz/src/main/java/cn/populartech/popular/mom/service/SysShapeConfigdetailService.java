package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysShapeConfigdetailEntity;

import java.util.List;
import java.util.Map;

public interface SysShapeConfigdetailService extends IService<SysShapeConfigdetailEntity> {

    void removeDetailByConfigId(Long[] ids);

    List<Map> getShapedetailByConfigId(SysShapeConfigdetailEntity sysShapeConfigdetail);

}