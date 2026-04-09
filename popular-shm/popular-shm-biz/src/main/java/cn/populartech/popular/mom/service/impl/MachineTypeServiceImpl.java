package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.MachineTypeEntity;
import cn.populartech.popular.mom.mapper.MachineTypeMapper;
import cn.populartech.popular.mom.service.MachineTypeService;
import org.springframework.stereotype.Service;
/**
 * 机台类型表
 *
 * @author popular
 * @date 2025-12-18 14:30:23
 */
@Service
public class MachineTypeServiceImpl extends ServiceImpl<MachineTypeMapper, MachineTypeEntity> implements MachineTypeService {
}