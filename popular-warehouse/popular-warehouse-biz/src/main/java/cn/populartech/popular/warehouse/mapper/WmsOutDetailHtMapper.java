package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsOutDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsOutDetail;
import cn.populartech.popular.warehouse.entity.WmsOutDetailHt;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WmsOutDetailHtMapper extends PopularBaseMapper<WmsOutDetailHt> {

}