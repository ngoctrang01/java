package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.MachineTypeEntity;
import cn.populartech.popular.mom.entity.MachineTypeHtEntity;
import cn.populartech.popular.mom.entity.ModelInfoHtEntity;
import cn.populartech.popular.mom.service.ModelInfoHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.ModelInfoEntity;
import cn.populartech.popular.mom.service.ModelInfoService;
import org.springframework.beans.BeanUtils;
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
import java.util.List;
import java.util.Map;

/**
 * 模具信息表
 *
 * @author popular
 * @date 2025-12-18 15:33:54
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/modelInfo" )
@Tag(description = "modelInfo" , name = "模具信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ModelInfoController {

    private final  ModelInfoService modelInfoService;
    @Autowired
    private ModelInfoHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param modelInfo 模具信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_modelInfo_view')" )
    public R getModelInfoPage(@ParameterObject Page page,@ParameterObject ModelInfoEntity modelInfo) {
        return R.ok(modelInfoService.getModelInfoPage(page, modelInfo));
    }


    /**
     * 通过id查询模具信息表
     * @param modelId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{modelId}" )
    @PreAuthorize("@pms.hasPermission('mom_modelInfo_view')" )
    public R getById(@PathVariable("modelId" ) Long modelId) {
        return R.ok(modelInfoService.getById(modelId));
    }

    /**
     * 新增模具信息表
     * @param modelInfo 模具信息表
     * @return R
     */
    @Operation(summary = "新增模具信息表" , description = "新增模具信息表" )
    @SysLog("新增模具信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_modelInfo_add')" )
    public R save(@RequestBody ModelInfoEntity modelInfo) {
//        if(StringUtils.isEmpty(modelInfo.getModelBarcode())){
//            Map map = I18Utils.getMessageI18Info("exception_code_001");
//            return R.failed(map);
//        }
        PopularUser user = SecurityUtils.getUser();
        ModelInfoEntity queryModel = new ModelInfoEntity();
        queryModel.setModelNo(modelInfo.getModelNo());
        queryModel.setShapeId(modelInfo.getShapeId());
        queryModel.setSizeId(modelInfo.getSizeId());
        queryModel.setModelId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ModelInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<ModelInfoEntity> list = modelInfoService.list(nameWrapper);
        if (null != list && list.size() > 0) {
            Map map = I18Utils.getMessageI18Info("exception_model_002");
            return R.failed(map);
        }

        modelInfo.setModelId(null);
        modelInfo.setTenantId(user.getTenantId());
        modelInfo.setDeptId(user.getDeptId());
        modelInfo.setStatus("0");
        modelInfo.setCreateBy(user.getUsername());
        modelInfo.setCreateTime(LocalDateTime.now());
        modelInfoService.save(modelInfo);
        ModelInfoHtEntity htEntity = new ModelInfoHtEntity();
        BeanUtils.copyProperties(modelInfo, htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改模具信息表
     * @param modelInfo 模具信息表
     * @return R
     */
    @Operation(summary = "修改模具信息表" , description = "修改模具信息表" )
    @SysLog("修改模具信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_modelInfo_edit')" )
    public R updateById(@RequestBody ModelInfoEntity modelInfo) {
        PopularUser user = SecurityUtils.getUser();
        modelInfo.setUpdateBy(user.getUsername());
        modelInfo.setUpdateTime(LocalDateTime.now());
        ModelInfoHtEntity htEntity = new ModelInfoHtEntity();
        BeanUtils.copyProperties(modelInfo,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(modelInfoService.updateById(modelInfo));
    }

    /**
     * 通过id删除模具信息表
     * @param ids modelId列表
     * @return R
     */
    @Operation(summary = "通过id删除模具信息表" , description = "通过id删除模具信息表" )
    @SysLog("通过id删除模具信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_modelInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(modelInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    @GetMapping("/getModelList")
    public List getModelList(@ParameterObject ModelInfoEntity modelInfo) {
        PopularUser user = SecurityUtils.getUser();
        ModelInfoEntity modelInfo1 = new ModelInfoEntity();
        modelInfo1.setTenantId(user.getTenantId());
        if(null != modelInfo.getShapeId()){
            modelInfo1.setShapeId(modelInfo.getShapeId());
        }
        if(null != modelInfo.getSizeId()){
            modelInfo1.setSizeId(modelInfo.getSizeId());
        }

        QueryWrapper<ModelInfoEntity> wrapper = Wrappers.query(modelInfo1);

        return modelInfoService.list(wrapper);
    }



    /**
     * 导出excel 表格
     * @param modelInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_modelInfo_export')" )
    public List<ModelInfoEntity> export(ModelInfoEntity modelInfo) {
        return modelInfoService.list(Wrappers.query(modelInfo));
    }
}