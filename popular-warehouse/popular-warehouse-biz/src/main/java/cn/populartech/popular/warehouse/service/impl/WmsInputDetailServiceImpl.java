package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.warehouse.dto.WmsInputDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsInputDetail;
import cn.populartech.popular.warehouse.mapper.WmsInputDetailMapper;
import cn.populartech.popular.warehouse.service.WmsInputDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WmsInputDetailServiceImpl extends ServiceImpl<WmsInputDetailMapper, WmsInputDetail> implements WmsInputDetailService {

	@Override
	public List<WmsInputDetailPageResp> getDetailByInputId(Long inputId) {
		 return baseMapper.getDetailByInputId(inputId);
	}

	@Override
	public Integer getRemainder(Long inputId) {
		return baseMapper.getRemainder(inputId);
	}
}
