package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.ProcessDefectInfoEntity;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.ProcessDefectDetailEntity;
import cn.populartech.popular.mom.service.ProcessDefectDetailService;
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
import java.util.List;
import java.util.Map;

/**
 * 制程不良详情
 *
 * @author popular
 * @date 2025-12-18 16:41:44
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/processDefectDetail" )
@Tag(description = "processDefectDetail" , name = "制程不良详情管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProcessDefectDetailController {

    private final  ProcessDefectDetailService processDefectDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param processDefectDetail 制程不良详情
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_processDefectDetail_view')" )
    public R getProcessDefectDetailPage(@ParameterObject Page page,@ParameterObject ProcessDefectDetailEntity processDefectDetail) {
        LambdaQueryWrapper<ProcessDefectDetailEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ProcessDefectDetailEntity::getProcessId, processDefectDetail.getProcessId());
        wrapper.orderByAsc(ProcessDefectDetailEntity::getSort);
        return R.ok(processDefectDetailService.page(page, wrapper));
    }


    /**
     * 通过id查询制程不良详情
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_processDefectDetail_view')" )
    public R getById(@PathVariable("id" ) long id) {
        return R.ok(processDefectDetailService.getById(id));
    }

    /**
     * 新增制程不良详情
     * @param processDefectDetail 制程不良详情
     * @return R
     */
    @Operation(summary = "新增制程不良详情" , description = "新增制程不良详情" )
    @SysLog("新增制程不良详情" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_processDefectDetail_add')" )
    public R save(@RequestBody ProcessDefectDetailEntity processDefectDetail) {
        PopularUser user = SecurityUtils.getUser();
        ProcessDefectDetailEntity queryModel = new ProcessDefectDetailEntity();
        queryModel.setProcessId(processDefectDetail.getProcessId());
        queryModel.setDefectId(processDefectDetail.getDefectId());
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProcessDefectDetailEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProcessDefectDetailEntity> list = processDefectDetailService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_processDetai_001");
            return R.failed(map);
        }
        processDefectDetail.setTenantId(user.getTenantId());
        processDefectDetail.setDeptId(user.getDeptId());
        processDefectDetail.setCreateBy(user.getUsername());
        processDefectDetail.setCreateTime(LocalDateTime.now());
        processDefectDetailService.save(processDefectDetail);
        return R.ok();
    }

    /**
     * 修改制程不良详情
     * @param processDefectDetail 制程不良详情
     * @return R
     */
    @Operation(summary = "修改制程不良详情" , description = "修改制程不良详情" )
    @SysLog("修改制程不良详情" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_processDefectDetail_edit')" )
    public R updateById(@RequestBody ProcessDefectDetailEntity processDefectDetail) {
        PopularUser user = SecurityUtils.getUser();
        ProcessDefectDetailEntity queryModel = new ProcessDefectDetailEntity();
        queryModel.setProcessId(processDefectDetail.getProcessId());
        queryModel.setDefectId(processDefectDetail.getDefectId());
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProcessDefectDetailEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProcessDefectDetailEntity> list = processDefectDetailService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_processDetai_001");
            return R.failed(map);
        }
        processDefectDetail.setUpdateBy(user.getUsername());
        processDefectDetail.setUpdateTime(LocalDateTime.now());
        return R.ok(processDefectDetailService.updateById(processDefectDetail));
    }

    /**
     * 通过id删除制程不良详情
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除制程不良详情" , description = "通过id删除制程不良详情" )
    @SysLog("通过id删除制程不良详情" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_processDefectDetail_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(processDefectDetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param processDefectDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_processDefectDetail_export')" )
    public List<ProcessDefectDetailEntity> export(ProcessDefectDetailEntity processDefectDetail) {
        return processDefectDetailService.list(Wrappers.query(processDefectDetail));
    }
}