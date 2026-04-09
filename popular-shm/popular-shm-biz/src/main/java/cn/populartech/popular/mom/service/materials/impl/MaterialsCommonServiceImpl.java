package cn.populartech.popular.mom.service.materials.impl;


import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.materials.solder.*;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.enums.EnableEnum;
import cn.populartech.popular.mom.enums.materials.FeederStatusEnum;
import cn.populartech.popular.mom.enums.materials.PartStatusEnum;
import cn.populartech.popular.mom.enums.materials.PartTypeEnum;
import cn.populartech.popular.mom.enums.materials.WarnTypeEnum;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.mapper.materials.MaterialCommonMapper;
import cn.populartech.popular.mom.service.materials.MaterialsCommonService;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


import static cn.populartech.popular.mom.enums.materials.PartStatusEnum.F;
import static cn.populartech.popular.mom.enums.materials.PartStatusEnum.M;
import static cn.populartech.popular.mom.enums.materials.PartStatusEnum.O;
import static cn.populartech.popular.mom.enums.materials.PartStatusEnum.S;
import static cn.populartech.popular.mom.enums.materials.PartStatusEnum.U;
import static cn.populartech.popular.mom.enums.materials.PartStatusEnum.W;

@Service
@Slf4j
public class MaterialsCommonServiceImpl implements MaterialsCommonService {

    @Autowired
    private SysPartMapper partMapper;
    @Autowired
    private SysPartTypeMapper partTypeMapper;
    @Autowired
    private SysSolderSetupMapper solderSetupMapper;
    @Autowired
    private SysSolderSetupHtMapper solderSetupHtMapper;
    @Autowired
    private MaterialCommonMapper materialCommonMapper;
    @Autowired
    private GMaterialSolderMapper materialSolderMapper;
    @Autowired
    private GMaterialSolderHtMapper materialSolderHtMapper;
    @Autowired
    private SysPdlineMapper pdlineMapper;

    @Override
    public List<String> queryPartNoList(MaterialsSearchReq req) {
//        SysPartTypeEntity partType = this.getPartTypeByCode(req.getPartType());
//        LambdaQueryWrapper<SysPart> queryWrapper = new LambdaQueryWrapper<>();
//        if (StringUtils.isNotBlank(req.getPartNo())) {
//            queryWrapper.like(SysPart::getPartNo, req.getPartNo());
//        }
//        if(null != partType) {
//            queryWrapper.eq(SysPart::getPartType, partType.getPartTypeId());
//        }
//        List<SysPart> parts = partMapper.selectList(queryWrapper);
//        if (CollectionUtils.isNotEmpty(parts)) {
//            return parts.stream().map(SysPart::getPartNo).collect(Collectors.toList());
//        }
        return null;
    }

    @Override
    public R<MaterialsSetupResp> getMaterialsSetupInfo(MaterialsSearchReq req) {
        //1. 获取辅料信息
        SysPart part = this.getPartInfoByPartNo(req.getPartNo());
        if (Objects.isNull(part)) {
            return R.failed("party no don't exists");
        }
        //2. 获取辅料设置信息
        LambdaQueryWrapper<SysSolderSetup> setupWrapper = new LambdaQueryWrapper<>();
        setupWrapper.eq(SysSolderSetup::getSpId, part.getPartId());
        setupWrapper.eq(SysSolderSetup::getEnabled, EnableEnum.Y.getCode());
        SysSolderSetup setup = solderSetupMapper.selectOne(setupWrapper);
        MaterialsSetupResp resp = null;
        if (Objects.nonNull(setup)) {
            resp = new MaterialsSetupResp();
            BeanUtils.copyProperties(setup, resp);
            resp.setPartNo(part.getPartNo());
        }
        return R.ok(resp);
    }

