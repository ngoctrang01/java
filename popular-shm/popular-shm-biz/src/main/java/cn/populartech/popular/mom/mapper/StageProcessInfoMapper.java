package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.StageProcessInfoEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface StageProcessInfoMapper extends PopularBaseMapper<StageProcessInfoEntity> {
    IPage<Map> getStageProcessInfoPage(Page page, @Param("bean")StageProcessInfoEntity stageProcessInfo);
}