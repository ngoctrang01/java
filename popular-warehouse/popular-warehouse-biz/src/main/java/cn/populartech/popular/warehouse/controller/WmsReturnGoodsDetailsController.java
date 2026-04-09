package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsEntity;
import cn.populartech.popular.warehouse.service.WmsReturnGoodsDetailsService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 退货详情表
 *
 * @author pig
 * @date 2023-10-04 20:18:36
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsReturnGoodsDetails" )
@Tag(description = "wmsReturnGoodsDetails" , name = "退货详情表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsReturnGoodsDetailsController {

    private final  WmsReturnGoodsDetailsService wmsReturnGoodsDetailsService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsReturnGoodsDetails 退货详情表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R getWmsReturnGoodsDetailsPage(@ParameterObject Page page,@ParameterObject WmsReturnGoodsDetailsDto wmsReturnGoodsDetails) {
        LambdaQueryWrapper<WmsReturnGoodsDetailsEntity> wrapper = Wrappers.lambdaQuery();
		//wrapper.eq(StrUtil.isNotBlank(wmsReturnGoodsDetails.getReturnId()),WmsReturnGoodsDetailsEntity::getReturnId,wmsReturnGoodsDetails.getReturnId());
        return R.ok(wmsReturnGoodsDetailsService.getAllReturnGoodsDetails(page, wmsReturnGoodsDetails));
    }


    /**
     * 通过id查询退货详情表
     * @param detailsId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{detailsId}" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R getById(@PathVariable("detailsId" ) Integer detailsId) {
        return R.ok(wmsReturnGoodsDetailsService.getById(detailsId));
    }

    /**
     * 新增退货详情表
     * @param wmsReturnGoodsDetails 退货详情表
     * @return R
     */
    @Operation(summary = "新增退货详情表" , description = "新增退货详情表" )
    @SysLog("新增退货详情表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R save(@RequestBody WmsReturnGoodsDetailsEntity wmsReturnGoodsDetails) {
		PopularUser user = SecurityUtils.getUser();
		wmsReturnGoodsDetails.setTenantId(Long.valueOf(user.getTenantId().intValue()));
		Map queryMap = new HashMap();
		queryMap.put("return_id",wmsReturnGoodsDetails.getReturnId());
		queryMap.put("part_id",wmsReturnGoodsDetails.getPartId());
		List<WmsReturnGoodsDetailsEntity> list = wmsReturnGoodsDetailsService.getBaseMapper().selectByMap(queryMap);
		if(null !=list && list.size()>0){
			return R.failed("已添加料号！");
		}
        return R.ok(wmsReturnGoodsDetailsService.save(wmsReturnGoodsDetails));
    }

    /**
     * 修改退货详情表
     * @param wmsReturnGoodsDetails 退货详情表
     * @return R
     */
    @Operation(summary = "修改退货详情表" , description = "修改退货详情表" )
    @SysLog("修改退货详情表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R updateById(@RequestBody WmsReturnGoodsDetailsEntity wmsReturnGoodsDetails) {
        return R.ok(wmsReturnGoodsDetailsService.updateById(wmsReturnGoodsDetails));
    }

    /**
     * 通过id删除退货详情表
     * @param ids detailsId列表
     * @return R
     */
    @Operation(summary = "通过id删除退货详情表" , description = "通过id删除退货详情表" )
    @SysLog("通过id删除退货详情表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsReturnGoodsDetailsService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsReturnGoodsDetails 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public List<WmsReturnGoodsDetailsEntity> export(WmsReturnGoodsDetailsEntity wmsReturnGoodsDetails) {
        return wmsReturnGoodsDetailsService.list(Wrappers.query(wmsReturnGoodsDetails));
    }
}