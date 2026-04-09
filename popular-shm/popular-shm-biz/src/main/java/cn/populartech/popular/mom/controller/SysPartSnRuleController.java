package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysPartSnRuleEntity;
import cn.populartech.popular.mom.service.SysPartSnRuleService;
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

/**
 * 条码特征码规则配置
 *
 * @author popular
 * @date 2025-06-14 16:34:58
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartSnRule" )
@Tag(description = "sysPartSnRule" , name = "条码特征码规则配置管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartSnRuleController {

    private final  SysPartSnRuleService sysPartSnRuleService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPartSnRule 条码特征码规则配置
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartSnRule_view')" )
    public R getSysPartSnRulePage(@ParameterObject Page page,@ParameterObject SysPartSnRuleEntity sysPartSnRule) {
        return R.ok(sysPartSnRuleService.getSysPartSnRulePage(page, sysPartSnRule));
    }


    /**
     * 通过id查询条码特征码规则配置
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartSnRule_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysPartSnRuleService.getById(id));
    }

    /**
     * 新增条码特征码规则配置
     * @param sysPartSnRule 条码特征码规则配置
     * @return R
     */
    @Operation(summary = "新增条码特征码规则配置" , description = "新增条码特征码规则配置" )
    @SysLog("新增条码特征码规则配置" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartSnRule_add')" )
    public R save(@RequestBody SysPartSnRuleEntity sysPartSnRule) {
		PopularUser user = SecurityUtils.getUser();
		sysPartSnRule.setCreateTime(LocalDateTime.now());
		sysPartSnRule.setCreateUserid(user.getId());
		sysPartSnRule.setTenantId(user.getTenantId().intValue());
		LambdaQueryWrapper<SysPartSnRuleEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.eq(null !=sysPartSnRule.getPartId(),SysPartSnRuleEntity::getPartId,sysPartSnRule.getPartId());
		wrapper.eq(null !=sysPartSnRule.getParentPartId(),SysPartSnRuleEntity::getParentPartId,sysPartSnRule.getParentPartId());
		List list = sysPartSnRuleService.listMaps(wrapper);
		if(list !=null &&list.size()>0){
			return  R.failed("物料已编写规则，请勿重复操作！");
		}
        return R.ok(sysPartSnRuleService.save(sysPartSnRule));
    }

    /**
     * 修改条码特征码规则配置
     * @param sysPartSnRule 条码特征码规则配置
     * @return R
     */
    @Operation(summary = "修改条码特征码规则配置" , description = "修改条码特征码规则配置" )
    @SysLog("修改条码特征码规则配置" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartSnRule_edit')" )
    public R updateById(@RequestBody SysPartSnRuleEntity sysPartSnRule) {
		PopularUser user = SecurityUtils.getUser();
		sysPartSnRule.setUpdateTime(LocalDateTime.now());
		sysPartSnRule.setUpdateUserid(user.getId());
        return R.ok(sysPartSnRuleService.updateById(sysPartSnRule));
    }

    /**
     * 通过id删除条码特征码规则配置
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除条码特征码规则配置" , description = "通过id删除条码特征码规则配置" )
    @SysLog("通过id删除条码特征码规则配置" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartSnRule_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPartSnRuleService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysPartSnRule 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysPartSnRule_export')" )
    public List<SysPartSnRuleEntity> export(SysPartSnRuleEntity sysPartSnRule) {
        return sysPartSnRuleService.list(Wrappers.query(sysPartSnRule));
    }
}