package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageResp;
import cn.populartech.popular.warehouse.dto.WmsOutDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsOutDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsInputDetail;
import cn.populartech.popular.warehouse.entity.WmsOutDetail;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WmsOutDetailMapper extends PopularBaseMapper<WmsOutDetail> {
	/**
	 * 分页查询
	 * @param page
	 * @param req
	 * @return
	 */
	Page<WmsOutDetailPageResp> getPage(Page page, @Param("req") WmsOutDetailPageReq req);

    List<WmsOutDetailPageResp> getDetailByInputId(Long outId);
}