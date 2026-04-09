package cn.populartech.popular.warehouse.service;


import cn.populartech.popular.warehouse.dto.WmsOutDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsOutDetail;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface WmsOutDetailService extends IService<WmsOutDetail> {


    List<WmsOutDetailPageResp> getDetailByInputId(Long outId);
}