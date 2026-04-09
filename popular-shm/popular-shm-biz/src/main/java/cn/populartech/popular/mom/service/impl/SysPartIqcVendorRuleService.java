/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */
package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.exception.BusinessException;
import cn.populartech.popular.mom.VO.gSnStatus.PartIqcCopySysPartReqVo;
import cn.populartech.popular.mom.entity.SysPart;
import cn.populartech.popular.mom.entity.SysPartIqcTestitemEntity;
import cn.populartech.popular.mom.entity.SysPartIqcTesttypeEntity;
import cn.populartech.popular.mom.entity.SysPartIqcVendorRuleEntity;
import cn.populartech.popular.mom.mapper.SysPartIqcVendorRuleMapper;
import cn.populartech.popular.mom.service.SysPartService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * IQC测试项目管理
 *
 * @author mojianyue
 * @date 2023-04-24 15:43:29
 */
@Service
public class SysPartIqcVendorRuleService extends ServiceImpl<SysPartIqcVendorRuleMapper, SysPartIqcVendorRuleEntity> {

    @Autowired
    private SysPartIqcTestitemServiceImpl partIqcTestitemService;

    @Autowired
    private SysPartIqcTesttypeServiceImpl testtypeService;

    @Autowired
    private SysPartService sysPartService;


    @Transactional(rollbackFor = Exception.class)
    public void copySysPart(PartIqcCopySysPartReqVo req) {
        SysPart part1 = sysPartService.getById(req.getOldSysPartId());
        SysPart part2 = sysPartService.getById(req.getNewSysPartId());
        if (part1 == null || part2 == null) {
            throw new BusinessException("不存在该料号");
        }
        SysPartIqcVendorRuleEntity old = this.lambdaQuery()
                .eq(SysPartIqcVendorRuleEntity::getPartId, req.getOldSysPartId()).list().get(0);
        SysPartIqcVendorRuleEntity newEntity = new SysPartIqcVendorRuleEntity();
        //更新主表
        newEntity.setProcessId(old.getProcessId());
        newEntity.setSamplingRuleId(old.getSamplingRuleId());
        newEntity.setSamplingId(old.getSamplingId());
        newEntity.setPartId(req.getNewSysPartId());
        this.save(newEntity);
        //更新子表
        List<SysPartIqcTesttypeEntity> testtypeEntities = testtypeService.lambdaQuery().
                eq(SysPartIqcTesttypeEntity::getRecid, old.getRecid()).list();
        if (CollectionUtils.isEmpty(testtypeEntities)) {
            return;
        }
        //复制大项
        List<SysPartIqcTesttypeEntity> collect = testtypeEntities.stream().map(e -> {
            SysPartIqcTesttypeEntity testtypeEntity = new SysPartIqcTesttypeEntity();
            testtypeEntity.setTenantId(e.getTenantId());
            testtypeEntity.setItemTypeId(e.getItemTypeId());
            testtypeEntity.setSamplingId(e.getSamplingId());
            testtypeEntity.setRecid(newEntity.getRecid());
            testtypeEntity.setEnabled(e.getEnabled());
            return testtypeEntity;
        }).collect(Collectors.toList());
        testtypeService.saveBatch(collect);
        //复制小项
        List<SysPartIqcTestitemEntity> list = partIqcTestitemService.lambdaQuery()
                .eq(SysPartIqcTestitemEntity::getRecid, old.getRecid()).list();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        List<SysPartIqcTestitemEntity> collect1 = list.stream().map(e -> {
            SysPartIqcTestitemEntity entity = new SysPartIqcTestitemEntity();
            entity.setRecid(newEntity.getRecid());
            entity.setItemTypeId(e.getItemTypeId());
            entity.setItemId(e.getItemId());
            entity.setEnabled(e.getEnabled());
            entity.setUpperLimit(e.getUpperLimit());
            entity.setLowerLimit(e.getLowerLimit());
            entity.setMiddleLimit(e.getMiddleLimit());
            entity.setUpperControlLimit(e.getUpperControlLimit());
            entity.setLowerControlLimit(e.getLowerControlLimit());
            entity.setUnit(e.getUnit());
            entity.setSortIndex(e.getSortIndex());
            entity.setTenantId(e.getTenantId());
            return entity;
        }).collect(Collectors.toList());
        partIqcTestitemService.saveBatch(collect1);
    }
}