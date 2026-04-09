package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.exception.ErrorCodes;
import cn.populartech.popular.common.core.util.MsgUtils;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.vo.ErrorMessage;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysMacVo;
import cn.populartech.popular.mom.VO.SysPartVO;
import cn.populartech.popular.mom.dto.SysMacInfoDto;
import cn.populartech.popular.mom.entity.GQcSn;
import cn.populartech.popular.mom.entity.SysMacRuleEntity;
import cn.populartech.popular.mom.entity.SysPart;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysMacInfoEntity;
import cn.populartech.popular.mom.mapper.SysMacInfoMapper;
import cn.populartech.popular.mom.service.SysMacInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;


import java.time.LocalDateTime;
import java.util.*;

/**
 * mac地址维护
 *
 * @author jiangchao
 * @date 2025-07-28 15:26:41
 */
@Service
public class SysMacInfoServiceImpl extends ServiceImpl<SysMacInfoMapper, SysMacInfoEntity> implements SysMacInfoService {

	@Autowired
	private SysMacRuleServiceImpl ruleService;

	@Override
	public R importPart(List<SysMacVo> excelVOList, BindingResult bindingResult,int customerId) {
		// 通用校验获取失败的数据
		List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();
		List<SysMacInfoEntity> insertList = new ArrayList<>();
		PopularUser user = SecurityUtils.getUser();
		// 执行数据插入操作 组装 UserDto
		for (SysMacVo excel : excelVOList) {
			Set<String> errorMsg = new HashSet<>();

			if(StringUtils.isEmpty(excel.getSn())){
				continue;
			}

			boolean exsitSn = checkRepair("sn", excel.getSn());
			if (exsitSn) {
				errorMsg.add("SN 已导入系统！");
			}
			checkExcelData(excel,errorMsg,customerId);
//			boolean exsitcmei = checkRepair("cmei", excel.getCmei());
//			if (exsitcmei) {
//				errorMsg.add("CMEI 已导入系统！" );
//			}
			boolean exsitmac = checkRepair("mac", excel.getMac());
			if (exsitmac) {
				errorMsg.add("MAC 已导入系统！");
			}
//			boolean exsitstbid= checkRepair("stbid", excel.getStbid());
//			if (exsitstbid) {
//				errorMsg.add("STBID 已导入系统！" );
//			}
//			boolean exsitzsn = checkRepair("zsn", excel.getZsn());
//			if (exsitzsn) {
//				errorMsg.add("ZSN 已导入系统！" );
//			}
//			boolean exsitpn = checkRepair("pn", excel.getPn());
//			if (exsitpn) {
//				errorMsg.add("PN 已导入系统！" );
//			}
//			boolean exsitmachinePn = checkRepair("machinePn", excel.getMachinePn());
//			if (exsitmachinePn) {
//				errorMsg.add("整机PN 已导入系统！");
//			}
//			boolean exsitpartPn = checkRepair("partPn", excel.getPartPn());
//			if (exsitpartPn) {
//				errorMsg.add("一体机物料PN 已导入系统！");
//			}



			// 数据合法情况
			if (CollUtil.isEmpty(errorMsg)) {
				SysMacInfoEntity macInfo = new SysMacInfoEntity();
				macInfo.setSerialNumber(excel.getSn());
				macInfo.setCmei(excel.getCmei());
				macInfo.setMac(excel.getMac());
				macInfo.setStbid(excel.getStbid());
				macInfo.setUseFlag("0");
				macInfo.setMac2(excel.getMac2());
				macInfo.setDescrition(excel.getDescrition());
				macInfo.setFsn(excel.getFsn());
				macInfo.setZsn(excel.getZsn());
				macInfo.setPn(excel.getPn());
				macInfo.setMachinePn(excel.getMachinePn());
				macInfo.setPartPn(excel.getPartPn());
				macInfo.setCreateTime(LocalDateTime.now());
				macInfo.setCreateUser(user.getId());
				macInfo.setTenantId(user.getTenantId());
				insertList.add(macInfo);
			} else {
				// 数据不合法情况
				errorMessageList.add(new ErrorMessage(excel.getLineNum(), errorMsg));
			}

		}
		if (CollUtil.isNotEmpty(errorMessageList)) {
			return R.failed(errorMessageList);
		}
		if(CollUtil.isNotEmpty(insertList)){
			insertExcePart(insertList);
		}
		return R.ok();
	}

	private void checkExcelData(SysMacVo excel, Set<String> errorMsg, int customerId) {
		QueryWrapper<SysMacRuleEntity> wrapper = new QueryWrapper<>();
		wrapper.eq("customer_id", customerId);
		List<SysMacRuleEntity> list = ruleService.list(wrapper);
		if(null ==list || list.size()==0){
			return;
		}
		for(SysMacRuleEntity rule: list){
			String type =rule.getType();
			checkRule(excel.getDate(type),rule,errorMsg);
		}
	}

	private void checkRule(String data,SysMacRuleEntity ruleEntity,Set<String> errorMsg){
		boolean isTrue = false;
		if(data.length() != ruleEntity.getLength1()){
			isTrue =false;
		}else{
			isTrue =true;
		}
		String fix1 = ruleEntity.getFix1();
		if(com.alibaba.excel.util.StringUtils.isNotBlank(fix1)){
			int from1 = ruleEntity.getFrom1()-1;
			int to1 = ruleEntity.getTo1();
			if(to1>data.length()){
				isTrue =false;
			}else{
				if(fix1.equals(data.substring(from1,to1))){
					isTrue=true;
				}else{
					isTrue=false;
				}
			}
		}
		String fix2 = ruleEntity.getFix2();
		if(com.alibaba.excel.util.StringUtils.isNotBlank(fix2)){
			int from2 = ruleEntity.getFrom2()-1;
			int to2 = ruleEntity.getTo2();
			if(to2>data.length()){
				isTrue =false;
			}else{
				if(fix2.equals(data.substring(from2,to2))){
					isTrue=true;
				}else{
					isTrue=false;
				}
			}

		}
		if(!isTrue){
			errorMsg.add("数据不合法 ："+data+",检查客户导入规则配置!");
		}
	}

	@Override
	public R getSysMacInfoPage(Page page, SysMacInfoDto sysMacInfo) {
		return R.ok(baseMapper.getSysMacInfoPage(page,sysMacInfo));
	}


	private boolean checkRepair(String key ,String value ){
		Map map = new HashMap<>();
		map.put(key,value);
		List<Map> list = baseMapper.getSysMacInfo(map);
		if(null !=list && list.size()>0){
			return  true;
		}else{
			return false;
		}
	}

	private void insertExcePart(List<SysMacInfoEntity> insertList){
		if(insertList.size()>500){
			baseMapper.insertMacInfos(insertList.subList(0,500));
			insertExcePart(insertList.subList(500,insertList.size()));
		}else{
			baseMapper.insertMacInfos(insertList);
		}
	}
}