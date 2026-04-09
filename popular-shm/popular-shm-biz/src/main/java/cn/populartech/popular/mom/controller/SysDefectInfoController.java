package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;

import cn.populartech.popular.mom.entity.ProductColorEntity;
import cn.populartech.popular.mom.entity.SysDefectInfoEntity;
import cn.populartech.popular.mom.service.SysDefectInfoService;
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
 * 不良代码
 *
 * @author popular
 * @date 2025-06-12 18:00:34
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysDefectInfo")
@Tag(description = "sysDefectInfo", name = "不良代码管理")
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysDefectInfoController {

    private final SysDefectInfoService sysDefectInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysDefectInfo 不良代码
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysDefectInfo_view')" )
    public R getSysDefectInfoPage(@ParameterObject Page page,@ParameterObject SysDefectInfoEntity sysDefectInfo) {
        LambdaQueryWrapper<SysDefectInfoEntity> wrapper = Wrappers.lambdaQuery();
        PopularUser user = SecurityUtils.getUser();
        wrapper.like(StrUtil.isNotBlank(sysDefectInfo.getDefectCode()),SysDefectInfoEntity::getDefectCode,sysDefectInfo.getDefectCode());
		wrapper.like(StrUtil.isNotBlank(sysDefectInfo.getDefectName()),SysDefectInfoEntity::getDefectName,sysDefectInfo.getDefectName());
        wrapper.eq(sysDefectInfo.getDefectLevel() != null, SysDefectInfoEntity::getDefectLevel, sysDefectInfo.getDefectLevel());
        wrapper.eq(true, SysDefectInfoEntity::getTenantId, user.getTenantId());
        wrapper.orderByDesc(SysDefectInfoEntity::getCreateTime);
        return R.ok(sysDefectInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询不良代码
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysDefectInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysDefectInfoService.getById(id));
    }

    /**
     * 新增不良代码
     *
     * @param sysDefectInfo 不良代码
     * @return R
     */
    @Operation(summary = "新增不良代码" , description = "新增不良代码" )
    @SysLog("新增不良代码" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDefectInfo_add')" )
    public R save(@RequestBody SysDefectInfoEntity sysDefectInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysDefectInfo.setCreateTime(LocalDateTime.now());
		sysDefectInfo.setCreateBy(user.getUsername());
		sysDefectInfo.setTenantId(user.getTenantId());
        return R.ok(sysDefectInfoService.save(sysDefectInfo));
    }


    @GetMapping("/getDefectList")
    public List getDefectList(@RequestParam("defectName") Object defectName) {
        PopularUser user = SecurityUtils.getUser();
        SysDefectInfoEntity defectInfo = new SysDefectInfoEntity();
        defectInfo.setTenantId(user.getTenantId());
        QueryWrapper<SysDefectInfoEntity> wrapper = Wrappers.query(defectInfo);
        if(null !=defectName){
            wrapper.like("defect_code",defectName).or().like("defect_name",defectName);
        }
        return  sysDefectInfoService.list(wrapper);
    }

    /**
     * 修改不良代码
     * @param sysDefectInfo 不良代码
     * @return R
     */
    @Operation(summary = "修改不良代码" , description = "修改不良代码" )
    @SysLog("修改不良代码" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDefectInfo_edit')" )
    public R updateById(@RequestBody SysDefectInfoEntity sysDefectInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysDefectInfo.setUpdateTime(LocalDateTime.now());
		sysDefectInfo.setUpdateBy(user.getUsername());
        return R.ok(sysDefectInfoService.updateById(sysDefectInfo));
    }

	@Inner(value = false)
	@PostMapping("/getDedectInfoByCode")
	public R getDedectInfoByCode(@RequestBody SysDefectInfoEntity sysDefectInfo) {
		//PopularUser user = SecurityUtils.getUser();
		LambdaQueryWrapper<SysDefectInfoEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.eq(StrUtil.isNotBlank(sysDefectInfo.getDefectCode()),SysDefectInfoEntity::getDefectCode,sysDefectInfo.getDefectCode());
		return R.ok(sysDefectInfoService.list(wrapper));
	}

    /**
     * 通过id删除不良代码
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除不良代码" , description = "通过id删除不良代码" )
    @SysLog("通过id删除不良代码" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDefectInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysDefectInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }

    /**
     * 导出excel 表格
     * @param sysDefectInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysDefectInfo_export')" )
    public List<SysDefectInfoEntity> export(SysDefectInfoEntity sysDefectInfo) {
        return sysDefectInfoService.list(Wrappers.query(sysDefectInfo));
    }
}