package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysRuleGroup;
import cn.populartech.popular.mom.entity.SysTemplateGroupEntity;
import cn.populartech.popular.mom.service.SysTemplateGroupService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import org.apache.commons.compress.harmony.pack200.PackingOptions;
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
 * ${tableComment}
 *
 * @author pig
 * @date 2024-02-23 16:01:07
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysTemplateGroup" )
@Tag(description = "sysTemplateGroup" , name = "${tableComment}管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysTemplateGroupController {

    private final SysTemplateGroupService sysTemplateGroupService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysTemplateGroup ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_view')" )
    public R getSysTemplateGroupPage(@ParameterObject Page page,@ParameterObject SysTemplateGroupEntity sysTemplateGroup) {
        LambdaQueryWrapper<SysTemplateGroupEntity> wrapper = Wrappers.lambdaQuery();
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,SysTemplateGroupEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(SysTemplateGroupEntity::getCreateTime);
        return R.ok(sysTemplateGroupService.page(page, wrapper));
    }


    /**
     * 通过id查询${tableComment}
     * @param groupId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{groupId}" )
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_view')" )
    public R getById(@PathVariable("groupId" ) Integer groupId) {
        return R.ok(sysTemplateGroupService.getById(groupId));
    }

    /**
     * 新增${tableComment}
     * @param sysTemplateGroup ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_add')" )
    public R save(@RequestBody SysTemplateGroupEntity sysTemplateGroup) {
		PopularUser user = SecurityUtils.getUser();
		sysTemplateGroup.setTenantId(user.getTenantId());
        sysTemplateGroup.setCreateBy(user.getUsername());
        sysTemplateGroup.setCreateTime(LocalDateTime.now());
        return R.ok(sysTemplateGroupService.save(sysTemplateGroup));
    }

    /**
     * 修改${tableComment}
     * @param sysTemplateGroup ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_edit')" )
    public R updateById(@RequestBody SysTemplateGroupEntity sysTemplateGroup) {
        PopularUser user = SecurityUtils.getUser();
        sysTemplateGroup.setUpdateBy(user.getUsername());
        sysTemplateGroup.setUpdateTime(LocalDateTime.now());
        return R.ok(sysTemplateGroupService.updateById(sysTemplateGroup));
    }

    /**
     * 通过id删除${tableComment}
     * @param ids groupId列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysTemplateGroupService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysTemplateGroup 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_export')" )
    public List<SysTemplateGroupEntity> export(SysTemplateGroupEntity sysTemplateGroup) {
        return sysTemplateGroupService.list(Wrappers.query(sysTemplateGroup));
    }

	@GetMapping("/getTemplateList")
	public List getTemplateList(@RequestParam("groupId") Object groupId) {
		PopularUser user = SecurityUtils.getUser();
		SysTemplateGroupEntity sysRuleGroup = new SysTemplateGroupEntity();
		sysRuleGroup.setEnabled("Y");
		sysRuleGroup.setTenantId(user.getTenantId());
		QueryWrapper<SysTemplateGroupEntity> wrapper = Wrappers.query(sysRuleGroup);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		//if(null != groupId){
		//	wrapper.like("group_name",groupId).or().eq("group_id",groupId);
		//}
		list.addAll(sysTemplateGroupService.listMaps(wrapper));
		return list;
	}
}