    @Override
    @Transactional
    public R saveSetupInfo(MaterialsSetupReq req) {
        SysPart part = this.getPartInfoByPartNo(req.getPartNo());
        if (Objects.isNull(part)) {
            return R.failed("party no don't exists");
        }
        SysSolderSetup setup = null;
        if (Objects.nonNull(req.getSteupId())) {
            setup = solderSetupMapper.selectById(req.getSteupId());
        } else {
            LambdaQueryWrapper<SysSolderSetup> mQuery = new LambdaQueryWrapper<>();
            mQuery.eq(SysSolderSetup::getSpId,part.getPartId());
            mQuery.eq(SysSolderSetup::getEnabled, EnableEnum.Y.getCode());
            setup = solderSetupMapper.selectOne(mQuery);
        }
        SysSolderSetupHt setupHt = new SysSolderSetupHt();
        PopularUser user = SecurityUtils.getUser();
        if (Objects.isNull(setup)) {
            solderSetupMapper.insert(this.buildSysSolderSetup(req, setup, user, part));
            return R.ok();
        }
        BeanUtils.copyProperties(setup, setupHt);
//        setupHt.setSteupId(null);
        log.info("setup id :{}",setup.getSteupId());
        setupHt.setUpdateTime(LocalDateTime.now());
        setupHt.setUpdateUserid(user.getId().intValue());
        solderSetupHtMapper.insert(setupHt);
        solderSetupMapper.updateById(this.buildSysSolderSetup(req, setup, user, part));
        return R.ok();
    }

    @Override
    public R materialsProcess(MaterialSolderProcessReq req) {
        LambdaQueryWrapper<GMaterialSolder> mQuery = new LambdaQueryWrapper<>();
        mQuery.eq(GMaterialSolder::getPartId, req.getPartId());
        mQuery.eq(GMaterialSolder::getReelNo, req.getReelNo());
        GMaterialSolder materialSolder = materialSolderMapper.selectOne(mQuery);
        PopularUser user = SecurityUtils.getUser();
        String validMessage = this.valid(req,materialSolder);
        if(StringUtils.isNotBlank(validMessage)){
            return R.failed(validMessage);
        }
        if (Objects.isNull(materialSolder)) {
            log.info("material solder is null, partId :{}", req.getPartId());
            GMaterialSolder solder = this.buildGMaterial(req,null,user);
            materialSolderMapper.insert(solder);
            return R.ok();
        }
        GMaterialSolderHt solderHt = new GMaterialSolderHt();
        BeanUtils.copyProperties(materialSolder,solderHt);
        materialSolderHtMapper.insert(solderHt);
        GMaterialSolder solder = this.buildGMaterial(req,materialSolder,user);
        LambdaQueryWrapper<GMaterialSolder> update = new LambdaQueryWrapper<>();
        update.eq(GMaterialSolder::getReelNo,req.getReelNo());
        materialSolderMapper.update(solder,update);
        if (PartStatusEnum.R.getCode().equals(req.getCurrentStatus())) {
            materialCommonMapper.clearPdLine(req.getReelNo());
        }
        return R.ok();
    }

    private String valid(MaterialSolderProcessReq req,GMaterialSolder status){
        PartStatusEnum statusEnum = PartStatusEnum.getPartStatusEnum(req.getCurrentStatus());
        if(Objects.isNull(statusEnum)){
            return "错误的执行状态";
        }
        //报废的不能入冰库
        if(F.getCode().equals(req.getCurrentStatus())){
            if(Objects.nonNull(status) && S.getCode().equals(status.getCurrentStatus())){
                return "错误的执行状态,当前状态：" + PartStatusEnum.getPartStatusDesc(status.getCurrentStatus());
            }
        }
        if(PartStatusEnum.R.getCode().equals(req.getCurrentStatus())){
            if(Objects.nonNull(status) && S.getCode().equals(status.getCurrentStatus())){
                return "错误的执行状态,当前状态：" + PartStatusEnum.getPartStatusDesc(status.getCurrentStatus());
            }
        }
        //不是回温状态的不能搅拌
        if(M.getCode().equals(req.getCurrentStatus())){
            if(Objects.isNull(status)){
                return "错误的执行状态：当前未入库";
            }
            if(!W.getCode().equals(status.getCurrentStatus())){
                return "错误的执行状态,当前状态：" + PartStatusEnum.getPartStatusDesc(status.getCurrentStatus());
            }
        }
        return null;
    }

