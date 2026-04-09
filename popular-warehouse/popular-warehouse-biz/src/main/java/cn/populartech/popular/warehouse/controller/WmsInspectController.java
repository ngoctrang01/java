package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.WmsInspectRelMapper;
import cn.populartech.popular.warehouse.mapper.WmsRecheckHtMapper;
import cn.populartech.popular.warehouse.mapper.WmsStockMapper;
import cn.populartech.popular.warehouse.service.WmsInspectService;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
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

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 检验执行表
 *
 * @author pig
 * @date 2023-09-27 20:51:25
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsInspect" )
@Tag(description = "wmsInspect" , name = "检验执行表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsInspectController {

    private final WmsInspectService wmsInspectService;

	@Autowired
	private final WmsStockMapper stockMapper;

	@Autowired
	private final WmsStockServiceImpl stockServiceImpl;

	@Autowired
	private final WmsInspectRelMapper relMapper;

	@Autowired
	private WmsRecheckHtMapper wmsRecheckHtMapper;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsInspect 检验执行表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R getWmsInspectPage(@ParameterObject Page page,@ParameterObject WmsInspectDto wmsInspect) {
        return R.ok(wmsInspectService.getAllWmsInspect(page, wmsInspect));
    }


    /**
     * 通过id查询检验执行表
     * @param inspectId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{inspectId}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R getById(@PathVariable("inspectId" ) Integer inspectId) {
        return R.ok(wmsInspectService.getById(inspectId));
    }

    /**
     * 新增检验执行表
     * @param wmsInspect 检验执行表
     * @return R
     */
    @Operation(summary = "新增检验执行表" , description = "新增检验执行表" )
    @SysLog("新增检验执行表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R save(@RequestBody WmsInspectEntity wmsInspect) {
        return R.ok(wmsInspectService.save(wmsInspect));
    }

    /**
     * 修改检验执行表
     * @param wmsInspect 检验执行表
     * @return R
     */
    @Operation(summary = "修改检验执行表" , description = "修改检验执行表" )
    @SysLog("修改检验执行表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_view')" )
    public R updateById(@RequestBody WmsInspectEntity wmsInspect) {
		//wmsInspect.setStatus(2);
		//if (wmsInspect.getIsQualify() == 0) {
		//	JSONObject jsonParam = new JSONObject();
		//	jsonParam.put("inspectId", wmsInspect.getInspectId());
		//	jsonParam.put("result", 1);.+

		//	stockServiceImpl.submitStockInfo(jsonParam);
		//}
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String formattedDate = currentDate.format(formatter);
		if (2==wmsInspect.getReCheck()){
			wmsInspect.setStatus(3);
			WmsInspectRelEntity where = new WmsInspectRelEntity();
			where.setInspectId(wmsInspect.getInspectId());

			if (wmsInspect.getIsQualify() == 0){
				//stock.setProduceDate(formattedDate);
				Map paramMap = new HashMap();
				paramMap.put("lockStatus","");
				paramMap.put("produceDate",formattedDate);
				paramMap.put("sysLotNo",wmsInspect.getInspectCode());
				paramMap.put("level",wmsInspect.getLevel());
				paramMap.put("status",1);
				stockMapper.updateStockList(paramMap);
			} else {

			}
//			QueryWrapper<WmsInspectRelEntity> wrapper = Wrappers.query(where);
//			List<WmsInspectRelEntity> list = relMapper.selectList(wrapper);
//			if (null != list && list.size() > 0){
//				for (WmsInspectRelEntity e : list) {
//					WmsRecheckHtEntity reHtWhere = wmsRecheckHtMapper.selectById(e.getStockId());
//					WmsStockEntity stock = new WmsStockEntity();
//					stock.setLockStatus("");
//					stock.setStatus(1);
//					if (wmsInspect.getIsQualify() == 0){
//						stock.setProduceDate(formattedDate);
//					} else {
//
//					}
//					stock.setLevel(wmsInspect.getLevel());
//					WmsStockEntity stockWhere =  new WmsStockEntity();
//					stockWhere.setReelNo(reHtWhere.getReelNo());
//					QueryWrapper<WmsStockEntity> whereQuery = Wrappers.query(stockWhere);
//					stockMapper.update(stock, whereQuery);
//
//					reHtWhere.setStatus(1);
//					wmsRecheckHtMapper.updateById(reHtWhere);
//				}
//			}
		} else if ("3".equals(wmsInspect.getReCheck())){
			wmsInspect.setStatus(3);
			WmsStockEntity where = new WmsStockEntity();
			where.setPartId(Integer.valueOf(wmsInspect.getPartId()));
			where.setStatus(1);
			QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(where);
			WmsStockEntity entity = new WmsStockEntity();
			entity.setLockStatus("");
			entity.setStatus(1);
			if (wmsInspect.getIsQualify() == 0){

				entity.setProduceDate(formattedDate);
			} else {

			}
			entity.setLevel(wmsInspect.getLevel());
			stockMapper.update(entity, queryWrapper);
		} else {
			if (wmsInspect.getIsQualify() == 0){
				JSONObject object =new JSONObject();
				object.put("inspectId", wmsInspect.getInspectId());
				object.put("result", 1);
				object.put("level", wmsInspect.getLevel());
				stockServiceImpl.submitStockInfo(object);
			} else {
				JSONObject object =new JSONObject();
				object.put("inspectId", wmsInspect.getInspectId());
				if ("1".equals(wmsInspect.getSuggest())){
					object.put("result", 1);
				} else {
					object.put("result", 0);
				}
				object.put("buLiang", "OQ01");
				stockServiceImpl.submitStockInfo(object);
				wmsInspect.setStatus(2);
			}
		}

        return R.ok(wmsInspectService.updateById(wmsInspect));
    }

    /**
     * 通过id删除检验执行表
     * @param ids inspectId列表
     * @return R
     */
    @Operation(summary = "通过id删除检验执行表" , description = "通过id删除检验执行表" )
    @SysLog("通过id删除检验执行表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsInspectService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsInspect 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_wmsInspect_export')" )
    public List<WmsInspectEntity> export(WmsInspectEntity wmsInspect) {
        return wmsInspectService.list(Wrappers.query(wmsInspect));
    }

	/**
	 * 获取待执行任务
	 * @return
	 */
	@PostMapping("/getUncheckedCount" )
	public R getUncheckedCount() {
		PopularUser user = SecurityUtils.getUser();
		return R.ok(wmsInspectService.getUncheckedCount(user.getTenantId().intValue()));
	}

	@PostMapping("/submitStockInfo" )
	public R submitStockInfo(@RequestBody JSONObject object) {
		stockServiceImpl.submitStockInfo(object);
		return R.ok();
	}
}