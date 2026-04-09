package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.service.SysBarcodeSqlService;
import cn.populartech.popular.mom.service.SysPrintService;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.gson.JsonArray;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 条码数据源
 *
 * @author pig
 * @date 2024-02-23 10:17:07
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/print")
@Tag(description = "print", name = "取号管理")
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPrintController {

	private final SysPrintService sysPrintService;
	private final SysPartMapper sysPartMapper;
	private final SysRuleGroupParamMapper ruleGroupParamMapper;
	private final SysTemplateGroupParamMapper templateGroupParamMapper;
	private final SysRuleTypeMapper ruleTypeMapper;
	private final SysTemplateDetailMapper templateDetailMapper;
	private final SysBarcodeSqlMapper barcodeSqlMapper;
	private final SysRuleParamMapper ruleParamMapper;

	private final SequenceMapper sequenceMapper;

	private static Logger logger = LoggerFactory.getLogger(SysPrintController.class);

	@Autowired
	private GWoBaseMapper gWoBaseMapper;
	@Autowired
	private GMaterialMapper gMaterialMapper;

	/**
	 * 分页查询
	 *
	 * @param page          分页对象
	 * @param sysBarcodeSql 条码数据源
	 * @return
	 */
	@GetMapping("/page")
	@PreAuthorize("@pms.hasPermission('popular_sysBarcodeSql_view')")
	public R getSysPrintPage(@ParameterObject Page page, @ParameterObject SysPrintEntity sysBarcodeSql) {
		//LambdaQueryWrapper<SysBarcodeSqlEntity> wrapper = Wrappers.lambdaQuery();
		return R.ok(sysPrintService.getSysPrintPage(page, sysBarcodeSql));
	}

	@Operation(summary = "根据料号或者料号id获取料号列表")
	@GetMapping("/getTypeList")
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getPartList() {
		PopularUser user = SecurityUtils.getUser();
		SysRuleType where = new SysRuleType();
		where.setTenantId(user.getTenantId());
		QueryWrapper<SysRuleType> queryWrapper = Wrappers.query(where);
		List<SysRuleType> list = ruleTypeMapper.selectList(queryWrapper);
		return list;
	}

	@PostMapping("/getBatchNoByPartId")
	public R getBatchNoByPartId(@RequestBody JSONObject object) {
		logger.info("getBatchNoByPartId:" + object.toJSONString());
		String partId = object.getString("partId");
		int size = object.getInteger("pageSize");
		int current = object.getInteger("current");
		String queryLotNo = object.getString("queryLotNo");
		String queryData = object.getString("queryData");
		Map paramMap = new HashMap();
		paramMap.put("partId", partId);
		paramMap.put("start", (current - 1) * size);
		paramMap.put("lotNo", queryLotNo);
		paramMap.put("data", queryData);
		paramMap.put("size", size);
		List<Map> list = ruleTypeMapper.getBatchNoByPartId(paramMap);
		int count = ruleTypeMapper.getBatchCount(paramMap);
		Map returnMap = new HashMap();
		returnMap.put("records", list);
		returnMap.put("total", count);
		return R.ok(returnMap);
	}

	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/getTemplate")
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject getTemplate(@RequestBody JSONObject object) throws Exception {
		logger.info(object.toJSONString());
		JSONObject result = new JSONObject();

		Integer partId = object.getInteger("partId");
		long ruleType = object.getLong("ruleType");

		SysPart sysPart = sysPartMapper.selectById(partId);

		if (null == sysPart) {
			throw new Exception("请检查料号不正确！");
		}
		if (null == sysPart.getTemplateId()) {
			throw new Exception("请检查料号未配置模板组合！");
		}

		SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
		templateWhere.setGroupId(sysPart.getTemplateId());
		templateWhere.setTypeId(ruleType);
		QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
		List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
		if (null == templateList || templateList.size() < 1) {
			throw new Exception("请检查模板组合，未配置对应类型的模板！");
		}

		SysTemplateDetailEntity where = new SysTemplateDetailEntity();
		where.setTemplateId(templateList.get(0).getTempletId());
		QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
		List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);

		if (null == detailEntities || detailEntities.size() < 1) {
			throw new Exception("请检查模板，未保存有对应的模板配置！");
		}

		SysTemplateDetailEntity detailEntity = detailEntities.get(0);
		result.put("template", detailEntity.getJsonString());

		return result;
	}

	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/printList")
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject printList(@RequestBody JSONObject object) throws Exception {
		logger.info(object.toJSONString());
		JSONObject result = new JSONObject();

		Integer partId = object.getInteger("partId");
		long ruleType = object.getLong("ruleType");
		Integer startNum = object.getInteger("startNum");
		Integer printNum = object.getInteger("printNum");
		if (null == printNum || printNum == 0) {
			printNum = 1;
		}
		if (null == startNum || startNum == 0) {
			startNum = 1;
		}
		JSONArray otherReplace = object.getJSONArray("otherReplace");

		SysPart sysPart = sysPartMapper.selectById(partId);

		if (null == sysPart) {
			throw new Exception("请检查料号不正确！");
		}
		if (null == sysPart.getRuleId()) {
			throw new Exception("请检查料号未配置规则组合！");
		}
		if (null == sysPart.getTemplateId()) {
			throw new Exception("请检查料号未配置模板组合！");
		}

		SysRuleGroupParam ruleWhere = new SysRuleGroupParam();
		ruleWhere.setGroupId(sysPart.getRuleId());
		ruleWhere.setTypeId(ruleType);
		QueryWrapper<SysRuleGroupParam> ruleWrapper = Wrappers.query(ruleWhere);
		List<SysRuleGroupParam> ruleList = ruleGroupParamMapper.selectList(ruleWrapper);
		if (null == ruleList || ruleList.size() < 1) {
			throw new Exception("请检查规则组合，未配置对应类型的规则！");
		}
		SysRuleParam ruleParam = new SysRuleParam();
		ruleParam.setRuleId(ruleList.get(0).getRuleId());
		QueryWrapper<SysRuleParam> ruleParamQueryWrapper = Wrappers.query(ruleParam);
		List<SysRuleParam> ruleParamList = ruleParamMapper.selectList(ruleParamQueryWrapper);

		SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
		templateWhere.setGroupId(sysPart.getTemplateId());
		templateWhere.setTypeId(ruleType);
		QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
		List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
		if (null == templateList || templateList.size() < 1) {
			throw new Exception("请检查模板组合，未配置对应类型的模板！");
		}

		SysTemplateDetailEntity where = new SysTemplateDetailEntity();
		where.setTemplateId(templateList.get(0).getTempletId());
		QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
		List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);

		if (null == detailEntities || detailEntities.size() < 1) {
			throw new Exception("请检查模板，未保存有对应的模板配置！");
		}

		SysTemplateDetailEntity detailEntity = detailEntities.get(0);
		result.put("template", detailEntity.getJsonString());

