
package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.SysPartIqcTesttypePageReq;
import cn.populartech.popular.mom.dto.SysPartIqcTesttypePageResp;
import cn.populartech.popular.mom.entity.SysPartIqcTesttypeEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * IQC测试项目管理-大项表单
 *
 * @author pig
 * @date 2023-04-25 17:31:14
 */
@Mapper
public interface SysPartIqcTesttypeMapper extends PopularBaseMapper<SysPartIqcTesttypeEntity> {

	Page<SysPartIqcTesttypePageResp> getPage(Page page, @Param("req") SysPartIqcTesttypePageReq req);
}