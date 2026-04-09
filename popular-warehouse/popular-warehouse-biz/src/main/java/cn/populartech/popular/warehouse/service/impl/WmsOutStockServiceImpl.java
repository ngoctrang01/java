package cn.populartech.popular.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsOutStockEntity;
import cn.populartech.popular.warehouse.mapper.WmsOutStockMapper;
import cn.populartech.popular.warehouse.service.WmsOutStockService;
import org.springframework.stereotype.Service;
/**
 * 成品出库表
 *
 * @author pig
 * @date 2023-10-09 17:14:44
 */
@Service
public class WmsOutStockServiceImpl extends ServiceImpl<WmsOutStockMapper, WmsOutStockEntity> implements WmsOutStockService {
}