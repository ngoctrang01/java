package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ModelInfoEntity;
import cn.populartech.popular.mom.mapper.ModelInfoMapper;
import cn.populartech.popular.mom.service.ModelInfoService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.stereotype.Service;
/**
 * 模具信息表
 *
 * @author popular
 * @date 2025-12-18 15:33:54
 */
@Service
public class ModelInfoServiceImpl extends ServiceImpl<ModelInfoMapper, ModelInfoEntity> implements ModelInfoService {

    @Override
    public IPage getModelInfoPage(Page page, ModelInfoEntity modelInfo) {
        PopularUser user = SecurityUtils.getUser();
        modelInfo.setTenantId(user.getTenantId());
        return baseMapper.getModelInfoPage(page,modelInfo);
    }
}