package cn.populartech.popular.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsPackageRecordEntity;
import cn.populartech.popular.warehouse.mapper.WmsPackageRecordMapper;
import cn.populartech.popular.warehouse.service.WmsPackageRecordService;
import org.springframework.stereotype.Service;
/**
 * 包装入库记录表
 *
 * @author pig
 * @date 2023-10-27 16:20:09
 */
@Service
public class WmsPackageRecordServiceImpl extends ServiceImpl<WmsPackageRecordMapper, WmsPackageRecordEntity> implements WmsPackageRecordService {
}