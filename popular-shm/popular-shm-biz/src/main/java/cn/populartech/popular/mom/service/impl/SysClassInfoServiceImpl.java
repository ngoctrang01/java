package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysClassInfoEntity;
import cn.populartech.popular.mom.mapper.SysClassInfoMapper;
import cn.populartech.popular.mom.service.SysClassInfoService;
import org.springframework.stereotype.Service;
/**
 * 班别信息表
 *
 * @author popular
 * @date 2025-12-25 17:51:11
 */
@Service
public class SysClassInfoServiceImpl extends ServiceImpl<SysClassInfoMapper, SysClassInfoEntity> implements SysClassInfoService {
    @Override
    public void setDefaultClass(SysClassInfoEntity sysClassInfo) {
        long classId = sysClassInfo.getClassId();
        baseMapper.updateDefaultFlagByClassId(classId);
    }
}