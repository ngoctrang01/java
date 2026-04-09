package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface SysBarcodeSqlService extends IService<SysBarcodeSqlEntity> {

	IPage getAllSysBarcodeSql(Page page, SysBarcodeSqlEntity entity);

	List<SysBarcodeSqlEntity> getListByType(SysBarcodeSqlEntity where);

}