    @Deprecated
    private String processValid(MaterialSolderProcessReq req,GMaterialSolder solder){
        //1. 获取设置信息
        LambdaQueryWrapper<SysSolderSetup> mQuery = new LambdaQueryWrapper<>();
        mQuery.eq(SysSolderSetup::getEnabled,EnableEnum.Y.getCode());
        mQuery.eq(SysSolderSetup::getSpId,req.getPartId());
        SysSolderSetup setup = solderSetupMapper.selectOne(mQuery);
        if(Objects.isNull(setup)){
            return "未查询到辅料设置信息";
        }
        PartStatusEnum statusEnum = PartStatusEnum.getPartStatusEnum(req.getCurrentStatus());
        if(Objects.isNull(statusEnum)){
            return "辅料状态不存在";
        }
        //入冰库：初始状态
        if(F.equals(statusEnum)){
            if(!statusValid(solder,F)){
                return "该辅料状态不可入冰库";
            }
        //回温：入冰库后允许
        } else if (W.equals(statusEnum)) {
            if(!statusValid(solder,F)){
                return "该辅料状态不可回温";
            }
        //搅拌：回温后才允许，且回温时长要超过回温设置时间且告警类型非强制执行
        } else if (M.equals(statusEnum)) {
            if(!statusValid(solder,W)){
                return "该辅料状态不可回温";
            }
            LocalDateTime start = solder.getCurrentDataetime();
            LocalDateTime end = LocalDateTime.now();
            Duration dur= Duration.between(start, end);
            Integer wt = setup.getWaitTime();
            Integer cm = Math.toIntExact(dur.toMinutes());
            if(cm < wt && WarnTypeEnum.U.equals(WarnTypeEnum.getWarnType(setup.getWaitOption()))){
                return "该辅料回温时间不够，不允许执行搅拌";
            }
        //开封：搅拌后才允许，且搅拌时间要超过设置时间且告警类型非强制执行
        } else if (O.equals(statusEnum)) {
            if(!statusValid(solder,M)){
                return "该辅料状态不可开封";
            }
            LocalDateTime start = solder.getCurrentDataetime();
            LocalDateTime end = LocalDateTime.now();
            Duration dur= Duration.between(start, end);
            Integer wt = setup.getMixMin();
            Integer cm = Math.toIntExact(dur.toMinutes());
            if(cm < wt && WarnTypeEnum.U.equals(WarnTypeEnum.getWarnType(setup.getWaitOption()))){
                return "该辅料搅拌时间不够，不允许执行开封";
            }
        //上线：开封才允许，且开封时间不超过设置时间
        } else if(U.equals(statusEnum)){

        }
        return null;
    }

    private boolean statusValid(GMaterialSolder solder, PartStatusEnum... statusEnum) {
        if (Objects.isNull(solder)) {
            log.info("scrapers empty");
            return false;
        }
        List<String> codes = Arrays.stream(statusEnum).map(PartStatusEnum::getCode).collect(Collectors.toList());
        if (!codes.contains(solder.getCurrentStatus())) {
            log.info("scraper({}) status is {}",solder.getReelNo(),solder.getCurrentStatus());
            return false;
        }
        return true;
    }

    @Override
    public R<List<MaterialSearchListResp>> materialsSearch(MaterialsSearchReq req) {
        List<MaterialSearchListResp> resp;
        PartStatusEnum partStatusEnum = PartStatusEnum.getPartStatusEnum(req.getCurrentStatus());
        List<String> statusLimit =  new ArrayList<>();
        if(PartStatusEnum.F.equals(partStatusEnum)){
            resp = materialCommonMapper.queryFMaterialList(req);
        } else if(PartStatusEnum.S.equals(partStatusEnum)){
            resp = materialCommonMapper.queryMaterialList(req);
        } else if(PartStatusEnum.R.equals(partStatusEnum)){
            statusLimit.add(O.getCode());
            statusLimit.add(U.getCode());
            req.setStatusLimit(statusLimit);
            resp = materialCommonMapper.queryMaterialList(req);
        } else {
            if(Objects.nonNull(partStatusEnum) && StringUtils.isNotBlank(partStatusEnum.getParentStatus())){
                statusLimit.add(partStatusEnum.getParentStatus());
            }
            req.setStatusLimit(statusLimit);
            resp = materialCommonMapper.queryMaterialList(req);
        }
        if(CollectionUtils.isNotEmpty(resp)){
            for (MaterialSearchListResp m : resp) {
                m.setCurrentStatusDesc(PartStatusEnum.getPartStatusDesc(m.getCurrentStatus()));
                if(PartTypeEnum.HJ.getCode().equals(req.getPartType()) && M.getCode().equals(m.getCurrentStatus())){
                    m.setCurrentStatusDesc("发泡");
                }
            }

        }
        return R.ok(resp);
    }

