package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsInputDetail;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WmsInputDetailMapper extends PopularBaseMapper<WmsInputDetail> {
	/**
	 * 分页查询
	 * @param page
	 * @param req
	 * @return
	 */
	Page<WmsInputDetailPageResp> getPage(Page page, @Param("req") WmsInputDetailPageReq req);

    List<WmsInputDetailPageResp> getDetailByInputId(Long inputId);

	Integer getRemainder(Long inputId);
}