package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;

import cn.populartech.popular.warehouse.VO.WmsDocumentInfoVo;
import cn.populartech.popular.warehouse.entity.WmsDocumentInfoEntity;
import cn.populartech.popular.warehouse.service.WmsDocumentInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 单据管理
 *
 * @author popular
 * @date 2025-02-23 17:46:59
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsDocumentInfo" )
@Tag(description = "wmsDocumentInfo" , name = "单据管理管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsDocumentInfoController {

    private final WmsDocumentInfoService wmsDocumentInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsDocumentInfo 单据管理
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentInfo_view')" )
    public R getWmsDocumentInfoPage(@ParameterObject Page page,@ParameterObject WmsDocumentInfoEntity wmsDocumentInfo) {
      //  LambdaQueryWrapper<WmsDocumentInfoEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsDocumentInfoService.getWmsDocumentInfoPage(page, wmsDocumentInfo));
    }


    /**
     * 通过id查询单据管理
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsDocumentInfoService.getById(id));
    }

    /**
     * 新增单据管理
     * @param wmsDocumentInfo 单据管理
     * @return R
     */
    @Operation(summary = "新增单据管理" , description = "新增单据管理" )
    @SysLog("新增单据管理" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentInfo_add')" )
    public R save(@RequestBody WmsDocumentInfoEntity wmsDocumentInfo) {
		PopularUser user = SecurityUtils.getUser();
		wmsDocumentInfo.setTenantId(user.getTenantId().intValue());
		wmsDocumentInfo.setCloseFlag("0");
		wmsDocumentInfo.setCreateUser(user.getId().intValue());
		wmsDocumentInfo.setCreateTime(LocalDateTime.now());
        return R.ok(wmsDocumentInfoService.save(wmsDocumentInfo));
    }

    /**
     * 修改单据管理
     * @param wmsDocumentInfo 单据管理
     * @return R
     */
    @Operation(summary = "修改单据管理" , description = "修改单据管理" )
    @SysLog("修改单据管理" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentInfo_edit')" )
    public R updateById(@RequestBody WmsDocumentInfoEntity wmsDocumentInfo) {
		PopularUser user = SecurityUtils.getUser();
		wmsDocumentInfo.setUpdateTime(LocalDateTime.now());
		wmsDocumentInfo.setUpdateUser(user.getId().intValue());
        return R.ok(wmsDocumentInfoService.updateById(wmsDocumentInfo));
    }

    /**
     * 通过id删除单据管理
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除单据管理" , description = "通过id删除单据管理" )
    @SysLog("通过id删除单据管理" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsDocumentInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsDocumentInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentInfo_export')" )
    public List<WmsDocumentInfoEntity> export(WmsDocumentInfoEntity wmsDocumentInfo) {
        return wmsDocumentInfoService.list(Wrappers.query(wmsDocumentInfo));
    }

	@PostMapping("/import")
	@PreAuthorize("@pms.hasPermission('mom_wmsDocumentInfo_import')")
	public R importDocument(@RequestExcel List<WmsDocumentInfoVo> excelVOList, BindingResult bindingResult) throws Exception {
		return wmsDocumentInfoService.importDocument(excelVOList, bindingResult,"1");
	}

	@PostMapping("/importOutDocument")
	@PreAuthorize("@pms.hasPermission('mom_wmsDocumentInfo_import')")
	public R importOutDocument(@RequestExcel List<WmsDocumentInfoVo> excelVOList, BindingResult bindingResult) throws Exception {
		return wmsDocumentInfoService.importDocument(excelVOList, bindingResult,"2");
	}
}