    @Override
    public R<MaterialSolderStatusResp> materialsStatus(MaterialsSearchReq req) {
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyyMMdd");
        LambdaQueryWrapper<GMaterialSolder> mQuery = new LambdaQueryWrapper<>();
//        if(StringUtils.isNotBlank(req.getPartId())){
//            mQuery.eq(GMaterialSolder::getPartId, req.getPartId());
//        }
        if(StringUtils.isNotBlank(req.getReelNo())){
            mQuery.eq(GMaterialSolder::getReelNo,req.getReelNo());
        }
        GMaterialSolder materialSolder = materialSolderMapper.selectOne(mQuery);
        MaterialInfoDto materialInfoDto = materialCommonMapper.getMaterialByReelNo(req.getReelNo());
        if(Objects.isNull(materialInfoDto)){
            return R.failed("未查询到该条码数据");
        }
        if (Objects.isNull(materialSolder)) {
            MaterialSolderStatusResp resp = new MaterialSolderStatusResp();
            resp.setPartId(Integer.valueOf(materialInfoDto.getPartId()));
            resp.setReelNo(req.getReelNo());
            resp.setPartNo(materialInfoDto.getPartNo());
            resp.setDateCode(StringUtils.isBlank(materialInfoDto.getDateCode()) ?
                    null: LocalDate.parse(materialInfoDto.getDateCode(),df).atStartOfDay());
            return R.ok(resp);
        }
        MaterialSolderStatusResp resp = new MaterialSolderStatusResp();
        BeanUtils.copyProperties(materialSolder, resp);
        if (Objects.nonNull(materialSolder.getPdlineId())) {
            LambdaQueryWrapper<SysPdline> pdQuery = new LambdaQueryWrapper<>();
            pdQuery.eq(SysPdline::getPdlineId, materialSolder.getPdlineId());
            SysPdline pdline = pdlineMapper.selectOne(pdQuery);
            resp.setPdlineName(pdline.getPdlineName());
        }
        resp.setCurrentStatusDesc(PartStatusEnum.getPartStatusDesc(resp.getCurrentStatus()));
        if(PartTypeEnum.HJ.getCode().equals(req.getPartType()) && M.getCode().equals(resp.getCurrentStatus())){
            resp.setCurrentStatusDesc("发泡");
        }
        resp.setPartNo(materialInfoDto.getPartNo());
        if(Objects.isNull(resp.getDateCode()) && StringUtils.isNotBlank(materialInfoDto.getDateCode())){
            resp.setDateCode(LocalDate.parse(materialInfoDto.getDateCode(),df).atStartOfDay());
        }
        return R.ok(resp);
    }

    @Override
    public R<List<PdlineResp>> pdlineEnabledList() {
        LambdaQueryWrapper<SysPdline> pdQuery = new LambdaQueryWrapper<>();
        pdQuery.eq(SysPdline::getEnabled, EnableEnum.Y.getCode());
        List<SysPdline> pdline = pdlineMapper.selectList(pdQuery);
        List<PdlineResp> resp = new ArrayList<>();
        for (SysPdline sysPdline : pdline) {
            PdlineResp tmp = new PdlineResp();
            tmp.setPdlineId(sysPdline.getPdlineId());
            tmp.setPdlineName(sysPdline.getPdlineName());
            tmp.setEnabled(sysPdline.getEnabled());
            resp.add(tmp);
        }
        return R.ok(resp);
    }

    @Override
    public R<List<MaterialSolderProcessHistoryResp>> partProcessHtList(MaterialsSearchReq req) {
        List<MaterialSolderProcessHistoryResp> resp = materialCommonMapper.queryPartHtList(req);
        if(CollectionUtils.isNotEmpty(resp)){
            for (MaterialSolderProcessHistoryResp r : resp) {
                r.setCurrentStatusDesc(PartStatusEnum.getPartStatusDesc(r.getCurrentStatus()));
                if(PartTypeEnum.HJ.getCode().equals(req.getPartType()) && M.getCode().equals(r.getCurrentStatus())){
                    r.setCurrentStatusDesc("发泡");
                }
            }
        }
        return R.ok(resp);
    }

