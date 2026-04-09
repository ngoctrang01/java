package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysSopFileEntity;
import cn.populartech.popular.mom.service.SysSopFileService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-11 15:50:32
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysSopFile" )
@Tag(description = "sysSopFile" , name = "${tableComment}管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysSopFileController {

    private final  SysSopFileService sysSopFileService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysSopFile ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysSopFile_view')" )
    public R getSysSopFilePage(@ParameterObject Page page,@ParameterObject SysSopFileEntity sysSopFile) {
//        LambdaQueryWrapper<SysSopFileEntity> wrapper = Wrappers.lambdaQuery();
//		wrapper.like(StrUtil.isNotBlank(sysSopFile.getFileName()),SysSopFileEntity::getFileName,sysSopFile.getFileName());
//		wrapper.eq(StrUtil.isNotBlank(sysSopFile.getEnabled()),SysSopFileEntity::getEnabled,sysSopFile.getEnabled());
        return R.ok(sysSopFileService.getSysSopFilePage(page, sysSopFile));
    }


    /**
     * 通过id查询${tableComment}
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysSopFile_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysSopFileService.getById(id));
    }

    /**
     * 新增${tableComment}
     * @param sysSopFile ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysSopFile_add')" )
    public R save(@RequestBody SysSopFileEntity sysSopFile) {
        return R.ok(sysSopFileService.save(sysSopFile));
    }


	@PostMapping(value = "/upload")
	//@Inner(value = false)
	public R upload(@RequestPart("file") MultipartFile file,SysSopFileEntity sysSopFile) {
		return sysSopFileService.uploadFile(file,sysSopFile);
	}

	/**
     * 修改${tableComment}
     * @param sysSopFile ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysSopFile_edit')" )
    public R updateById(@RequestBody SysSopFileEntity sysSopFile) {
        return R.ok(sysSopFileService.updateById(sysSopFile));
    }

    /**
     * 通过id删除${tableComment}
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysSopFile_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysSopFileService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysSopFile 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysSopFile_export')" )
    public List<SysSopFileEntity> export(SysSopFileEntity sysSopFile) {
        return sysSopFileService.list(Wrappers.query(sysSopFile));
    }

	@GetMapping("/getSopFileList")
	public List getSopFileList(@RequestParam("fileId") Object fileId) {
		PopularUser user = SecurityUtils.getUser();
		SysSopFileEntity fileEntity = new SysSopFileEntity();
		fileEntity.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysSopFileEntity> wrapper = Wrappers.query(fileEntity);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != fileId){
			wrapper.like("file_name",fileId).or().eq("id",fileId);
		}
		list.addAll(sysSopFileService.listMaps(wrapper));
		return list;
	}
}