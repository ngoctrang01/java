package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.StageProcessInfoEntity;
import org.springdoc.api.annotations.ParameterObject;

public interface StageProcessInfoService extends IService<StageProcessInfoEntity> {
    IPage getStageProcessInfoPage( Page page,  StageProcessInfoEntity stageProcessInfo);
}