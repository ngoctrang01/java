package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.SysBarcodeSqlDto;
import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import cn.populartech.popular.mom.service.SysBarcodeSqlService;
import cn.populartech.popular.mom.service.SysPrintService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 条码数据源
 *
 * @author pig
 * @date 2024-02-23 10:17:07
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysBarcodeSql" )
@Tag(description = "sysBarcodeSql" , name = "条码数据源管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysBarcodeSqlController {

    private final SysBarcodeSqlService sysBarcodeSqlService;
	private final SysPrintService sysPrintService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysBarcodeSql 条码数据源
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_view')" )
    public R getSysBarcodeSqlPage(@ParameterObject Page page,@ParameterObject SysBarcodeSqlEntity sysBarcodeSql) {
        //LambdaQueryWrapper<SysBarcodeSqlEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(sysBarcodeSqlService.getAllSysBarcodeSql(page, sysBarcodeSql));
    }


    /**
     * 通过id查询条码数据源
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_view')" )
    public R getById(@PathVariable("id" ) Long id) {
        return R.ok(sysBarcodeSqlService.getById(id));
    }

    /**
     * 新增条码数据源
     * @param sysBarcodeSql 条码数据源
     * @return R
     */
    @Operation(summary = "新增条码数据源" , description = "新增条码数据源" )
    @SysLog("新增条码数据源" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_add')" )
    public R save(@RequestBody SysBarcodeSqlEntity sysBarcodeSql) {
		PopularUser user = SecurityUtils.getUser();
		sysBarcodeSql.setTenantId(user.getTenantId());
        return R.ok(sysBarcodeSqlService.save(sysBarcodeSql));
    }

    /**
     * 修改条码数据源
     * @param sysBarcodeSql 条码数据源
     * @return R
     */
    @Operation(summary = "修改条码数据源" , description = "修改条码数据源" )
    @SysLog("修改条码数据源" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_edit')" )
    public R updateById(@RequestBody SysBarcodeSqlEntity sysBarcodeSql) {
        return R.ok(sysBarcodeSqlService.updateById(sysBarcodeSql));
    }

    /**
     * 通过id删除条码数据源
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除条码数据源" , description = "通过id删除条码数据源" )
    @SysLog("通过id删除条码数据源" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(sysBarcodeSqlService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysBarcodeSql 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_export')" )
    public List<SysBarcodeSqlEntity> export(SysBarcodeSqlEntity sysBarcodeSql) {
        return sysBarcodeSqlService.list(Wrappers.query(sysBarcodeSql));
    }

	@GetMapping("/getBarCodeByType")
	public R getBarCodeByType(@RequestParam("typeId") int  typeId){
		PopularUser user = SecurityUtils.getUser();
		SysBarcodeSqlEntity where = new SysBarcodeSqlEntity();
		if (typeId != 0){
			where.setBarcodeType(typeId);
		}
		where.setDelFlag("0");
		where.setTenantId(user.getTenantId());
		List<SysBarcodeSqlEntity> list = sysBarcodeSqlService.getListByType(where);
		if (null != list && list.size() > 0){
			List<SysBarcodeSqlDto> dtos = new ArrayList<>();
			for (int i = 0; i < list.size(); i++) {
				SysBarcodeSqlDto dto = new SysBarcodeSqlDto();
				BeanUtils.copyProperties(list.get(i), dto);
				StringBuffer sb = new StringBuffer();
				String sql = dto.getSqlScript();
				if(StringUtils.isEmpty(sql)){
					continue;
				}

				if (sql.endsWith(";")){
					sql = sql.substring(0, sql.length() - 1);
				}
				if(sql.indexOf("&")>1){
					String[] arr =	sql.split("&");
					sql=arr[0];
				}
				sb.append("select * from (").append(sql).append(") as tata ").append(" LIMIT 1");
				List<String> field = new ArrayList<>();
				try {
					List<Map> fieldList = sysPrintService.doSql(sb.toString());
					if (null != fieldList && fieldList.size() > 0){
						for(Object key : fieldList.get(0).keySet()){
							field.add((String)key);
						}
						dto.setFieldList(field);
					}
				} catch (Exception e){
					String str = "数据源配置有误，请检查："+e.getMessage();
					field.add(str);
				}
				dtos.add(dto);
			}
			return R.ok(dtos);
		}
		return R.ok(list);
	}
}