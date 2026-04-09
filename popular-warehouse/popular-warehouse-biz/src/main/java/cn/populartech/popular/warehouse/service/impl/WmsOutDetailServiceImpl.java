package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.warehouse.dto.WmsOutDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsOutDetail;
import cn.populartech.popular.warehouse.mapper.WmsOutDetailMapper;
import cn.populartech.popular.warehouse.service.WmsOutDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class WmsOutDetailServiceImpl extends ServiceImpl<WmsOutDetailMapper, WmsOutDetail> implements WmsOutDetailService {


	@Override
	public List<WmsOutDetailPageResp> getDetailByInputId(Long outId) {
	    return baseMapper.getDetailByInputId(outId);
	}
}