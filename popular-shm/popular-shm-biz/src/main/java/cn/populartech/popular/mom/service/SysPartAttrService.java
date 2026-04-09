package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysPartAttrEntity;

import java.util.List;
import java.util.Map;

public interface SysPartAttrService extends IService<SysPartAttrEntity> {
	  void  deletePartAttrByPartId(long partId);

	  List<Map> getPartAttrByPartId(long partId);


}