package cn.populartech.popular.app.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.app.api.entity.AppArticleCollectEntity;
import cn.populartech.popular.app.mapper.AppArticleCollectMapper;
import cn.populartech.popular.app.service.AppArticleCollectService;
import cn.populartech.popular.common.security.util.SecurityUtils;
import org.springframework.stereotype.Service;

/**
 * 文章收藏表
 *
 * @author pig
 * @date 2023-06-16 14:33:41
 */
@Service
public class AppArticleCollectServiceImpl extends ServiceImpl<AppArticleCollectMapper, AppArticleCollectEntity>
        implements AppArticleCollectService {

    @Override
    public Boolean saveArticleCollect(AppArticleCollectEntity appArticleCollect) {
        Long id = SecurityUtils.getUser().getId();
        appArticleCollect.setUserId(id);

        if (baseMapper.exists(Wrappers.<AppArticleCollectEntity>lambdaQuery()
                .eq(AppArticleCollectEntity::getUserId, id)
                .eq(AppArticleCollectEntity::getArticleId, appArticleCollect.getArticleId()))) {
            return Boolean.FALSE;
        }

        return this.save(appArticleCollect);

    }

}
