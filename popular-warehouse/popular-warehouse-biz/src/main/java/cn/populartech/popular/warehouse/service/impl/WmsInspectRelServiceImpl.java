package cn.populartech.popular.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsInspectRelEntity;
import cn.populartech.popular.warehouse.mapper.WmsInspectRelMapper;
import cn.populartech.popular.warehouse.service.WmsInspectRelService;
import org.springframework.stereotype.Service;
/**
 * 校验关联表
 *
 * @author pig
 * @date 2023-10-17 22:56:34
 */
@Service
public class WmsInspectRelServiceImpl extends ServiceImpl<WmsInspectRelMapper, WmsInspectRelEntity> implements WmsInspectRelService {
}