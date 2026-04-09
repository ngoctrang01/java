package cn.populartech.popular.app.service;

import com.github.yulichang.base.MPJBaseService;
import cn.populartech.popular.app.api.entity.AppArticleCollectEntity;

public interface AppArticleCollectService extends MPJBaseService<AppArticleCollectEntity> {

	Boolean saveArticleCollect(AppArticleCollectEntity appArticleCollect);

}
