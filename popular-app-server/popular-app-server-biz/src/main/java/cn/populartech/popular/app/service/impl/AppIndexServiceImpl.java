package cn.populartech.popular.app.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import cn.populartech.popular.app.api.entity.AppArticleEntity;
import cn.populartech.popular.app.api.entity.AppPageEntity;
import cn.populartech.popular.app.api.entity.AppTabbarEntity;
import cn.populartech.popular.app.api.enums.PageTypeEnums;
import cn.populartech.popular.app.mapper.AppArticleMapper;
import cn.populartech.popular.app.mapper.AppPageMapper;
import cn.populartech.popular.app.mapper.AppTabbarMapper;
import cn.populartech.popular.app.service.AppIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * app 页面控制
 *
 * @author popular
 * @date 2023/6/8
 */

@Service
@RequiredArgsConstructor
public class AppIndexServiceImpl implements AppIndexService {

    private final AppArticleMapper appArticleMapper;

    private final AppTabbarMapper appTabbarMapper;

    private final AppPageMapper appPageMapper;

    /**
     * 商城首页 首页数据
     */
    @Override
    public Map<String, Object> index() {
        Map<String, Object> response = new LinkedHashMap<>();
        AppPageEntity appPageEntity = appPageMapper.selectOne(Wrappers.<AppPageEntity>lambdaQuery()
                        .eq(AppPageEntity::getPageType, PageTypeEnums.HOME.getPageType())
                        .orderByDesc(AppPageEntity::getCreateTime),
                false
        );
        List<AppArticleEntity> articleList = appArticleMapper
                .selectList(Wrappers.<AppArticleEntity>lambdaQuery().orderByDesc(AppArticleEntity::getSort));
        response.put("pages", appPageEntity);
        response.put("article", articleList);
        return response;
    }

    /**
     * 导航栏配置
     *
     * @return Map<String, Object>
     */
    @Override
    public Map<String, Object> config() {
        Map<String, Object> response = new LinkedHashMap<>();
        List<AppTabbarEntity> tabbarEntityList = appTabbarMapper
                .selectList(Wrappers.<AppTabbarEntity>lambdaQuery().orderByAsc(AppTabbarEntity::getSortOrder));
        response.put("tabbar", tabbarEntityList);
        return response;
    }

    /**
     * 根据类型查询页面配置
     *
     * @param pageType 页面类型
     * @return {@link AppPageEntity }
     */
    @Override
    public AppPageEntity decorate(Integer pageType) {
        return appPageMapper.selectOne(Wrappers.<AppPageEntity>lambdaQuery().eq(AppPageEntity::getPageType, pageType)
                .orderByDesc(AppPageEntity::getCreateTime), false);
    }

}
