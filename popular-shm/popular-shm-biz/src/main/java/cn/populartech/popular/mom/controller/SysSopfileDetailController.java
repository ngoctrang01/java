package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysSopfileDetailEntity;
import cn.populartech.popular.mom.service.SysSopfileDetailService;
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
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-11 15:45:32
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysSopfileDetail" )
@Tag(description = "sysSopfileDetail" , name = "${tableComment}管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysSopfileDetailController {

    private final  SysSopfileDetailService sysSopfileDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysSopfileDetail ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('popular_sysSopfileDetail_view')" )
    public R getSysSopfileDetailPage(@ParameterObject Page page,@ParameterObject SysSopfileDetailEntity sysSopfileDetail) {
        LambdaQueryWrapper<SysSopfileDetailEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.eq(true,SysSopfileDetailEntity::getFileId,sysSopfileDetail.getFileId());
        return R.ok(sysSopfileDetailService.page(page, wrapper));
    }


    /**
     * 通过id查询${tableComment}
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('popular_sysSopfileDetail_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysSopfileDetailService.getById(id));
    }

    /**
     * 新增${tableComment}
     * @param sysSopfileDetail ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('popular_sysSopfileDetail_add')" )
    public R save(@RequestBody SysSopfileDetailEntity sysSopfileDetail) {
        return R.ok(sysSopfileDetailService.save(sysSopfileDetail));
    }

    /**
     * 修改${tableComment}
     * @param sysSopfileDetail ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('popular_sysSopfileDetail_edit')" )
    public R updateById(@RequestBody SysSopfileDetailEntity sysSopfileDetail) {
        return R.ok(sysSopfileDetailService.updateById(sysSopfileDetail));
    }

    /**
     * 通过id删除${tableComment}
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('popular_sysSopfileDetail_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysSopfileDetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysSopfileDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('popular_sysSopfileDetail_export')" )
    public List<SysSopfileDetailEntity> export(SysSopfileDetailEntity sysSopfileDetail) {
        return sysSopfileDetailService.list(Wrappers.query(sysSopfileDetail));
    }
}