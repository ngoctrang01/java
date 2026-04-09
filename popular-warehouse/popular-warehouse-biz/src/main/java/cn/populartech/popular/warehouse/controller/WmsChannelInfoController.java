package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsChannelInfoEntity;
import cn.populartech.popular.warehouse.service.WmsChannelInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 仓位
 *
 * @author popular
 * @date 2025-02-22 16:31:31
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsChannelInfo" )
@Tag(description = "wmsChannelInfo" , name = "仓位管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsChannelInfoController {

    private final WmsChannelInfoService wmsChannelInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsChannelInfo 仓位
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('admin_wmsChannelInfo_view')" )
    public R getWmsChannelInfoPage(@ParameterObject Page page,@ParameterObject WmsChannelInfoEntity wmsChannelInfo) {
        LambdaQueryWrapper<WmsChannelInfoEntity> wrapper = Wrappers.lambdaQuery();
		PopularUser user = SecurityUtils.getUser();
		wrapper.eq(WmsChannelInfoEntity::getTenantId,user.getTenantId().intValue());
		wrapper.like(WmsChannelInfoEntity::getChannelName,wmsChannelInfo.getChannelName());
		wrapper.like(WmsChannelInfoEntity::getChannelCode,wmsChannelInfo.getChannelCode());
        return R.ok(wmsChannelInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询仓位
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('admin_wmsChannelInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsChannelInfoService.getById(id));
    }

    /**
     * 新增仓位
     * @param wmsChannelInfo 仓位
     * @return R
     */
    @Operation(summary = "新增仓位" , description = "新增仓位" )
    @SysLog("新增仓位" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('admin_wmsChannelInfo_add')" )
    public R save(@RequestBody WmsChannelInfoEntity wmsChannelInfo) {
		PopularUser user = SecurityUtils.getUser();
		wmsChannelInfo.setTenantId(user.getTenantId().intValue());
		wmsChannelInfo.setCreateUser(user.getId().intValue());
		wmsChannelInfo.setCreateTime(LocalDateTime.now());
        return R.ok(wmsChannelInfoService.save(wmsChannelInfo));
    }

    /**
     * 修改仓位
     * @param wmsChannelInfo 仓位
     * @return R
     */
    @Operation(summary = "修改仓位" , description = "修改仓位" )
    @SysLog("修改仓位" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('admin_wmsChannelInfo_edit')" )
    public R updateById(@RequestBody WmsChannelInfoEntity wmsChannelInfo) {
		PopularUser user = SecurityUtils.getUser();
		wmsChannelInfo.setUpdateUser(user.getId().intValue());
		wmsChannelInfo.setUpdateTime(LocalDateTime.now());
        return R.ok(wmsChannelInfoService.updateById(wmsChannelInfo));
    }

    /**
     * 通过id删除仓位
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除仓位" , description = "通过id删除仓位" )
    @SysLog("通过id删除仓位" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('admin_wmsChannelInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsChannelInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }

	@Operation(summary = "根据料号或者料号id获取料号列表")
	@GetMapping("/getWmsChannelList" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getWmsChannelList(@RequestParam(value = "channelCode",required = false) Object channelCode) {
		QueryWrapper<WmsChannelInfoEntity> wrapper = new QueryWrapper<>();
		PopularUser user = SecurityUtils.getUser();
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		wrapper.eq("tenant_id",user.getTenantId().intValue());
		if(null != channelCode){
			wrapper.like("channel_name",channelCode);
			wrapper.or().like("channel_code",channelCode);
		}
		list.addAll(wmsChannelInfoService.listMaps(wrapper));
		return list;
	}


    /**
     * 导出excel 表格
     * @param wmsChannelInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('admin_wmsChannelInfo_export')" )
    public List<WmsChannelInfoEntity> export(WmsChannelInfoEntity wmsChannelInfo) {
        return wmsChannelInfoService.list(Wrappers.query(wmsChannelInfo));
    }
}