package cn.populartech.popular.mom.service.materials.impl;


import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.materials.stencil.*;
import cn.populartech.popular.mom.entity.SysStencil;
import cn.populartech.popular.mom.entity.SysStencilHt;
import cn.populartech.popular.mom.enums.EnableEnum;
import cn.populartech.popular.mom.enums.materials.FeederStatusEnum;
import cn.populartech.popular.mom.enums.materials.StencilStatusEnum;
import cn.populartech.popular.mom.mapper.SysStencilHtMapper;
import cn.populartech.popular.mom.mapper.SysStencilMapper;
import cn.populartech.popular.mom.service.materials.StencilService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.populartech.popular.mom.enums.materials.StencilStatusEnum.I;
import static cn.populartech.popular.mom.enums.materials.StencilStatusEnum.C;
import static cn.populartech.popular.mom.enums.materials.StencilStatusEnum.P;


@Service
@Slf4j
public class StencilServiceImpl implements StencilService {

    @Autowired
    private SysStencilMapper stencilMapper;
    @Autowired
    private SysStencilHtMapper stencilHtMapper;

    @Override
    public R<StencilInfoResp> getStencilInfo(StencilInfoReq req) {
        LambdaQueryWrapper<SysStencil> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysStencil::getStencilCode, req.getStencilCode());
        SysStencil stencil = stencilMapper.selectOne(queryWrapper);
        if (Objects.isNull(stencil)) {
            return R.ok();
        }
        StencilInfoResp resp = new StencilInfoResp();
        BeanUtils.copyProperties(stencil, resp);
        resp.setStatusDesc(StencilStatusEnum.getStatusDesc(resp.getStatus()));
        return R.ok(resp);
    }

    @Override
    public R stencilValid(StencilValidReq req) {
        LambdaQueryWrapper<SysStencil> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysStencil::getStencilCode, req.getStencilCode());
        queryWrapper.eq(SysStencil::getEnabled, EnableEnum.Y.getCode());
        SysStencil stencil = stencilMapper.selectOne(queryWrapper);
        if (Objects.isNull(stencil)) {
            return R.failed("未找到钢网，请检查编号");
        }
        if (StringUtils.isBlank(stencil.getCellMin())) {
            return R.failed("未查询到最小张力值");
        }
        if (StringUtils.isBlank(stencil.getCellMax())) {
            return R.failed("未查询到最大张力值");
        }
        Integer min = Integer.valueOf(stencil.getCellMin());
        Integer max = Integer.valueOf(stencil.getCellMax());
        if (!between(min, max, req.getACell())) {
            return R.failed("张力点1不在合理的范围内(" + min + "- " + max + ")");
        }
        if (!between(min, max, req.getBCell())) {
            return R.failed("张力点2不在合理的范围内(" + min + "- " + max + ")");
        }
        if (!between(min, max, req.getCCell())) {
            return R.failed("张力点3不在合理的范围内(" + min + "- " + max + ")");
        }
        if (!between(min, max, req.getDCell())) {
            return R.failed("张力点4不在合理的范围内(" + min + "- " + max + ")");
        }
        if (!between(min, max, req.getECell())) {
            return R.failed("张力点5不在合理的范围内(" + min + "- " + max + ")");
        }
        return R.ok();
    }

    private boolean between(Integer min, Integer max, Integer value) {
        if (value >= min && value <= max) {
            return true;
        } else {
            return false;
        }

    }

    @Override
    public R<List<StencilListInfoResp>> stencilList(StencilListReq req) {
        LambdaQueryWrapper<SysStencil> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysStencil::getEnabled, EnableEnum.Y.getCode());
        if (StringUtils.isNotBlank(req.getStencilCode())) {
            queryWrapper.eq(SysStencil::getStencilCode, req.getStencilCode());
        }
        if (StringUtils.isNotBlank(req.getStatus())) {
            queryWrapper.eq(SysStencil::getStatus, req.getStatus());
        }
        List<SysStencil> stencils = stencilMapper.selectList(queryWrapper);
        if (CollectionUtils.isEmpty(stencils)) {
            log.info("query stencil is empty");
            return R.ok();
        }
        List<StencilListInfoResp> resp = buildListResp(stencils);
        return R.ok(resp);
    }

    @Override
    public R<List<StencilInfoResp>> stencilProcess(StencilProcessReq req) {
        List<SysStencil> stencils = null;
        if (CollectionUtils.isNotEmpty(req.getStencilId())) {
            stencils = stencilMapper.selectBatchIds(req.getStencilId());
        } else if (CollectionUtils.isNotEmpty(req.getStencilCode())) {
            LambdaQueryWrapper<SysStencil> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.in(SysStencil::getStencilCode, req.getStencilCode());
            stencils = stencilMapper.selectList(queryWrapper);
        }
        if (CollectionUtils.isEmpty(stencils)) {
            log.info("feeder's collection is empty");
            return R.failed("钢网不存在，请检查编码");
        }
        //领用时校验张力点
        if (P.getCode().equals(req.getStatus())) {
            if (!validCell(req, stencils)) {
                return R.failed("张力点不在合理范围，请检查");
            }
        }
        //更改状态需要校验
        String validMsg = this.processValid(req,stencils);
        if(StringUtils.isNotBlank(validMsg)){
            return R.failed(validMsg);
        }
        PopularUser user = SecurityUtils.getUser();
        for (SysStencil stencil : stencils) {
            SysStencilHt sysStencilHt = new SysStencilHt();
            BeanUtils.copyProperties(stencil, sysStencilHt);
            stencilHtMapper.insert(sysStencilHt);
            stencil.setStatus(req.getStatus());
            if (P.getCode().equals(req.getStatus())) {
                stencil.setUsedCount(stencil.getUsedCount() + 1);
                stencil.setACell(req.getACell() + "");
                stencil.setBCell(req.getBCell() + "");
                stencil.setCCell(req.getCCell() + "");
                stencil.setDCell(req.getDCell() + "");
                stencil.setECell(req.getECell() + "");
            }
            if (StringUtils.isNotBlank(req.getStencilDesc())) {
                stencil.setStencilDesc(req.getStencilDesc());
            }
            stencil.setUpdateUserid(user.getId().intValue());
            stencil.setUpdateTime(LocalDateTime.now());
            stencilMapper.updateById(stencil);
        }
        return R.ok(buildInfoResp(stencils));
    }


    private String processValid(StencilProcessReq req, List<SysStencil> stencils) {
        StencilStatusEnum statusEnum = StencilStatusEnum.getStatusEnum(req.getStatus());
        if (Objects.isNull(statusEnum)) {
            return "error status";
        }
        //领用状态校验：只有在库状态可以领用
        //归还状态校验：只有领用状态和清洗状态允许归还
        //清洗状态校验：不是在库的都能清洗
        if (P.equals(statusEnum)) {
            if(!statusValid(stencils,I,StencilStatusEnum.R)){
                return "当前状态不可领用：" + StencilStatusEnum.getStatusDesc(stencils.get(0).getStatus());
            }
        } else if (StencilStatusEnum.R.equals(statusEnum)){
            if(!statusValid(stencils,P,C)){
                return "当前状态不可归还：" + StencilStatusEnum.getStatusDesc(stencils.get(0).getStatus());
            }
        } else if (C.equals(statusEnum)) {
            if(statusUnValid(stencils,I)){
                return "当前状态不可清洗：" + StencilStatusEnum.getStatusDesc(stencils.get(0).getStatus());
            }
        }
        return null;
    }

    private boolean statusValid(List<SysStencil> stencils, StencilStatusEnum... statusEnum) {
        if (CollectionUtils.isEmpty(stencils)) {
            log.info("stencils empty");
            return false;
        }
        List<String> codes = Arrays.stream(statusEnum).map(StencilStatusEnum::getCode).collect(Collectors.toList());
        for (SysStencil stencil : stencils) {
            if (!codes.contains(stencil.getStatus())) {
                log.info("stencils({}) status is {}",stencil.getStencilCode(),stencil.getStatus());
                return false;
            }
        }
        return true;
    }

    private boolean statusUnValid(List<SysStencil> stencils, StencilStatusEnum... statusEnum) {
        if (CollectionUtils.isEmpty(stencils)) {
            log.info("stencils empty");
            return true;
        }
        List<String> codes = Arrays.stream(statusEnum).map(StencilStatusEnum::getCode).collect(Collectors.toList());
        for (SysStencil stencil : stencils) {
            if (codes.contains(stencil.getStatus())) {
                log.info("stencils({}) status is {}",stencil.getStencilCode(),stencil.getStatus());
                return true;
            }
        }
        return false;
    }

    private List<StencilInfoResp> buildInfoResp(List<SysStencil> stencils) {
        List<StencilInfoResp> resp = new ArrayList<>();
        for (SysStencil stencil : stencils) {
            StencilInfoResp temp = new StencilInfoResp();
            BeanUtils.copyProperties(stencil, temp);
            temp.setStatusDesc(StencilStatusEnum.getStatusDesc(stencil.getStatus()));
            resp.add(temp);
        }
        return resp;
    }

    private List<StencilListInfoResp> buildListResp(List<SysStencil> stencils) {
        List<StencilListInfoResp> resp = new ArrayList<>();
        for (SysStencil stencil : stencils) {
            StencilListInfoResp temp = new StencilListInfoResp();
            BeanUtils.copyProperties(stencil, temp);
            temp.setStatusDesc(StencilStatusEnum.getStatusDesc(stencil.getStatus()));
            resp.add(temp);
        }
        return resp;
    }

    private boolean validCell(StencilProcessReq req, List<SysStencil> stencils) {
        for (SysStencil stencil : stencils) {
            Integer min = Integer.valueOf(stencil.getCellMin());
            Integer max = Integer.valueOf(stencil.getCellMax());
            if (!between(min, max, req.getACell())) {
                return false;
            }
            if (!between(min, max, req.getBCell())) {
                return false;
            }
            if (!between(min, max, req.getCCell())) {
                return false;
            }
            if (!between(min, max, req.getDCell())) {
                return false;
            }
            if (!between(min, max, req.getECell())) {
                return false;
            }
        }
        return true;
    }
}
