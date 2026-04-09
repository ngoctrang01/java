package cn.populartech.popular.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.app.api.entity.AppArticleCategoryEntity;
import cn.populartech.popular.app.mapper.AppArticleCategoryMapper;
import cn.populartech.popular.app.service.AppArticleCategoryService;
import org.springframework.stereotype.Service;

/**
 * 文章分类表
 *
 * @author pig
 * @date 2023-06-07 16:28:03
 */
@Service
public class AppArticleCategoryServiceImpl extends ServiceImpl<AppArticleCategoryMapper, AppArticleCategoryEntity>
		implements AppArticleCategoryService {

}
