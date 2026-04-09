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
import cn.populartech.popular.mom.entity.SysMacRuleEntity;
import cn.populartech.popular.mom.service.SysMacRuleService;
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
 * mac导入规则
 *
 * @author popular
 * @date 2025-10-14 15:15:20
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysMacRule" )
@Tag(description = "sysMacRule" , name = "mac导入规则管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysMacRuleController {

    private final  SysMacRuleService sysMacRuleService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysMacRule mac导入规则
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysMacRule_view')" )
    public R getSysMacRulePage(@ParameterObject Page page,@ParameterObject SysMacRuleEntity sysMacRule) {
//        LambdaQueryWrapper<SysMacRuleEntity> wrapper = Wrappers.lambdaQuery();
//		wrapper.eq(null !=sysMacRule.getCustmoerId(),SysMacRuleEntity::getCustmoerId,sysMacRule.getCustmoerId());
//		wrapper.eq(StrUtil.isNotBlank(sysMacRule.getType()),SysMacRuleEntity::getType,sysMacRule.getType());
        return sysMacRuleService.getSysMacRulePage(page, sysMacRule);
    }


    /**
     * 通过id查询mac导入规则
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysMacRule_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysMacRuleService.getById(id));
    }

    /**
     * 新增mac导入规则
     * @param sysMacRule mac导入规则
     * @return R
     */
    @Operation(summary = "新增mac导入规则" , description = "新增mac导入规则" )
    @SysLog("新增mac导入规则" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysMacRule_add')" )
    public R save(@RequestBody SysMacRuleEntity sysMacRule) {
        PopularUser user = SecurityUtils.getUser();
        sysMacRule.setCreateTime(LocalDateTime.now());
        sysMacRule.setCreateUserid(user.getId());
        sysMacRule.setTenantId(user.getTenantId());
        return R.ok(sysMacRuleService.save(sysMacRule));
    }

    /**
     * 修改mac导入规则
     * @param sysMacRule mac导入规则
     * @return R
     */
    @Operation(summary = "修改mac导入规则" , description = "修改mac导入规则" )
    @SysLog("修改mac导入规则" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysMacRule_edit')" )
    public R updateById(@RequestBody SysMacRuleEntity sysMacRule) {
        PopularUser user = SecurityUtils.getUser();
        sysMacRule.setUpdateTime(LocalDateTime.now());
        sysMacRule.setUpdateUserid(user.getId());
        return R.ok(sysMacRuleService.updateById(sysMacRule));
    }

    /**
     * 通过id删除mac导入规则
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除mac导入规则" , description = "通过id删除mac导入规则" )
    @SysLog("通过id删除mac导入规则" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysMacRule_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysMacRuleService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysMacRule 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysMacRule_export')" )
    public List<SysMacRuleEntity> export(SysMacRuleEntity sysMacRule) {
        return sysMacRuleService.list(Wrappers.query(sysMacRule));
    }
}