//		if (null == detailEntity.getSqlId()){
//			throw new Exception("请检查模板，未配置对应类型的数据源脚本！");
//		}
		List<Map> sqlDatalist = new ArrayList<>();
		if (null != detailEntity.getSqlId()) {
			SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
			if (sqlEntity != null) {
				StringBuffer sb = new StringBuffer();
				String sql = sqlEntity.getSqlScript();
				if (StringUtils.isNotEmpty(sql)) {
					if (sql.endsWith(";")) {
						sql = sql.substring(0, sql.length() - 1);
					}
					sb.append("select * from (").append(sql).append(") as tata ").append(" LIMIT  0,").append(printNum);

					sqlDatalist = sysPrintService.doSql(sb.toString());

				}

			}
		}


		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		JSONObject jsonObject = JSONObject.parseObject(detailEntity.getJsonString());

		if (sqlDatalist != null && sqlDatalist.size() > 0 && printNum > sqlDatalist.size()) {
			throw new Exception("输入取号数量[" + printNum + "]大于数据源查询数量[" + sqlDatalist.size() + "]，请检查！");
		}

		JSONArray array = new JSONArray();
		if (null != printNum && printNum > 0) {
			for (int i = 0; i < printNum; i++) {
				int serialNumber = startNum + i;
				String seralStr = "";
				if (serialNumber < 10) {
					seralStr = "00" + serialNumber;
				} else if (serialNumber >= 10 && serialNumber < 100) {
					seralStr = "0" + serialNumber;
				} else {
					seralStr = serialNumber + "";
				}
				JSONObject jsonObject1 = JSONObject.parseObject(detailEntity.getJsonString());
				String str = jsonObject1.getJSONArray("panels").getString(0);
				if (sqlDatalist != null && sqlDatalist.size() > 0) {
					//替换sql
					Map map = sqlDatalist.get(i);
					for (Object key : map.keySet()) {
						String val = "";
						if (null != map.get(key)) {
							if (map.get(key) instanceof java.lang.Integer) {
								val = (Integer) map.get(key) + "";
							} else if (map.get(key) instanceof java.util.Date) {
								val = sdf.format((Date) map.get(key));
							} else if (map.get(key) instanceof java.time.LocalDateTime) {
								DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
								LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
								DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
								val = localDateTime.format(fmt);
							} else if (map.get(key) instanceof java.lang.Long) {
								val = ((Long) map.get(key)).toString();
							} else {
								val = (String) map.get(key);
							}
						}
						str = str.replaceAll("#\\{" + key + "\\}", val);
					}
				}

				//替换表单传值
				if (null != otherReplace && otherReplace.size() > 0) {
					for (int k = 0; k < otherReplace.size(); k++) {
						String key = otherReplace.getJSONObject(k).getString("key");
						String value = otherReplace.getJSONObject(k).getString("value");
						str = str.replaceAll("#\\{" + key + "\\}", value);
					}
				}

				String reCode = sysPrintService.createSequence(ruleParamList, ruleList);
				str = str.replaceAll("自定义文本", "");
				str = str.replaceAll("文本", "");

				//---替换序列
				str = str.replaceAll("#\\{sequence\\}", reCode);
				//str = str.replaceAll("#\\{serialNumber\\}", seralStr);
				array.add(JSONObject.parseObject(str));
				//replaceJsonList.add();
			}
		}
		jsonObject.put("panels", array);
		result.put("printJsonList", jsonObject);
		result.put("code", 0);
		return result;
	}


	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/printListByPartId")
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject printListByPartId(@RequestBody JSONObject object) throws Exception {
		logger.info(object.toJSONString());
		JSONObject result = new JSONObject();
		Integer partId = object.getInteger("partId");
		long ruleType = object.getLong("ruleType");
		long templetId =0;
		templetId = object.getIntValue("templetId");

		//JSONArray otherReplace = object.getJSONArray("otherReplace");
		JSONArray reelNoList = object.getJSONArray("reelNoList");

		SysPart sysPart = sysPartMapper.selectById(partId);
		if (null == sysPart) {
			throw new Exception("请检查料号不正确！");
		}

		if(templetId ==0){
			if (null == sysPart.getTemplateId()) {
				throw new Exception("请检查料号未配置模板组合！");
			}

			SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
			templateWhere.setGroupId(sysPart.getTemplateId());
			templateWhere.setTypeId(ruleType);
			QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
			List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
			if (null == templateList || templateList.size() < 1) {
				throw new Exception("请检查模板组合，未配置对应类型的模板！");
			}
			templetId =templateList.get(0).getTempletId();
		}



		SysTemplateDetailEntity where = new SysTemplateDetailEntity();
		where.setTemplateId(templetId);
		QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
		List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);

		if (null == detailEntities || detailEntities.size() < 1) {
			throw new Exception("请检查模板，未保存有对应的模板配置！");
		}

		SysTemplateDetailEntity detailEntity = detailEntities.get(0);
		result.put("template", detailEntity.getJsonString());
		JSONObject jsonObject = JSONObject.parseObject(detailEntity.getJsonString());
		JSONArray array = new JSONArray();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		List<String> reelList = new ArrayList();
		if (null != reelNoList && reelNoList.size() > 0) {
			for (int i = 0; i < reelNoList.size(); i++) {
				JSONObject jsonObject1 = JSONObject.parseObject(detailEntity.getJsonString());
				String str = jsonObject1.getJSONArray("panels").getString(0);
				JSONObject reelobj = reelNoList.getJSONObject(i);


				String reelNo = reelobj.getString("reel_no");
				String lot = reelobj.getString("lot");
				String partDesc = reelobj.getString("part_desc");
				String reel_qty = String.valueOf(reelobj.get("reel_qty"));
				String part_no = reelobj.getString("part_no");
				String vendor_name = reelobj.getString("vendor_name");
				String vendor_code = reelobj.getString("vendor_code");

				str = str.replaceAll("自定义文本", "");
				str = str.replaceAll("文本", "");
				//---替换序列
				str = str.replaceAll("#\\{REEL_NO\\}", reelNo);
				str = str.replaceAll("#\\{PART_NAME\\}", partDesc);
				str = str.replaceAll("#\\{REEL_QTY\\}", reel_qty);
				str = str.replaceAll("#\\{PART_NO\\}", part_no);
				str = str.replaceAll("#\\{VENDOR_NAME\\}", vendor_name);
				str = str.replaceAll("#\\{VENDOR_CODE\\}", vendor_code);
				str = str.replaceAll("#\\{LOT\\}", lot);
				reelList.add(reelNo);
				List<Map> sqlDatalist = new ArrayList<>();
				if (null != detailEntity.getSqlId()) {
					SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
					if (sqlEntity != null) {
						StringBuffer sb = new StringBuffer();
						String sql = sqlEntity.getSqlScript();
						if (StringUtils.isNotEmpty(sql)) {
							if (sql.endsWith(";")) {
								sql = sql.substring(0, sql.length() - 1);
							}

							sql = sql.replaceAll("#\\{REEL_NO\\}", "'" + reelNo + "'");
							sb.append("select * from (").append(sql).append(") as tata ");
							sqlDatalist = sysPrintService.doSql(sb.toString());

							if (sqlDatalist != null && sqlDatalist.size() > 0) {
								//替换sql
								Map map = sqlDatalist.get(0);
								for (Object key : map.keySet()) {
									String val = "";
									if (null != map.get(key)) {
										if (map.get(key) instanceof java.lang.Integer) {
											val = (Integer) map.get(key) + "";
										} else if (map.get(key) instanceof java.util.Date) {
											val = sdf.format((Date) map.get(key));
										} else if (map.get(key) instanceof java.time.LocalDateTime) {
											DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
											LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
											DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
											val = localDateTime.format(fmt);
										} else if (map.get(key) instanceof java.lang.Long) {
											val = ((Long) map.get(key)).toString();
										} else {
											val = (String) map.get(key);
										}
									}
									str = str.replaceAll("#\\{" + key + "\\}", val);
								}
							}

						}

					}
				}
				array.add(JSONObject.parseObject(str));
			}
		}
		gWoBaseMapper.updateGMaterial(reelList);
		jsonObject.put("panels", array);
		result.put("printJsonList", jsonObject);
		result.put("code", 0);
		return result;
	}

	@PostMapping("/printPackage")
	public JSONObject printPackage(@RequestBody JSONObject object) throws Exception {
		String sn = object.getString("serialnNumber");
		List<Map> statlist = gWoBaseMapper.quertGSnStatusBySN(sn);
		if (null == statlist || statlist.size() == 0) {
			throw new Exception("序列号：" + sn + "不存在！");
		} else {
			object.put("partId", statlist.get(0).get("PART_ID"));
			return printListByPartId(object);
		}
	}


	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/prontListBySn")
	public JSONObject prontListBySn(@RequestBody JSONObject object) throws Exception {
		//获取工单信息
		PopularUser user = SecurityUtils.getUser();
		long ruleType = object.getLong("ruleType");
		JSONArray reelNoList = object.getJSONArray("reelNoList");
		int printNum = object.getIntValue("printNum");
		String workOrder = object.getString("workOrder");
		JSONObject result = new JSONObject();
		Map paramMap = new HashMap();
		paramMap.put("workOrder", workOrder);
		paramMap.put("tenantId", user.getTenantId().intValue());
		paramMap.put("start", 0);
		paramMap.put("end", 10);
		List<Map> baseInfoList = gWoBaseMapper.getGWoBasePage(paramMap);
		if (null != baseInfoList && baseInfoList.size() > 0) {
			object.put("partId", baseInfoList.get(0).get("partId"));
			object.put("ruleId", baseInfoList.get(0).get("groupId"));
			SysPart sysPart = sysPartMapper.selectById((int) baseInfoList.get(0).get("partId"));
			if (null == sysPart) {
				throw new Exception("请检查料号不正确！");
			}

			if (null == sysPart.getTemplateId()) {
				throw new Exception("请检查料号未配置模板组合！");
			}

			if (null == sysPart) {
				throw new Exception("请检查料号不正确！");
			}

			if (null == sysPart.getTemplateId()) {
				throw new Exception("请检查料号未配置模板组合！");
			}
			SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
			templateWhere.setGroupId(sysPart.getTemplateId());
			templateWhere.setTypeId(ruleType);
			QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
			List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
			if (null == templateList || templateList.size() < 1) {
				throw new Exception("请检查模板组合，未配置对应类型的模板！");
			}
			SysTemplateDetailEntity where = new SysTemplateDetailEntity();
			where.setTemplateId(templateList.get(0).getTempletId());
			QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
			List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);
			if (null == detailEntities || detailEntities.size() < 1) {
				throw new Exception("请检查模板，未保存有对应的模板配置！");
			}

			SysTemplateDetailEntity detailEntity = detailEntities.get(0);
			result.put("template", detailEntity.getJsonString());
			JSONObject jsonObject = JSONObject.parseObject(detailEntity.getJsonString());
			JSONArray array = new JSONArray();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			List<String> reelList = new ArrayList();
			List<Map> barcodeList = new ArrayList();
			if (null != reelNoList && reelNoList.size() > 0) {
				for (int i = 0; i < reelNoList.size(); i++) {
					JSONObject jsonObject1 = JSONObject.parseObject(detailEntity.getJsonString());
					String str = jsonObject1.getJSONArray("panels").getString(0);
					JSONObject reelobj = reelNoList.getJSONObject(i);
					String serialnNumber = reelobj.getString("serialnNumber");
					int targetQty = reelobj.getIntValue("targetQty");
					String partNo = String.valueOf(reelobj.get("partNo"));
					String partName = reelobj.getString("partName");
					String partSpec = reelobj.getString("partSpec");
					String routeName = reelobj.getString("routeName");
					str = str.replaceAll("自定义文本", "");
					str = str.replaceAll("文本", "");

					Map barMap = new HashMap();
					barMap.put("barcode", serialnNumber);

					//---替换序列
					str = str.replaceAll("#\\{WORK_ORDER\\}", workOrder);
					str = str.replaceAll("#\\{TARGET_QTY\\}", String.valueOf(targetQty));
					str = str.replaceAll("#\\{PART_NO\\}", partNo);
					str = str.replaceAll("#\\{PART_NAME\\}", partName);
					str = str.replaceAll("#\\{PART_SPEC\\}", partSpec);
					str = str.replaceAll("#\\{ROUTE_NAME\\}", routeName);
					str = str.replaceAll("#\\{SERIAL_NUMBER\\}", serialnNumber);
					reelList.add(serialnNumber);
					List<Map> sqlDatalist = new ArrayList<>();
					if (null != detailEntity.getSqlId()) {
						SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
						if (sqlEntity != null) {
							StringBuffer sb = new StringBuffer();
							String sql = sqlEntity.getSqlScript();
							if (StringUtils.isNotEmpty(sql)) {
								if (sql.endsWith(";")) {
									sql = sql.substring(0, sql.length() - 1);
								}

								sql = sql.replaceAll("#\\{WORK_ORDER\\}", "'" + workOrder + "'");
								sql = sql.replaceAll("#\\{serial_number\\}", "'" + serialnNumber + "'");
								sb.append("select * from (").append(sql).append(") as tata ");
								sqlDatalist = sysPrintService.doSql(sb.toString());

								if (sqlDatalist != null && sqlDatalist.size() > 0) {
									//替换sql
									Map map = sqlDatalist.get(0);
									for (Object key : map.keySet()) {
										String val = "";
										if (null != map.get(key)) {
											if (map.get(key) instanceof java.lang.Integer) {
												val = (Integer) map.get(key) + "";
											} else if (map.get(key) instanceof java.util.Date) {
												val = sdf.format((Date) map.get(key));
											} else if (map.get(key) instanceof java.time.LocalDateTime) {
												DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
												LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
												DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
												val = localDateTime.format(fmt);
											} else if (map.get(key) instanceof java.lang.Long) {
												val = ((Long) map.get(key)).toString();
											} else {
												val = (String) map.get(key);
											}
										}
										str = str.replaceAll("#\\{" + key + "\\}", val);
									}
								}
							}
						}
					}
					for (int k = 0; k < printNum; k++) {
						barcodeList.add(barMap);
						array.add(JSONObject.parseObject(str));
					}
				}
			}
			Map updateMap = new HashMap();
			updateMap.put("workOrder", workOrder);
			updateMap.put("reelList", reelList);
			gWoBaseMapper.updateGSNStatus(updateMap);
			jsonObject.put("panels", array);
			result.put("printJsonList", jsonObject);
			result.put("barcodeList", barcodeList);
			result.put("code", 0);
			return result;
		} else {
			throw new Exception("订单不存在，请检查！");
		}
	}

	@PostMapping("/printPageByWorkOrder")
	public JSONObject printPageByWorkOrder(@RequestBody JSONObject object) throws Exception {
		//获取工单信息
		PopularUser user = SecurityUtils.getUser();
		long ruleType = object.getLong("ruleType");
		String palletNo = object.getString("palletNo");
		String workOrder = object.getString("workOrder");
		long templetId =0;
		templetId = object.getIntValue("templetId");
		JSONObject result = new JSONObject();
		Map paramMap = new HashMap();
		paramMap.put("workOrder", workOrder);
		paramMap.put("tenantId", user.getTenantId().intValue());
		paramMap.put("start", 0);
		paramMap.put("end", 10);
		List<Map> baseInfoList = gWoBaseMapper.getGWoBasePage(paramMap);
		if (null != baseInfoList && baseInfoList.size() > 0) {
			if( templetId ==0){
					object.put("partId", baseInfoList.get(0).get("partId"));
					object.put("ruleId", baseInfoList.get(0).get("groupId"));
					SysPart sysPart = sysPartMapper.selectById((int) baseInfoList.get(0).get("partId"));
					if (null == sysPart) {
						throw new Exception("请检查料号不正确！");
					}

					if (null == sysPart.getTemplateId()) {
						throw new Exception("请检查料号未配置模板组合！");
					}

					if (null == sysPart) {
						throw new Exception("请检查料号不正确！");
					}

					if (null == sysPart.getTemplateId()) {
						throw new Exception("请检查料号未配置模板组合！");
					}
					SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
					templateWhere.setGroupId(sysPart.getTemplateId());
					templateWhere.setTypeId(ruleType);
					QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
					List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
					if (null == templateList || templateList.size() < 1) {
						throw new Exception("请检查模板组合，未配置对应类型的模板！");
					}

				templetId=templateList.get(0).getTempletId();
			}


			SysTemplateDetailEntity where = new SysTemplateDetailEntity();
			where.setTemplateId(templetId);
			QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
			List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);
			if (null == detailEntities || detailEntities.size() < 1) {
				throw new Exception("请检查模板，未保存有对应的模板配置！");
			}

			SysTemplateDetailEntity detailEntity = detailEntities.get(0);
			result.put("template", detailEntity.getJsonString());
			JSONObject jsonObject = JSONObject.parseObject(detailEntity.getJsonString());

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			List<Map> barcodeList = new ArrayList();

			JSONObject jsonObject1 = JSONObject.parseObject(detailEntity.getJsonString());
			String str = jsonObject1.getJSONArray("panels").getString(0);

			str = str.replaceAll("自定义文本", "");
			str = str.replaceAll("文本", "");
			List<Map> sqlDatalist = new ArrayList<>();
			String barcodeString = "";
			if (null != detailEntity.getSqlId()) {
				SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
				if (sqlEntity != null) {
					StringBuffer sb = new StringBuffer();
					String sql = sqlEntity.getSqlScript();
					if (StringUtils.isNotEmpty(sql)) {
						if (sql.endsWith(";")) {
							sql = sql.substring(0, sql.length() - 1);
						}

						sql = sql.replaceAll("#\\{WORK_ORDER\\}", "'" + workOrder + "'");
						sql = sql.replaceAll("#\\{PALLET_NO\\}", "'" + palletNo + "'");
						sb.append("select * from (").append(sql).append(") as tata ");
						sqlDatalist = sysPrintService.doSql(sb.toString());

						if (sqlDatalist != null && sqlDatalist.size() > 0) {
							//替换sql
							Map map = sqlDatalist.get(0);
							for (Object key : map.keySet()) {
								String val = "";
								if (null != map.get(key)) {
									if (map.get(key) instanceof java.lang.Integer) {
										val = (Integer) map.get(key) + "";
									} else if (map.get(key) instanceof java.util.Date) {
										val = sdf.format((Date) map.get(key));
									} else if (map.get(key) instanceof java.time.LocalDateTime) {
										DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
										LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
										DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
										val = localDateTime.format(fmt);
									} else if (map.get(key) instanceof java.lang.Long) {
										val = ((Long) map.get(key)).toString();
									} else {
										val = (String) map.get(key);
									}

									if("barcodeList".equals(String.valueOf(key))){
										barcodeString =(String) map.get(key);
									}
								}
								str = str.replaceAll("#\\{" + key + "\\}", val);

							}
						}

					if(StringUtils.isNotEmpty(barcodeString)){
						String[]  bardArr = barcodeString.split(";");
						Map barMap =new HashMap();
						 for(int j=0;j<bardArr.length;j++){
						 	int i = j%4;
							 if(i ==0){
								 barMap =new HashMap();
								 barMap.put("barcode",bardArr[j]);
								 barcodeList.add(barMap);
							 }
							 if(i==1){
								 barMap.put("barcode2",bardArr[j]);
							 }
							 if(i==2){
								 barMap.put("barcode3",bardArr[j]);
							 }
							 if(i==3){
								 barMap.put("barcode4",bardArr[j]);
							 }
						 }
					}
					}
				}
			}
			JSONArray array = new JSONArray();
			array.add(JSONObject.parseObject(str));
			jsonObject.put("panels", array);
			result.put("printJsonList", jsonObject);
			result.put("barcodeList", barcodeList);
			result.put("code", 0);
			return result;
		} else {
			throw new Exception("订单不存在，请检查！");
		}
	}



	@PostMapping("/getPrintData")
	public JSONObject getPrintData(@RequestBody JSONObject object) throws Exception {
		//获取工单信息
		PopularUser user = SecurityUtils.getUser();
		Integer ruleType = object.getInteger("ruleType");
		String palletNo = object.getString("palletNo");
		String workOrder = object.getString("workOrder");
		long templetId = object.getLong("templetId");
		JSONObject result = new JSONObject();
			SysTemplateDetailEntity where = new SysTemplateDetailEntity();
			where.setTemplateId(templetId);
			QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
			List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);
			if (null == detailEntities || detailEntities.size() < 1) {
				throw new Exception("请检查模板，未保存有对应的模板配置！");
			}

			SysTemplateDetailEntity detailEntity = detailEntities.get(0);
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			List<Map> sqlDatalist = new ArrayList<>();
			String barcodeString = "";
			if (null != detailEntity.getSqlId()) {
				SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
				if (sqlEntity != null) {
					StringBuffer sb = new StringBuffer();
					String sql = sqlEntity.getSqlScript();
					if (StringUtils.isNotEmpty(sql)) {
						if (sql.endsWith(";")) {
							sql = sql.substring(0, sql.length() - 1);
						}

						sql = sql.replaceAll("#\\{WORK_ORDER\\}", "'" + workOrder + "'");
						sql = sql.replaceAll("#\\{PALLET_NO\\}", "'" + palletNo + "'");



						sb.append("select * from (").append(sql).append(") as tata ");
						sqlDatalist = sysPrintService.doSql(sb.toString());

						if (sqlDatalist != null && sqlDatalist.size() > 0) {
							//替换sql
							Map map = sqlDatalist.get(0);
							for (Object key : map.keySet()) {
								String val = "";
								if (null != map.get(key)) {
									if (map.get(key) instanceof java.lang.Integer) {
										val = (Integer) map.get(key) + "";
									} else if (map.get(key) instanceof java.util.Date) {
										val = sdf.format((Date) map.get(key));
									} else if (map.get(key) instanceof java.time.LocalDateTime) {
										DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
										LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
										DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
										val = localDateTime.format(fmt);
									} else if (map.get(key) instanceof java.lang.Long) {
										val = ((Long) map.get(key)).toString();
									} else {
										val = (String) map.get(key);
									}
									if("barcodeList".equals(String.valueOf(key))){
										barcodeString =(String) map.get(key);
									}
								}
							}
						}
					}
				}
			}
			result.put("msg", "成功");
			result.put("data", sqlDatalist);
			result.put("code", 0);
			return result;

	}



	@PostMapping("/printBoxByWorkOrder")
	public JSONObject printBoxByWorkOrder(@RequestBody JSONObject object) throws Exception {
		//获取工单信息
		PopularUser user = SecurityUtils.getUser();
		long ruleType = object.getLong("ruleType");
		String cartonNo = object.getString("cartonNo");
		String workOrder = object.getString("workOrder");
		long templetId =0;
		templetId = object.getIntValue("templetId");
		JSONObject result = new JSONObject();
		Map paramMap = new HashMap();
		paramMap.put("workOrder", workOrder);
		paramMap.put("tenantId", user.getTenantId().intValue());
		paramMap.put("start", 0);
		paramMap.put("end", 10);
		List<Map> baseInfoList = gWoBaseMapper.getGWoBasePage(paramMap);
		if (null != baseInfoList && baseInfoList.size() > 0) {
			if( templetId ==0){
				object.put("partId", baseInfoList.get(0).get("partId"));
				object.put("ruleId", baseInfoList.get(0).get("groupId"));
				SysPart sysPart = sysPartMapper.selectById((int) baseInfoList.get(0).get("partId"));
				if (null == sysPart) {
					throw new Exception("请检查料号不正确！");
				}

				if (null == sysPart.getTemplateId()) {
					throw new Exception("请检查料号未配置模板组合！");
				}

				if (null == sysPart) {
					throw new Exception("请检查料号不正确！");
				}

				if (null == sysPart.getTemplateId()) {
					throw new Exception("请检查料号未配置模板组合！");
				}
				SysTemplateGroupParam templateWhere = new SysTemplateGroupParam();
				templateWhere.setGroupId(sysPart.getTemplateId());
				templateWhere.setTypeId(ruleType);
				QueryWrapper<SysTemplateGroupParam> templateWrapper = Wrappers.query(templateWhere);
				List<SysTemplateGroupParam> templateList = templateGroupParamMapper.selectList(templateWrapper);
				if (null == templateList || templateList.size() < 1) {
					throw new Exception("请检查模板组合，未配置对应类型的模板！");
				}

				templetId=templateList.get(0).getTempletId();
			}


			SysTemplateDetailEntity where = new SysTemplateDetailEntity();
			where.setTemplateId(templetId);
			QueryWrapper<SysTemplateDetailEntity> detailEntityQueryWrapper = Wrappers.query(where);
			List<SysTemplateDetailEntity> detailEntities = templateDetailMapper.selectList(detailEntityQueryWrapper);
			if (null == detailEntities || detailEntities.size() < 1) {
				throw new Exception("请检查模板，未保存有对应的模板配置！");
			}

			SysTemplateDetailEntity detailEntity = detailEntities.get(0);
			result.put("template", detailEntity.getJsonString());
			JSONObject jsonObject = JSONObject.parseObject(detailEntity.getJsonString());

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			JSONObject jsonObject1 = JSONObject.parseObject(detailEntity.getJsonString());
			String str = jsonObject1.getJSONArray("panels").getString(0);

			str = str.replaceAll("自定义文本", "");
			str = str.replaceAll("文本", "");
			List<Map> sqlDatalist = new ArrayList<>();
			List<String> sqlBarcodeList = new ArrayList<>();
			Map listMap = new HashMap();
			if (null != detailEntity.getSqlId()) {
				SysBarcodeSqlEntity sqlEntity = barcodeSqlMapper.selectById(detailEntity.getSqlId());
				if (sqlEntity != null) {
					StringBuffer sb = new StringBuffer();
					String sql = sqlEntity.getSqlScript();
					if (StringUtils.isNotEmpty(sql)) {
						if (sql.endsWith(";")) {
							sql = sql.substring(0, sql.length() - 1);
						}

						sql = sql.replaceAll("#\\{WORK_ORDER\\}", "'" + workOrder + "'");
						sql = sql.replaceAll("#\\{CARTON_NO\\}", "'" + cartonNo + "'");
						sb.append("select * from (").append(sql).append(") as tata ");
						sqlDatalist = sysPrintService.doSql(sb.toString());

						if (sqlDatalist != null && sqlDatalist.size() > 0) {
							//替换sql
							Map map = sqlDatalist.get(0);
							for (Object key : map.keySet()) {
								String val = "";
								if (null != map.get(key)) {
									if (map.get(key) instanceof java.lang.Integer) {
										val = (Integer) map.get(key) + "";
									} else if (map.get(key) instanceof java.util.Date) {
										val = sdf.format((Date) map.get(key));
									} else if (map.get(key) instanceof java.time.LocalDateTime) {
										DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
										LocalDateTime localDateTime = LocalDateTime.parse(String.valueOf(map.get(key)), formatter);
										DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
										val = localDateTime.format(fmt);
									} else if (map.get(key) instanceof java.lang.Long) {
										val = ((Long) map.get(key)).toString();
									} else {
										val = (String) map.get(key);
									}

									if( String.valueOf(key).contains("barcodeList")){
										sqlBarcodeList.add((String) map.get(key));
									}
								}
								str = str.replaceAll("#\\{" + key + "\\}", val);

							}
						}

						if(null != sqlBarcodeList && sqlBarcodeList.size()>0){
							for(int i =0 ;i<sqlBarcodeList.size();i++){
								String barcodeString =sqlBarcodeList.get(i);
								List barcodeList =new ArrayList();
								String[]  bardArr = barcodeString.split(";");
								for(String code : bardArr){
									Map barMap =new HashMap();
									barMap.put("barcode",code);
									barcodeList.add(barMap);
								}
								listMap.put("barcodeList"+i,barcodeList);
							}
						}
					}
				}
			}
			JSONArray array = new JSONArray();
			array.add(JSONObject.parseObject(str));
			jsonObject.put("panels", array);
			result.put("printJsonList", jsonObject);
			result.put("barcodeMap", listMap);
			result.put("code", 0);
			return result;
		} else {
			throw new Exception("订单不存在，请检查！");
		}
	}

	@PostMapping("/getPrintTemplateByWorkOrder")
	@Inner(value = false)
	public JSONObject getPrintTemplateByWorkOrder(@RequestBody JSONObject object) throws Exception {
		logger.error("getPrintTemplateByWorkOrder  :"+object.toString());
		Integer ruleType = object.getInteger("ruleType");
		String workOrder = object.getString("workOrder");
		JSONObject result = new JSONObject();
		Map paramMap = new HashMap();
		paramMap.put("workOrder", workOrder);
		PopularUser user = SecurityUtils.getUser();
		if(null !=user){
			paramMap.put("tenantId", user.getTenantId().intValue());
		}else{
			paramMap.put("tenantId",100);
		}
		paramMap.put("start", 0);
		paramMap.put("end", 10);
		List<Map> baseInfoList = gWoBaseMapper.getGWoBasePage(paramMap);
		if (null != baseInfoList && baseInfoList.size() > 0) {
			object.put("partId", baseInfoList.get(0).get("partId"));
			object.put("ruleId", baseInfoList.get(0).get("groupId"));
			SysPart sysPart = sysPartMapper.selectById((int) baseInfoList.get(0).get("partId"));
			if (null == sysPart) {
				throw new Exception("请检查料号不正确！");
			}

			if (null == sysPart.getTemplateId()) {
				throw new Exception("请检查料号未配置模板组合！");
			}

			if (null == sysPart) {
				throw new Exception("请检查料号不正确！");
			}

			if (null == sysPart.getTemplateId()) {
				throw new Exception("请检查料号未配置模板组合！");
			}

			Map pMap = new HashMap();
			pMap.put("groupId",sysPart.getTemplateId());
			pMap.put("ruleType",ruleType);
			List<Map> templateList = templateGroupParamMapper.getPrintTemplateByWorkOrder(pMap);
			if (null == templateList || templateList.size() < 1) {
				throw new Exception("请检查模板组合，未配置对应类型的模板！");
			}

			result.put("code",0);
			result.put("msg","成功");
			result.put("data",templateList);
			return result;
		}else{
			throw new Exception("未找到对应工单！");
		}
	}


	@PostMapping("/submitMacSequence")
	public JSONObject submitMacSequence(@RequestBody JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap();
		paramMap.put("workOrder", object.getString("workOrder"));
		paramMap.put("tenantId", user.getTenantId().intValue());
		paramMap.put("start", 0);
		paramMap.put("end", 10);
		JSONArray reelList = object.getJSONArray("reelList");
		List<Map> baseInfoList = gWoBaseMapper.getGWoBasePage(paramMap);
		if (null != baseInfoList && baseInfoList.size() > 0) {
			Map baseMap = baseInfoList.get(0);
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd");
			for (int i = 0; i < reelList.size(); i++) {
				Map statusMap = new HashMap();
				String serialNumber = reelList.getJSONObject(i).getString("serialNumber");
				statusMap.put("WORK_ORDER", baseMap.get("workOrder"));
				statusMap.put("SERIAL_NUMBER", serialNumber);
				statusMap.put("PART_ID", baseInfoList.get(0).get("partId"));
				statusMap.put("ROUTE_ID", baseMap.get("routeId"));
				statusMap.put("PDLINE_ID", baseMap.get("defaultPdlineId"));
				statusMap.put("STAGE_ID", 0);
				statusMap.put("PROCESS_ID", baseMap.get("startProcessId"));
				statusMap.put("TERMINAL_ID", 0);
				statusMap.put("NEXT_PROCESS", 0);
				statusMap.put("TENANT_ID", user.getTenantId().intValue());
				statusMap.put("print_num", 0);
				statusMap.put("EMP_ID", user.getId().intValue());
				statusMap.put("IN_PDLINE_TIME", new Date());
				statusMap.put("BOX_NO", "");
				statusMap.put("CARTON_NO", "");
				statusMap.put("PALLET_NO", "");
				gWoBaseMapper.insertGSnStatus(statusMap);
				gWoBaseMapper.updateSysMacInfo(serialNumber);
			}
			JSONObject result = new JSONObject();
			result.put("code", 0);
			return result;
		} else {
			throw new Exception("订单不存在，请检查！");
		}
	}

	@PostMapping("/getSNSequence")
	@Inner(value = false)
	public JSONObject getSNSequence(@RequestBody JSONObject object) throws Exception {
		//PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap();
		paramMap.put("workOrder", object.getString("workOrder"));
		paramMap.put("tenantId", object.getIntValue("tenantId"));
		paramMap.put("start", 0);
		paramMap.put("end", 10);
		List<Map> baseInfoList = gWoBaseMapper.getGWoBasePage(paramMap);
		if (null != baseInfoList && baseInfoList.size() > 0) {
			object.put("partId", baseInfoList.get(0).get("partId"));
			object.put("ruleId", baseInfoList.get(0).get("groupId"));
			object.put("prontType", "1");
			int targetQty =(int) baseInfoList.get(0).get("targetQty");
			int statusCount = gWoBaseMapper.getGSnStatusCount((String)object.getString("workOrder"));
			Integer num = object.getInteger("num");
			if(statusCount +num >targetQty){
				throw new Exception("取号数量大于订单数量，订单未取号数量："+(targetQty-statusCount));
			}
			object.put("baseMap", baseInfoList.get(0));
			return getPartSequence(object);
		} else {
			throw new Exception("订单不存在，请检查！");
		}
	}

	@PostMapping("/queryPartSequence")
	public JSONObject queryPartSequence(@RequestBody JSONObject object) {
		PopularUser user = SecurityUtils.getUser();
		Map map = new HashMap();
		map.put("partId", object.getIntValue("partId"));
		map.put("tenantId", user.getTenantId());
		String flag = object.getString("flag");
		if (StringUtils.isNotEmpty(flag)) {
			map.put("flag", flag);
		}
		List<Map> list = gWoBaseMapper.queryPartSequence(map);
		JSONObject result = new JSONObject();
		result.put("code", 0);
		result.put("list", list);
		return result;
	}


	@PostMapping("/querySNSequence")
	@Inner(value = false)
	public JSONObject querySNSequence(@RequestBody JSONObject object) {
	//	PopularUser user = SecurityUtils.getUser();
		Map map = new HashMap();
		map.put("workOrder", object.getString("workOrder"));
		//map.put("tenantId", user.getTenantId());
		String flag = object.getString("flag");
		if (StringUtils.isNotEmpty(flag)) {
			map.put("flag", flag);
		}
		List<Map> list = gWoBaseMapper.querySNSequence(map);
		JSONObject result = new JSONObject();
		result.put("code", 0);
		result.put("list", list);
		return result;
	}


	@PostMapping("/queryGWoBaseInfo")
	@Inner(value = false)
	public JSONObject queryGWoBaseInfo(@RequestBody JSONObject object) throws Exception {
		//PopularUser user = SecurityUtils.getUser();
		long ruleType = object.getLong("ruleType");
		Map map = new HashMap();
		map.put("workOrder", object.getString("workOrder"));
		//map.put("tenantId", user.getTenantId());
		List<Map> list = gWoBaseMapper.queryGWoBaseInfo(map);
		if (null != list && list.size() > 0) {
			long groupId = 0;
			if (null != list.get(0).get("group_id")) {
				groupId = (int) list.get(0).get("group_id");
			} else {
				int partId = (int) list.get(0).get("part_id");
				SysPart sysPart = sysPartMapper.selectById(partId);
				if (null == sysPart) {
					throw new Exception("请检查料号不正确！");
				}
				if (null == sysPart.getRuleId()) {
					throw new Exception("请检查料号未配置规则组合！");
				}
				if (null == sysPart.getTemplateId()) {
					throw new Exception("请检查料号未配置模板组合！");
				}
				groupId = sysPart.getRuleId();
			}
			SysRuleGroupParam ruleWhere = new SysRuleGroupParam();
			ruleWhere.setGroupId(groupId);
			ruleWhere.setTypeId(ruleType);
			QueryWrapper<SysRuleGroupParam> ruleWrapper = Wrappers.query(ruleWhere);
			List<SysRuleGroupParam> ruleList = ruleGroupParamMapper.selectList(ruleWrapper);
			if (null == ruleList || ruleList.size() < 1) {
				throw new Exception("请检查规则组合，未配置对应类型的规则！");
			}
			SysRuleParam ruleParam = new SysRuleParam();
			ruleParam.setRuleId(ruleList.get(0).getRuleId());
			ruleParam.setParameItem("Code");
			QueryWrapper<SysRuleParam> ruleParamQueryWrapper = Wrappers.query(ruleParam);
			List<SysRuleParam> ruleParamList = ruleParamMapper.selectList(ruleParamQueryWrapper);
			list.get(0).put("code", ruleParamList.get(0).getParameValue());

		} else {
			throw new Exception("工单不存在！！");
		}
		JSONObject result = new JSONObject();
		result.put("code", 0);
		result.put("info", list.get(0));
		return result;
	}


	@PostMapping("/splitReelNo")
	public JSONObject splitReelNo(@RequestBody JSONObject object) throws Exception {
		logger.info(object.toJSONString());
		JSONObject result = new JSONObject();

		Integer partId = object.getInteger("partId");
		Integer nNum = object.getInteger("nNum");  // 拆分數量
		Integer oNum = object.getInteger("oNum");   //原數量
		String oReelNo = object.getString("oReelNo");   //料卷号

		Integer ifPrint = object.getInteger("ifPrint");  //是否打印新标签 0:不打印;1：打印

		PopularUser user = SecurityUtils.getUser();
		Map map = new HashMap();
		map.put("partId", object.getIntValue("partId"));
		map.put("tenantId", user.getTenantId());
		map.put("flag", "flag");
		map.put("reelNo", oReelNo);

		List<Map> list = gWoBaseMapper.queryPartSequence(map);

		if (list.size() <= 0) {
			throw new Exception("NG：条码数据有问题，不能拆分！");
		}
		Integer vendorId = (int) list.get(0).get("vendor_id");
		String lotNO = (String) list.get(0).get("lot");
		String dateCode = (String) list.get(0).get("datecode");


		if (nNum >= oNum) {
			throw new Exception("NG：拆分数量不正确！");
		}
		SysPart sysPart = sysPartMapper.selectById(partId);

		if (null == sysPart) {
			throw new Exception("请检查料号不正确！");
		}
		if (null == sysPart.getRuleId()) {
			throw new Exception("请检查料号未配置规则组合！");
		}

		if (ifPrint == 1) {
			if (null == sysPart.getTemplateId()) {
				throw new Exception("请检查料号未配置模板组合！");
			}
		}

		//新条码插入数据，旧条码更新数据
		String nReelNo = "";   //新料卷号

		//检查原料卷有没有拆过，依据拆过次数定义拆出料卷的编号
		Integer rCount = gMaterialMapper.getReelCount(oReelNo);
		nReelNo = oReelNo + "_" + String.valueOf(rCount + 1);

		Map rMap = new HashMap();
		rMap.put("RT_ID", "2");
		rMap.put("PART_ID", partId);
		rMap.put("DATECODE", dateCode);
		rMap.put("REEL_NO", nReelNo);
		rMap.put("REEL_QTY", nNum);
		rMap.put("STATUS", "0");
		rMap.put("VENDOR_ID", vendorId);
		rMap.put("print_num", 1);
		rMap.put("LOT", lotNO);
		rMap.put("tenant_id", user.getTenantId());

		gWoBaseMapper.insertGMaterial(rMap);

		Map oReelNoMap = new HashMap();
		oReelNoMap.put("REEL_NO", oReelNo);
		oReelNoMap.put("REEL_QTY", oNum - nNum);

		gWoBaseMapper.updateGMaterialReelQty(oReelNoMap);
		result.put("code", 0);
		return result;

	}

	@PostMapping("/getPartSequence")
	public JSONObject getPartSequence(@RequestBody JSONObject object) throws Exception {
		logger.info(object.toJSONString());
		JSONObject result = new JSONObject();

		Integer partId = object.getInteger("partId");
		long ruleType = object.getLong("ruleType");
		Integer num = object.getInteger("num");
		Integer vendorId = object.getInteger("vendorId");
		Integer weight = object.getInteger("weight");
		String prontType = object.getString("prontType");
		String lotNo = object.getString("lotNo");

		SysPart sysPart = sysPartMapper.selectById(partId);

		if (null == sysPart) {
			throw new Exception("请检查料号不正确！");
		}


		long ruleId = 0;
		if (null != object.getInteger("ruleId")) {
			ruleId = object.getInteger("ruleId");
		} else {
			if (null == sysPart.getRuleId()) {
				throw new Exception("请检查工单，料号未配置规则组合！");
			}
			ruleId = sysPart.getRuleId();
		}


//		if (null == sysPart.getTemplateId()) {
//			throw new Exception("请检查料号未配置模板组合！");
//		}



		SysRuleGroupParam ruleWhere = new SysRuleGroupParam();
		ruleWhere.setGroupId(ruleId);
		ruleWhere.setTypeId(ruleType);
		QueryWrapper<SysRuleGroupParam> ruleWrapper = Wrappers.query(ruleWhere);
		List<SysRuleGroupParam> ruleList = ruleGroupParamMapper.selectList(ruleWrapper);
		if (null == ruleList || ruleList.size() < 1) {
			throw new Exception("请检查规则组合，未配置对应类型的规则！");
		}
		SysRuleParam ruleParam = new SysRuleParam();
		ruleParam.setRuleId(ruleList.get(0).getRuleId());
		QueryWrapper<SysRuleParam> ruleParamQueryWrapper = Wrappers.query(ruleParam);
		List<SysRuleParam> ruleParamList = ruleParamMapper.selectList(ruleParamQueryWrapper);
		PopularUser user = SecurityUtils.getUser();
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd");
		String dateCode = LocalDateTime.now().format(fmt);

		if (null != num && num > 0) {
			for (int i = 0; i < num; i++) {
				String reCode = sysPrintService.createSequence(ruleParamList, ruleList);
				if (StringUtils.isEmpty(prontType)) {
					Map map = new HashMap();
					map.put("RT_ID", "1");
					map.put("PART_ID", partId);
					map.put("DATECODE", dateCode);
					map.put("REEL_NO", reCode);
					map.put("REEL_QTY", weight);
					map.put("STATUS", "0");
					map.put("VENDOR_ID", vendorId);
					map.put("print_num", 0);
					map.put("LOT", lotNo);
					map.put("tenant_id",null !=object.get("tenantId") ?  object.getIntValue("tenantId") :user.getTenantId().intValue());
					gWoBaseMapper.insertGMaterial(map);
				} else {
					Map baseMap = (Map) object.get("baseMap");
					Map statusMap = new HashMap();
					statusMap.put("WORK_ORDER", baseMap.get("workOrder"));
					statusMap.put("SERIAL_NUMBER", reCode);
					statusMap.put("PART_ID", partId);
					statusMap.put("ROUTE_ID", baseMap.get("routeId"));
					statusMap.put("PDLINE_ID", baseMap.get("defaultPdlineId"));
					statusMap.put("STAGE_ID", 0);

					statusMap.put("PROCESS_ID", baseMap.get("startProcessId"));
					statusMap.put("TERMINAL_ID", 0);

					statusMap.put("NEXT_PROCESS", 0);
					statusMap.put("TENANT_ID", null !=object.get("tenantId") ?  object.getIntValue("tenantId") :user.getTenantId().intValue());
					statusMap.put("print_num", 0);
					statusMap.put("EMP_ID", 0);//外部调用没用户ID 层远
					statusMap.put("IN_PDLINE_TIME", new Date());

					statusMap.put("BOX_NO", "");
					statusMap.put("CARTON_NO", "");
					statusMap.put("PALLET_NO", "");
					gWoBaseMapper.insertGSnStatus(statusMap);
				}
			}
		}
		result.put("code", 0);
		return result;
	}




	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/getSequence")
	@Inner(value = false)
	public JSONObject getSequence(@RequestBody JSONObject object) throws Exception {
		JSONObject result = new JSONObject();

		Integer partId = object.getInteger("partId");
		long ruleType = object.getLong("ruleType");
		SysPart sysPart = sysPartMapper.selectById(partId);

		if (null == sysPart) {
			throw new Exception("请检查料号不正确！");
		}
		if (null == sysPart.getRuleId()) {
			throw new Exception("请检查料号未配置规则组合！");
		}
		if (null == sysPart.getTemplateId()) {
			throw new Exception("请检查料号未配置模板组合！");
		}

		SysRuleGroupParam ruleWhere = new SysRuleGroupParam();
		ruleWhere.setGroupId(sysPart.getRuleId());
		ruleWhere.setTypeId(ruleType);
		QueryWrapper<SysRuleGroupParam> ruleWrapper = Wrappers.query(ruleWhere);
		List<SysRuleGroupParam> ruleList = ruleGroupParamMapper.selectList(ruleWrapper);
		if (null == ruleList || ruleList.size() < 1) {
			throw new Exception("请检查规则组合，未配置对应类型的规则！");
		}
		SysRuleParam ruleParam = new SysRuleParam();
		ruleParam.setRuleId(ruleList.get(0).getRuleId());
		QueryWrapper<SysRuleParam> ruleParamQueryWrapper = Wrappers.query(ruleParam);
		List<SysRuleParam> ruleParamList = ruleParamMapper.selectList(ruleParamQueryWrapper);
		String reCode = sysPrintService.createSequence(ruleParamList, ruleList);
		result.put("reCode", reCode);
		result.put("code", 0);
		return result;
	}


	public static void main(String[] args) {
		String input = "CCCYYYY09911CC000005";
		StringBuffer stringBuffer = new StringBuffer(input);
		String input2 = "AAAYYYY09911AA000005";
		// 输入的字符串
		String regex = "(C)\\1*"; // 匹配
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(input);
		while (matcher.find()) {
			int i = matcher.start();
			int end = matcher.end();
			String tihu = input2.substring(i, end);
			stringBuffer.replace(i, end, tihu);
		}
		System.out.println(stringBuffer.toString());
	}

	private String replaceCode(String str1, String str2) {
		StringBuffer stringBuffer = new StringBuffer(str1);
		// 输入的字符串
		String regex = "(C)\\1*"; // 匹配
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(str1);
		while (matcher.find()) {
			int i = matcher.start();
			int end = matcher.end();
			String tihu = str2.substring(i, end);
			stringBuffer.replace(i, end, tihu);
		}
		return stringBuffer.toString();
	}

	public static String fill(String src, char fillChar, int len, boolean isRight) {
		if (src == null || fillChar == '\0')
			return null;
		StringBuffer sb = new StringBuffer();
		if (src.getBytes().length >= len)
			return src;
		for (int i = 0; i < len - src.getBytes().length; i++) {
			sb.append(fillChar);
		}
		if (isRight)
			sb.insert(0, src);
		else
			sb.append(src);
		return sb.toString();
	}

	public static int getCharIndex(String str, String charStr) {
		String sqStr = str.substring(0, str.indexOf(charStr));
		int count = 0;
		int i = 0;
		while (sqStr.indexOf(",", i) >= 0) {
			count++;
			i = sqStr.indexOf(",", i) + ",".length();
		}
		return count + 1;
	}
}