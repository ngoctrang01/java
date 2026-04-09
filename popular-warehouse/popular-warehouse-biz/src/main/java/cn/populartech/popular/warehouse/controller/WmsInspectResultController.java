package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsInspectEntity;
import cn.populartech.popular.warehouse.service.WmsInspectService;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsInspectResultEntity;
import cn.populartech.popular.warehouse.service.WmsInspectResultService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 检验结果表
 *
 * @author pig
 * @date 2023-10-01 00:18:29
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsInspectResult" )
@Tag(description = "wmsInspectResult" , name = "检验结果表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsInspectResultController {
	private static final Logger LOGGER = LogManager.getLogger(WmsInspectResultController.class);

    private final  WmsInspectResultService wmsInspectResultService;

	@Autowired
	private final WmsStockServiceImpl stockServiceImpl;

	@Autowired
	private final WmsInspectService inspectService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsInspectResult 检验结果表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R getWmsInspectResultPage(@ParameterObject Page page,@ParameterObject WmsInspectResultEntity wmsInspectResult) {
        LambdaQueryWrapper<WmsInspectResultEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsInspectResultService.page(page, wrapper));
    }


    /**
     * 通过id查询检验结果表
     * @param resultId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{resultId}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R getById(@PathVariable("resultId" ) Integer resultId) {
        return R.ok(wmsInspectResultService.getById(resultId));
    }

    /**
     * 新增检验结果表
     * @param wmsInspectResult 检验结果表
     * @return R
     */
    @Operation(summary = "新增检验结果表" , description = "新增检验结果表" )
    @SysLog("新增检验结果表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R save(@RequestBody WmsInspectResultEntity wmsInspectResult) {
        return R.ok(wmsInspectResultService.save(wmsInspectResult));
    }

    /**
     * 修改检验结果表
     * @param wmsInspectResult 检验结果表
     * @return R
     */
    @Operation(summary = "修改检验结果表" , description = "修改检验结果表" )
    @SysLog("修改检验结果表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R updateById(@RequestBody WmsInspectResultEntity wmsInspectResult) {
        return R.ok(wmsInspectResultService.updateById(wmsInspectResult));
    }

    /**
     * 通过id删除检验结果表
     * @param ids resultId列表
     * @return R
     */
    @Operation(summary = "通过id删除检验结果表" , description = "通过id删除检验结果表" )
    @SysLog("通过id删除检验结果表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsInspectResultService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsInspectResult 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsInspectResult_export')" )
    public List<WmsInspectResultEntity> export(WmsInspectResultEntity wmsInspectResult) {
        return wmsInspectResultService.list(Wrappers.query(wmsInspectResult));
    }

	@Operation(summary = "获取检验项目" , description = "获取检验项目" )
	@SysLog("获取检验项目" )
	@PostMapping("/getInspectItem")
	@PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
	public R getInspectItem(@RequestParam("partNo") String partNo, @RequestParam("inspectId") String inspectId) {
		return R.ok(wmsInspectResultService.getInspectItem(partNo, inspectId));
	}

	@Operation(summary = "获取检验项目" , description = "获取检验项目" )
	@SysLog("获取检验项目" )
	@PostMapping("/getItemNull")
	@PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
	public R getItemNull(@RequestParam("partNo") String partNo, @RequestParam("inspectId") String inspectId) {
		return R.ok(wmsInspectResultService.getItemNull(partNo, inspectId));
	}

	@Operation(summary = "保存检验结果" , description = "保存检验结果" )
	@SysLog("保存检验结果" )
	@PostMapping("/saveInspectResult")
	@PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
	public R saveInspectResult(@RequestBody JSONObject obj) throws Exception {
		LOGGER.error("saveInspectResult>>>>>>>>>>>>>>>>>>" + obj.toJSONString());
		JSONArray object = obj.getJSONArray("list");
		Integer status = obj.getInteger("status");
		List<WmsInspectResultEntity> list = new ArrayList<WmsInspectResultEntity>();
		int resultId = 0;
		Map reInsert = new HashMap();
		int totalResult = 0;
		for (int i= 0; i < object.size(); i++) {
			if (null != object.getJSONObject(i).get("result_id")) {
				resultId = object.getJSONObject(i).getInteger("result_id");
			} else {
				totalResult = ++totalResult;
			}
			WmsInspectResultEntity entity = new WmsInspectResultEntity();
			entity.setResultId(resultId);
			entity.setInspectId(object.getJSONObject(i).getString("inspectId"));
			entity.setItemId(object.getJSONObject(i).getString("item_id"));
			entity.setResultValue(object.getJSONObject(i).getString("result_value"));
			PopularUser user = SecurityUtils.getUser();
			entity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
			entity.setCreateTime(LocalDateTime.now());
			entity.setUpdateTime(LocalDateTime.now());
			entity.setUpdateBy(user.getId().intValue()+"");
			entity.setCreateBy(user.getId().intValue()+"");
			entity.setStatus(status);
			if (null == reInsert.get(entity.getItemId())){
				list.add(entity);
				reInsert.put(entity.getItemId(), resultId);
			}
		}

		if (null != object && object.size() > 0) {
			WmsInspectResultEntity where = new WmsInspectResultEntity();
			where.setInspectId(object.getJSONObject(0).getInteger("inspectId")+"");
			QueryWrapper<WmsInspectResultEntity> queryWrapper = Wrappers.query(where);
			List<WmsInspectResultEntity> saveList = wmsInspectResultService.list(queryWrapper);
			if (saveList.size() == totalResult){
				throw new Exception("该数据已提交过，请勿重复提交!");
			}
		}

		if (list.size() > 0) {
			wmsInspectResultService.updateInspectResult(list);
		}
		return R.ok();
	}

	@Operation(summary = "一键入库" , description = "一键入库" )
	@SysLog("一键入库" )
	@PostMapping("/oneInput")
	public R oneInput(@RequestBody JSONArray obj) {
		LOGGER.error(obj.toJSONString());
		if (null != obj && obj.size() > 0){
			for(int i = 0; i < obj.size(); i++){
				stockServiceImpl.submitStockInfo(obj.getJSONObject(i));
			}
		} else {
			return R.failed("未选择数据，请检查！");
		}
		return R.ok();
	}

	@Operation(summary = "查浆料半成品仓" , description = "查浆料半成品仓" )
	@SysLog("查浆料半成品仓" )
	@GetMapping("/getWmsStockWIP27")
	public R getWmsStockWIP27(@ParameterObject Page page) {
		return R.ok(wmsInspectResultService.getWmsStockWIP27(page));
	}

	@Operation(summary = "查浆料半成品仓" , description = "查浆料半成品仓" )
	@SysLog("查浆料半成品仓" )
	@GetMapping("/getWmsStockLockStatus")
	public R getWmsStockLockStatus(@ParameterObject Page page) {
		return R.ok(wmsInspectResultService.getWmsStockLockStatus(page));
	}
}