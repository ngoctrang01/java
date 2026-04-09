package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.StageProcessInfoEntity;
import cn.populartech.popular.mom.mapper.StageProcessInfoMapper;
import cn.populartech.popular.mom.service.StageProcessInfoService;
import org.springframework.stereotype.Service;
/**
 * 区段制程关联表
 *
 * @author popular
 * @date 2026-01-09 11:23:21
 */
@Service
public class StageProcessInfoServiceImpl extends ServiceImpl<StageProcessInfoMapper, StageProcessInfoEntity> implements StageProcessInfoService {
    @Override
    public IPage getStageProcessInfoPage(Page page, StageProcessInfoEntity stageProcessInfo) {
        PopularUser user = SecurityUtils.getUser();
        stageProcessInfo.setTenantId(user.getTenantId());
        return baseMapper.getStageProcessInfoPage(page, stageProcessInfo);
    }
}