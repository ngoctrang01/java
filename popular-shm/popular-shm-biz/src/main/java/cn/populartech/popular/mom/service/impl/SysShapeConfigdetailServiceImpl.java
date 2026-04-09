package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysShapeConfigdetailEntity;
import cn.populartech.popular.mom.mapper.SysShapeConfigdetailMapper;
import cn.populartech.popular.mom.service.SysShapeConfigdetailService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 工艺设置详情表
 *
 * @author popular
 * @date 2025-12-16 10:36:53
 */
@Service
public class SysShapeConfigdetailServiceImpl extends ServiceImpl<SysShapeConfigdetailMapper, SysShapeConfigdetailEntity> implements SysShapeConfigdetailService {
    @Override
    public void removeDetailByConfigId(Long[] ids) {
        baseMapper.removeDetailByConfigId(ids);
    }

    @Override
    public List<Map> getShapedetailByConfigId(SysShapeConfigdetailEntity sysShapeConfigdetail) {
        return  baseMapper.getShapedetailByConfigId(sysShapeConfigdetail);
    }
}