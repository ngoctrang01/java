package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.SysCustomerPartPageReq;
import cn.populartech.popular.mom.dto.SysCustomerPartPageResp;
import cn.populartech.popular.mom.entity.SysCustomerPartEntity;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SysCustomerPartMapper extends PopularBaseMapper<SysCustomerPartEntity> {

	@Insert("insert into sys_customer_part_ht  select * from sys_customer_part where id = #{id}")
	void saveHtById(@Param("id") Integer id);


	Page<SysCustomerPartPageResp>  getPageByScope(Page page, @Param("req") SysCustomerPartPageReq req, DataScope of);
}