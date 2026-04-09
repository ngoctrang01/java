package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DefectRecordDto;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import cn.populartech.popular.mom.entity.ProductArtEntity;
import cn.populartech.popular.mom.entity.ProductSizeEntity;
import cn.populartech.popular.mom.entity.ProductSizeHtEntity;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.ProcessDefectInfoEntity;
import cn.populartech.popular.mom.service.ProcessDefectInfoService;
import org.springframework.beans.BeanUtils;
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
 * 制程不良信息表
 *
 * @author popular
 * @date 2025-12-18 15:41:41
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/processDefectInfo" )
@Tag(description = "processDefectInfo" , name = "制程不良信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProcessDefectInfoController {

    private final  ProcessDefectInfoService processDefectInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param processDefectInfo 制程不良信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_processDefectInfo_view')" )
    public R getProcessDefectInfoPage(@ParameterObject Page page,@ParameterObject ProcessDefectInfoEntity processDefectInfo) {
        LambdaQueryWrapper<ProcessDefectInfoEntity> wrapper = Wrappers.lambdaQuery();
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(StrUtil.isNotBlank(processDefectInfo.getEnabled()), ProcessDefectInfoEntity::getEnabled, processDefectInfo.getEnabled());
        wrapper.eq(true,ProcessDefectInfoEntity::getTenantId, user.getTenantId());
        wrapper.eq(null !=processDefectInfo.getProcessId() ,ProcessDefectInfoEntity::getProcessId, processDefectInfo.getProcessId());
        wrapper.orderByDesc(ProcessDefectInfoEntity::getCreateTime);
        return R.ok(processDefectInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询制程不良信息表
     * @param processId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_processDefectInfo_view')" )
    public R getById(@PathVariable("id" ) Long id) {
        return R.ok(processDefectInfoService.getById(id));
    }

    /**
     * 新增制程不良信息表
     * @param processDefectInfo 制程不良信息表
     * @return R
     */
    @Operation(summary = "新增制程不良信息表" , description = "新增制程不良信息表" )
    @SysLog("新增制程不良信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_processDefectInfo_add')" )
    public R save(@RequestBody ProcessDefectInfoEntity processDefectInfo) {
        PopularUser user = SecurityUtils.getUser();
        ProcessDefectInfoEntity queryModel = new ProcessDefectInfoEntity();
        queryModel.setProcessId(processDefectInfo.getProcessId());
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProcessDefectInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProcessDefectInfoEntity> list = processDefectInfoService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_processDefect_001");
            return R.failed(map);
        }
        processDefectInfo.setTenantId(user.getTenantId());
        processDefectInfo.setDeptId(user.getDeptId());
        processDefectInfo.setCreateBy(user.getUsername());
        processDefectInfo.setCreateTime(LocalDateTime.now());
        processDefectInfoService.save(processDefectInfo);
//        ProductSizeHtEntity htEntity = new ProductSizeHtEntity();
//        BeanUtils.copyProperties(productSize,htEntity);
//        htEntity.setOperation("ADD");
//        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改制程不良信息表
     * @param processDefectInfo 制程不良信息表
     * @return R
     */
    @Operation(summary = "修改制程不良信息表" , description = "修改制程不良信息表" )
    @SysLog("修改制程不良信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_processDefectInfo_edit')" )
    public R updateById(@RequestBody ProcessDefectInfoEntity processDefectInfo) {
        PopularUser user = SecurityUtils.getUser();
        processDefectInfo.setUpdateBy(user.getUsername());
        processDefectInfo.setUpdateTime(LocalDateTime.now());
//        ProductSizeHtEntity htEntity = new ProductSizeHtEntity();
//        BeanUtils.copyProperties(productSize,htEntity);
//        htEntity.setOperation("UPDATE");
//        htService.save(htEntity);
        return R.ok(processDefectInfoService.updateById(processDefectInfo));
    }

    /**
     * 通过id删除制程不良信息表
     * @param ids processId列表
     * @return R
     */
    @Operation(summary = "通过id删除制程不良信息表" , description = "通过id删除制程不良信息表" )
    @SysLog("通过id删除制程不良信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_processDefectInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(processDefectInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param processDefectInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_processDefectInfo_export')" )
    public List<ProcessDefectInfoEntity> export(ProcessDefectInfoEntity processDefectInfo) {
        return processDefectInfoService.list(Wrappers.query(processDefectInfo));
    }


    @PostMapping("/getDefectByProcessId" )
    public R getDefectByProcessId( @RequestBody OrderWorkDto orderWorkDto) {
        return R.ok(processDefectInfoService.getDefectByProcessId(orderWorkDto));
    }

    @PostMapping("/addDefect" )
    public R addDefect(@RequestBody DefectRecordDto dto){
        processDefectInfoService.addDefect(dto);
        return R.ok();
    }

    @PostMapping("/deleteDefect" )
    public R deleteDefect(@RequestBody DefectRecordDto dto){
        processDefectInfoService.deleteDefect(dto);
        return R.ok();
    }

}