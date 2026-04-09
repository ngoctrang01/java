package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.dto.SysCustomerPartPageReq;
import cn.populartech.popular.mom.dto.SysCustomerPartSaveReq;
import cn.populartech.popular.mom.entity.SysCustomerPartEntity;
import cn.populartech.popular.mom.service.impl.SysCustomerPartServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 客户料号
 *
 * @author mojianyue
 * @date 2023-09-17 20:52:26
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysCustomerPart" )
@Tag(description = "sysCustomerPart" , name = "工厂建模-客户资料-绑定料号" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysCustomerPartController {

    private final SysCustomerPartServiceImpl sysCustomerPartService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysCustomerPart 客户料号
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('popular_sysCustomerPart_view')" )
    public R getSysCustomerPartPage(@ParameterObject Page page,@ParameterObject SysCustomerPartPageReq req) {
        return R.ok(sysCustomerPartService.getBaseMapper().getPageByScope(page, req, DataScope.of()));
    }


    /**
     * 通过id查询客户料号
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysCustomerPartService.getById(id));
    }

    /**
     * 新增客户料号
     * @param SysCustomerPartSaveReq 客户料号
     * @return R
     */
    @Operation(summary = "新增客户料号" , description = "新增客户料号" )
    @SysLog("新增客户料号" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('popular_sysCustomerPart_edit')" )
    public R save(@RequestBody SysCustomerPartSaveReq req) {
        return R.ok(sysCustomerPartService.save(req));
    }

    /**
     * 修改客户料号
     * @param sysCustomerPart 客户料号
     * @return R
     */
    @Operation(summary = "修改客户料号" , description = "修改客户料号" )
    @SysLog("修改客户料号" )
	@RequestMapping(value = "/updateCustomerPart",method = RequestMethod.POST)
    public R updateById(@RequestBody SysCustomerPartEntity sysCustomerPart) {
        return R.ok(sysCustomerPartService.updateByIdAndSaveHt(sysCustomerPart));
    }

    /**
     * 通过id删除客户料号
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除客户料号" , description = "通过id删除客户料号" )
    @SysLog("通过id删除客户料号" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('popular_sysCustomerPart_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysCustomerPartService.removeBatchByIdsAndSaveHt(CollUtil.toList(ids)));
    }


//    /**
//     * 导出excel 表格
//     * @param sysCustomerPart 查询条件
//     * @return excel 文件流
//     */
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('popular_sysCustomerPart_export')" )
//    public List<SysCustomerPartEntity> export(SysCustomerPartEntity sysCustomerPart) {
//        return sysCustomerPartService.list(Wrappers.query(sysCustomerPart));
//    }
}