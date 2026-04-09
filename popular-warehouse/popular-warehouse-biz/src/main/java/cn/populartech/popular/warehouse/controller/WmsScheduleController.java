package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsScheduleEntity;
import cn.populartech.popular.warehouse.service.WmsScheduleService;
;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 排产表
 *
 * @author pig
 * @date 2023-09-26 14:56:42
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsSchedule" )
@Tag(description = "wmsSchedule" , name = "排产表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsScheduleController {

    private final  WmsScheduleService wmsScheduleService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsSchedule 排产表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R getWmsSchedulePage(@ParameterObject Page page,@ParameterObject WmsScheduleEntity wmsSchedule) {
        return R.ok(wmsScheduleService.getAllWmsSchedule(page, wmsSchedule));
    }


    /**
     * 通过id查询排产表
     * @param scheduleId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{scheduleId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R getById(@PathVariable("scheduleId" ) Integer scheduleId) {
        return R.ok(wmsScheduleService.getById(scheduleId));
    }

    /**
     * 新增排产表
     * @param wmsSchedule 排产表
     * @return R
     */
    @Operation(summary = "新增排产表" , description = "新增排产表" )
    @SysLog("新增排产表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R save(@RequestBody WmsScheduleEntity wmsSchedule) throws Exception {
		WmsScheduleEntity where = new WmsScheduleEntity();
		where.setMachineId(wmsSchedule.getMachineId());
		where.setModelCode(wmsSchedule.getModelCode());
		QueryWrapper<WmsScheduleEntity> queryWrapper = Wrappers.query(where);
		List<WmsScheduleEntity> list = wmsScheduleService.list(queryWrapper);
		if (null != list && list.size() > 0){
			throw new Exception("该物料已在该机台下，请检查！");
		}
		PopularUser user = SecurityUtils.getUser();
		wmsSchedule.setIsProduce("0");
		wmsSchedule.setTenantId(Long.valueOf(user.getTenantId().intValue()));
		return R.ok(wmsScheduleService.save(wmsSchedule));
    }

    /**
     * 修改排产表
     * @param wmsSchedule 排产表
     * @return R
     */
    @Operation(summary = "修改排产表" , description = "修改排产表" )
    @SysLog("修改排产表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R updateById(@RequestBody WmsScheduleEntity wmsSchedule) {
        return R.ok(wmsScheduleService.updateById(wmsSchedule));
    }

    /**
     * 通过id删除排产表
     * @param ids scheduleId列表
     * @return R
     */
    @Operation(summary = "通过id删除排产表" , description = "通过id删除排产表" )
    @SysLog("通过id删除排产表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsScheduleService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsSchedule 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsSchedule_export')" )
    public List<WmsScheduleEntity> export(WmsScheduleEntity wmsSchedule) {
        return wmsScheduleService.list(Wrappers.query(wmsSchedule));
    }

	/**
	 * 新增排产表
	 * @param wmsSchedule 排产表
	 * @return R
	 */
	@Operation(summary = "排产" , description = "排产" )
	@SysLog("排产" )
	@PostMapping("/saveProductSchedule")
	@PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
	public R saveProductSchedule(@RequestBody WmsScheduleEntity wmsSchedule) {
		return R.ok(wmsScheduleService.saveProductSchedule(wmsSchedule));
	}
}