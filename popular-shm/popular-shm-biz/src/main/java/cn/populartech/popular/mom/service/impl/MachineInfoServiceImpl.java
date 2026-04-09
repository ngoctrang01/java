package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.MachineInfoEntity;
import cn.populartech.popular.mom.mapper.MachineInfoMapper;
import cn.populartech.popular.mom.service.MachineInfoService;
import org.springframework.stereotype.Service;
/**
 * 机台信息记录表
 *
 * @author popular
 * @date 2025-12-18 15:20:15
 */
@Service
public class MachineInfoServiceImpl extends ServiceImpl<MachineInfoMapper, MachineInfoEntity> implements MachineInfoService {
    @Override
    public IPage getMachineInfoPage(Page page, MachineInfoEntity machineInfo) {
        PopularUser user = SecurityUtils.getUser();
        machineInfo.setTenantId(user.getTenantId());
        return baseMapper.getMachineInfoPage(page,machineInfo);
    }
}