    private GMaterialSolder buildGMaterial(MaterialSolderProcessReq req, GMaterialSolder oldSolder,
                                                PopularUser user) {
        GMaterialSolder solder = new GMaterialSolder();

        if (Objects.isNull(oldSolder)) {
            solder = new GMaterialSolder();
            solder.setCreateTime(LocalDateTime.now());
            solder.setCreateUserid(user.getId().intValue());
            solder.setReelNo(req.getReelNo());
            solder.setPartId(req.getPartId());
        } else {
            BeanUtils.copyProperties(oldSolder, solder);
            solder.setLastStatus(oldSolder.getCurrentStatus());
            solder.setLastTime(oldSolder.getCurrentDataetime());
            solder.setLastUserid(oldSolder.getCurrentUserid());
            solder.setCreateTime(oldSolder.getCreateTime());
            solder.setCreateUserid(oldSolder.getCreateUserid());
        }

//
        solder.setCurrentStatus(req.getCurrentStatus());
        solder.setCurrentDataetime(LocalDateTime.now());
        solder.setCurrentUserid(user.getId().intValue());
        solder.setMemo(req.getMemo());
        if (F.getCode().equals(req.getCurrentStatus())) {
            solder.setDateCode(req.getDateCode());
        } else if (PartStatusEnum.U.getCode().equals(req.getCurrentStatus())) {
            solder.setPdlineId(req.getPdlineId());
        } else if (PartStatusEnum.R.getCode().equals(req.getCurrentStatus())) {
            solder.setReturnCount(req.getReturnCount() + 1);
            solder.setPdlineId(null);
        } else if (PartStatusEnum.W.getCode().equals(req.getCurrentStatus())) {
            solder.setTakeoutTime(LocalDateTime.now());
            solder.setTakeoutUserid(user.getId().intValue());
        } else if (PartStatusEnum.O.getCode().equals(req.getCurrentStatus())) {
//            solder.setMixMin(oldSolder.get);
            solder.setOpened(EnableEnum.Y.getCode());
            solder.setOpenTime(LocalDateTime.now());
            solder.setOpenUserid(user.getId().intValue());
        }
        solder.setTenantId(user.getTenantId().intValue());
        return solder;
    }

    /**
     * 构造辅料实体
     *
     * @param req   请求入参
     * @param setup 设置信息
     * @param user  用户信息
     * @param part  辅料信息
     * @return
     */
    private SysSolderSetup buildSysSolderSetup(MaterialsSetupReq req, SysSolderSetup setup,
                                               PopularUser user, SysPart part) {
        if (Objects.isNull(setup)) {
            setup = new SysSolderSetup();
            setup.setCreateTime(LocalDateTime.now());
            setup.setCreateUserid(user.getId().intValue());
            setup.setSpId(part.getPartId());
            setup.setEnabled(EnableEnum.Y.getCode());
        }
        setup.setWaitTime(req.getWaitTime());
        setup.setWaitOption(req.getWaitOption());
        setup.setDatecodeOption(req.getDatecodeOption());
        setup.setReturnCount(req.getReturnCount());
        setup.setReturnOption(req.getReturnOption());
        setup.setMountTime(req.getMountTime());
        setup.setMountOption(req.getMountOption());
        setup.setUnmountOption(req.getUnmountOption());
        setup.setUnmountTime(req.getUnmountTime());
        setup.setMixMin(req.getMixMin());
        setup.setMixOption(req.getMixOption());
        setup.setUpdateTime(LocalDateTime.now());
        setup.setUpdateUserid(user.getId().intValue());
        setup.setTenantId(user.getTenantId().intValue());
        return setup;
    }

    private SysPart getPartInfoByPartNo(String partNo) {
        LambdaQueryWrapper<SysPart> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysPart::getPartNo, partNo);
        return partMapper.selectOne(queryWrapper);
    }

    private SysPartTypeEntity getPartTypeByCode(String partyTypeCode) {
        LambdaQueryWrapper<SysPartTypeEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysPartTypeEntity::getCode, partyTypeCode);
        return partTypeMapper.selectOne(queryWrapper);
    }
}
