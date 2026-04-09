package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.VO.SysRepairInfoVo;
import cn.populartech.popular.mom.entity.SysRepairInfoEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysRepairInfoMapper extends PopularBaseMapper<SysRepairInfoEntity> {

	IPage<Map> getSysRepairInfoPage(Page page,@Param("bean") SysRepairInfoEntity sysParttemplateTerminal);

	List<SysRepairInfoVo> export(@Param("bean")SysRepairInfoEntity sysRepairInfo);

}