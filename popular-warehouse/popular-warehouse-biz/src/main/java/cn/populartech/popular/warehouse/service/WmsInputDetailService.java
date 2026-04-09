package cn.populartech.popular.warehouse.service;


import cn.populartech.popular.warehouse.dto.WmsInputDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsInputDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;

public interface WmsInputDetailService extends IService<WmsInputDetail> {


	List<WmsInputDetailPageResp> getDetailByInputId(Long inputId);

	Integer getRemainder(Long inputId);
}