package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.warehouse.entity.WmsStock;
import cn.populartech.popular.warehouse.entity.WmsStockLog;
import cn.populartech.popular.warehouse.mapper.ShmStockLogMapper;
import cn.populartech.popular.warehouse.mapper.ShmStockMapper;
import cn.populartech.popular.warehouse.service.ShmStockLogService;
import cn.populartech.popular.warehouse.service.ShmStockService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 库存记录表
 *
 * @author pig
 * @date 2023-10-05 17:24:53
 */
@Service
public class ShmStockLogServiceImpl extends ServiceImpl<ShmStockLogMapper, WmsStockLog> implements ShmStockLogService {


}