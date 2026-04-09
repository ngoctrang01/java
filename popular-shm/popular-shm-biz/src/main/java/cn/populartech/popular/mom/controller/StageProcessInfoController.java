package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.ProductColorEntity;
import cn.populartech.popular.mom.entity.ProductColorHtEntity;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.StageProcessInfoEntity;
import cn.populartech.popular.mom.service.StageProcessInfoService;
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
 * 区段制程关联表
 *
 * @author popular
 * @date 2026-01-09 11:23:21
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/stageProcessInfo" )
@Tag(description = "stageProcessInfo" , name = "区段制程关联表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class StageProcessInfoController {

    private final  StageProcessInfoService stageProcessInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param stageProcessInfo 区段制程关联表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
   // @PreAuthorize("@pms.hasPermission('mom_stageProcessInfo_view')" )
    public R getStageProcessInfoPage(@ParameterObject Page page,@ParameterObject StageProcessInfoEntity stageProcessInfo) {
        return R.ok(stageProcessInfoService.getStageProcessInfoPage(page, stageProcessInfo));
    }


    /**
     * 通过id查询区段制程关联表
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
   // @PreAuthorize("@pms.hasPermission('mom_stageProcessInfo_view')" )
    public R getById(@PathVariable("id" ) Long id) {
        return R.ok(stageProcessInfoService.getById(id));
    }

    /**
     * 新增区段制程关联表
     * @param stageProcessInfo 区段制程关联表
     * @return R
     */
    @Operation(summary = "新增区段制程关联表" , description = "新增区段制程关联表" )
    @SysLog("新增区段制程关联表" )
    @PostMapping
   // @PreAuthorize("@pms.hasPermission('mom_stageProcessInfo_add')" )
    public R save(@RequestBody StageProcessInfoEntity stageProcessInfo) {
        PopularUser user = SecurityUtils.getUser();
        StageProcessInfoEntity queryModel = new StageProcessInfoEntity();
        queryModel.setStageId(stageProcessInfo.getStageId());
        queryModel.setProcessId(stageProcessInfo.getProcessId());
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<StageProcessInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<StageProcessInfoEntity> list = stageProcessInfoService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_stageProcess_001");
            return R.failed(map);
        }

        stageProcessInfo.setId(null);
        stageProcessInfo.setTenantId(user.getTenantId());
        stageProcessInfo.setDeptId(user.getDeptId());
        stageProcessInfo.setCreateBy(user.getUsername());
        stageProcessInfo.setCreateTime(LocalDateTime.now());
        stageProcessInfoService.save(stageProcessInfo);
        return R.ok();
    }

    /**
     * 修改区段制程关联表
     * @param stageProcessInfo 区段制程关联表
     * @return R
     */
    @Operation(summary = "修改区段制程关联表" , description = "修改区段制程关联表" )
    @SysLog("修改区段制程关联表" )
    @PutMapping
  //  @PreAuthorize("@pms.hasPermission('mom_stageProcessInfo_edit')" )
    public R updateById(@RequestBody StageProcessInfoEntity stageProcessInfo) {
        stageProcessInfo.setUpdateBy(SecurityUtils.getUser().getUsername());
        stageProcessInfo.setUpdateTime(LocalDateTime.now());
        return R.ok(stageProcessInfoService.updateById(stageProcessInfo));
    }

    /**
     * 通过id删除区段制程关联表
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除区段制程关联表" , description = "通过id删除区段制程关联表" )
    @SysLog("通过id删除区段制程关联表" )
    @DeleteMapping
  //  @PreAuthorize("@pms.hasPermission('mom_stageProcessInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(stageProcessInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param stageProcessInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
   // @PreAuthorize("@pms.hasPermission('mom_stageProcessInfo_export')" )
    public List<StageProcessInfoEntity> export(StageProcessInfoEntity stageProcessInfo) {
        return stageProcessInfoService.list(Wrappers.query(stageProcessInfo));
    }
}