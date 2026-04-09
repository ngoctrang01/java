package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysMacVo;
import cn.populartech.popular.mom.dto.SysMacInfoDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysMacInfoEntity;
import cn.populartech.popular.mom.service.SysMacInfoService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * mac地址维护
 *
 * @author jiangchao
 * @date 2025-07-28 15:26:41
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysMacInfo" )
@Tag(description = "sysMacInfo" , name = "mac地址维护管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysMacInfoController {

    private final  SysMacInfoService sysMacInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysMacInfo mac地址维护
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysMacInfo_view')" )
    public R getSysMacInfoPage(@ParameterObject Page page,@ParameterObject SysMacInfoDto sysMacInfo) {

        return sysMacInfoService.getSysMacInfoPage(page, sysMacInfo);
    }


	@GetMapping("/getSysMacInfoByUserFlag" )
	public R getSysMacInfoByUserFlag(@ParameterObject Page page,@ParameterObject SysMacInfoEntity sysMacInfo) {
		LambdaQueryWrapper<SysMacInfoEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.like(StrUtil.isNotBlank(sysMacInfo.getUseFlag()),SysMacInfoEntity::getUseFlag,sysMacInfo.getUseFlag());
		return R.ok(sysMacInfoService.page(page, wrapper));
	}


    /**
     * 通过id查询mac地址维护
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysMacInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysMacInfoService.getById(id));
    }

    /**
     * 新增mac地址维护
     * @param sysMacInfo mac地址维护
     * @return R
     */
    @Operation(summary = "新增mac地址维护" , description = "新增mac地址维护" )
    @SysLog("新增mac地址维护" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysMacInfo_add')" )
    public R save(@RequestBody SysMacInfoEntity sysMacInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysMacInfo.setCreateTime(LocalDateTime.now());
		sysMacInfo.setCreateUser(user.getId());
		sysMacInfo.setUseFlag("0");
		sysMacInfo.setTenantId(user.getTenantId());
    	return R.ok(sysMacInfoService.save(sysMacInfo));
    }

    /**
     * 修改mac地址维护
     * @param sysMacInfo mac地址维护
     * @return R
     */
    @Operation(summary = "修改mac地址维护" , description = "修改mac地址维护" )
    @SysLog("修改mac地址维护" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysMacInfo_edit')" )
    public R updateById(@RequestBody SysMacInfoEntity sysMacInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysMacInfo.setUpdateUser(user.getId());
		sysMacInfo.setUpdateTime(LocalDateTime.now());
        return R.ok(sysMacInfoService.updateById(sysMacInfo));
    }

    /**
     * 通过id删除mac地址维护
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除mac地址维护" , description = "通过id删除mac地址维护" )
    @SysLog("通过id删除mac地址维护" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysMacInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysMacInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


	@PostMapping("/import")
	@PreAuthorize("@pms.hasPermission('mom_sysMacInfo_import')")
	public R importPart(@RequestExcel List<SysMacVo> excelVOList, BindingResult bindingResult
            ,@RequestParam("customerId")int customerId) {
		return sysMacInfoService.importPart(excelVOList, bindingResult,customerId);
	}

}