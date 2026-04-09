package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.SysCustomerPartSaveReq;
import cn.populartech.popular.mom.entity.SysCustomer;
import cn.populartech.popular.mom.entity.SysCustomerPartEntity;
import cn.populartech.popular.mom.entity.SysPart;
import cn.populartech.popular.mom.mapper.SysCustomerPartMapper;
import cn.populartech.popular.mom.service.SysCustomerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import static org.apache.ibatis.io.SerialFilterChecker.check;

/**
 * 客户料号
 *
 * @author mojianyue
 * @date 2023-09-17 20:52:26
 */
@Service
public class SysCustomerPartServiceImpl extends ServiceImpl<SysCustomerPartMapper, SysCustomerPartEntity> {

	@Autowired
	private SysPartServiceImpl sysPartService;

	@Autowired
	private SysCustomerService sysCustomerService;


	public Boolean removeBatchByIdsAndSaveHt(ArrayList<Integer> toList) {
		for (Integer id : toList) {
			saveHtById(id);
		}
		removeBatchByIds(toList);
		return true;
	}

	void saveHtById(Integer id){
		getBaseMapper().saveHtById(id);
	}

	public Boolean updateByIdAndSaveHt(SysCustomerPartEntity sysCustomerPart) {
		saveHtById(sysCustomerPart.getId());
		return updateById(sysCustomerPart);
	}

	public Boolean save(SysCustomerPartSaveReq req) {
		PopularUser user = SecurityUtils.getUser();
		Long partId = req.getPartId();
		if (partId == null && StringUtils.isNotBlank(req.getPartNo())){
			SysPart sysPart = sysPartService.lambdaQuery().eq(SysPart::getPartNo, req.getPartNo()).list().stream().findFirst().orElse(null);
			if (sysPart == null){
				throw new  CheckedException("当前料号不存在，请传入正确的料号");
			}
			partId = sysPart.getPartId();
		}
		if (partId == null){
			throw new CheckedException("请传入料号id或料号");
		}
		Integer customerId = req.getCustomerId();
		SysCustomer byId = sysCustomerService.getById(customerId);
		if (byId == null){
			throw new CheckedException("当前客户不存在，请传入正确的客户id");
		}
		SysCustomerPartEntity sysCustomerPart = new SysCustomerPartEntity();
		sysCustomerPart.setTenantId(user.getTenantId().intValue());
		sysCustomerPart.setCustomerId(req.getCustomerId());
		sysCustomerPart.setPartId(partId);
		sysCustomerPart.setLevel(req.getLevel());
		this.check(sysCustomerPart);
		return save(sysCustomerPart);
	}

	private void check(SysCustomerPartEntity sysCustomerPart) {
		lambdaQuery()
				.eq(SysCustomerPartEntity::getCustomerId,sysCustomerPart.getCustomerId())
				.eq(SysCustomerPartEntity::getPartId,sysCustomerPart.getPartId())
				.oneOpt()
				.ifPresent(e -> {	throw new CheckedException("该客户料号已存在");});
	}
}