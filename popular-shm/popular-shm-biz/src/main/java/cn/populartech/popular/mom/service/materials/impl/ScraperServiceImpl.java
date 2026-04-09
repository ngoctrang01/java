package cn.populartech.popular.mom.service.materials.impl;


import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperInfoResp;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperListReq;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperProcessReq;
import cn.populartech.popular.mom.entity.SysScraper;
import cn.populartech.popular.mom.entity.SysScraperHt;
import cn.populartech.popular.mom.enums.EnableEnum;
import cn.populartech.popular.mom.enums.materials.ScraperStatusEnum;
import cn.populartech.popular.mom.mapper.SysScraperHtMapper;
import cn.populartech.popular.mom.mapper.SysScraperMapper;
import cn.populartech.popular.mom.service.materials.ScraperService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.populartech.popular.mom.enums.materials.ScraperStatusEnum.C;
import static cn.populartech.popular.mom.enums.materials.ScraperStatusEnum.I;
import static cn.populartech.popular.mom.enums.materials.ScraperStatusEnum.P;

@Service
@Slf4j
public class ScraperServiceImpl implements ScraperService {

    @Autowired
    private SysScraperMapper scraperMapper;
    @Autowired
    private SysScraperHtMapper scraperHtMapper;

    @Override
    public R<List<ScraperInfoResp>> scraperList(ScraperListReq req) {
        LambdaQueryWrapper<SysScraper> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysScraper::getEnabled, EnableEnum.Y.getCode());
        if (StringUtils.isNotBlank(req.getScraperCode())) {
            queryWrapper.eq(SysScraper::getScraperCode, req.getScraperCode());
        }
        if (StringUtils.isNotBlank(req.getStatus())) {
            queryWrapper.eq(SysScraper::getStatus, req.getStatus());
        }
        List<SysScraper> scrapers = scraperMapper.selectList(queryWrapper);
        if (CollectionUtils.isEmpty(scrapers)) {
            return R.ok();
        }
        List<ScraperInfoResp> resp = new ArrayList<>();
        for (SysScraper scraper : scrapers) {
            ScraperInfoResp temp = new ScraperInfoResp();
            BeanUtils.copyProperties(scraper, temp);
            temp.setStatusDesc(ScraperStatusEnum.getStatusDesc(scraper.getStatus()));
            resp.add(temp);
        }
        return R.ok(resp);
    }

    @Override
    public R scraperValid(ScraperListReq req) {
        LambdaQueryWrapper<SysScraper> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysScraper::getScraperCode, req.getScraperCode());
        SysScraper scraper = scraperMapper.selectOne(queryWrapper);
        if (Objects.isNull(scraper)) {
//            return R.failed("the scraper don't exist");
            return R.failed("刮刀不存在");
        }
        if (Objects.isNull(scraper.getMinFlatness())) {
//            return R.failed("the scraper's min flatness is empty");
            return R.failed("刮刀最小平整度为空");
        }
        if (Objects.isNull(scraper.getMaxFlatness())) {
//            return R.failed("the scraper's max flatness is empty");
            return R.failed("刮刀最大平整度为空");
        }
        if (!between(scraper.getMinFlatness(), scraper.getMaxFlatness(), req.getFlatness())) {
//            return R.failed("the scraper's flatness don't between min and max");
            return R.failed("刮刀平整度超出范围");
        }
        return R.ok();
    }

    private boolean between(Double min, Double max, Double value) {
        if (value > min && value < max) {
            return true;
        } else {
            return false;
        }

    }

    @Override
    @Transactional
    public R<List<ScraperInfoResp>> scraperProcess(ScraperProcessReq req) {
        List<SysScraper> scrapers = null;
        if (CollectionUtils.isNotEmpty(req.getScraperId())) {
            scrapers = scraperMapper.selectBatchIds(req.getScraperId());
        } else if (CollectionUtils.isNotEmpty(req.getScraperCode())) {
            LambdaQueryWrapper<SysScraper> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.in(SysScraper::getScraperCode, req.getScraperCode());
            scrapers = scraperMapper.selectList(queryWrapper);
        }
        if (CollectionUtils.isEmpty(scrapers)) {
            log.info("scraper's collection is empty");
            return R.failed("刮刀不存在");
        }
        if (P.getCode().equals(req.getStatus())) {
            if (!validFlatness(scrapers, req)) {
                return R.failed("平整度校验失败");
            }
        }
        String validMsg = this.processValid(req,scrapers);
        if(StringUtils.isNotBlank(validMsg)){
            return R.failed(validMsg);
        }
        PopularUser user = SecurityUtils.getUser();
        for (SysScraper scraper : scrapers) {
            SysScraperHt scraperHt = new SysScraperHt();
            BeanUtils.copyProperties(scraper, scraperHt);
            scraperHtMapper.insert(scraperHt);
            scraper.setStatus(req.getStatus());
            if (StringUtils.isNotBlank(req.getScraperDesc())) {
                scraper.setScraperDesc(req.getScraperDesc());
            }
            if (P.getCode().equals(req.getStatus())) {
                scraper.setUsedCount(scraper.getUsedCount() + 1);
                scraper.setFlatness(req.getFlatness());
            }
            scraper.setUpdateUserid(user.getId().intValue());
            scraper.setUpdateTime(LocalDateTime.now());
            scraperMapper.updateById(scraper);
        }
        return R.ok(buildScraperResp(scrapers));
    }

    private String processValid(ScraperProcessReq req, List<SysScraper> scrapers) {
        ScraperStatusEnum statusEnum = ScraperStatusEnum.getStatusEnum(req.getStatus());
        if (Objects.isNull(statusEnum)) {
            return "error status";
        }
        //领用状态校验：只有在库状态可以领用
        //归还状态校验：只有领用状态和清洗状态允许归还
        //清洗状态校验：不是在库的都能清洗
        if (P.equals(statusEnum)) {
            if(!statusValid(scrapers,I,ScraperStatusEnum.R)){
//                return "I status error";
                return "刮刀状态不可领用";
            }
        } else if (ScraperStatusEnum.R.equals(statusEnum)){
            if(!statusValid(scrapers,P,C)){
//                return "R status error";
                return "刮刀状态不可归还";
            }
        } else if (C.equals(statusEnum)) {
            if(statusUnValid(scrapers,I)){
                return "刮刀状态不可清洗";
            }
        }
        return null;
    }

    private boolean statusValid(List<SysScraper> scrapers, ScraperStatusEnum... statusEnum) {
        if (CollectionUtils.isEmpty(scrapers)) {
            log.info("scrapers empty");
            return false;
        }
        List<String> codes = Arrays.stream(statusEnum).map(ScraperStatusEnum::getCode).collect(Collectors.toList());
        for (SysScraper scraper : scrapers) {
            if (!codes.contains(scraper.getStatus())) {
                log.info("scraper({}) status is {}",scraper.getScraperCode(),scraper.getStatus());
                return false;
            }
        }
        return true;
    }

    private boolean statusUnValid(List<SysScraper> scrapers, ScraperStatusEnum... statusEnum) {
        if (CollectionUtils.isEmpty(scrapers)) {
            log.info("scrapers empty");
            return true;
        }
        List<String> codes = Arrays.stream(statusEnum).map(ScraperStatusEnum::getCode).collect(Collectors.toList());
        for (SysScraper scraper : scrapers) {
            if (codes.contains(scraper.getStatus())) {
                log.info("scraper({}) status is {}",scraper.getScraperCode(),scraper.getStatus());
                return true;
            }
        }
        return false;
    }

    private List<ScraperInfoResp> buildScraperResp(List<SysScraper> scrapers) {
        List<ScraperInfoResp> resp = new ArrayList<>();
        for (SysScraper scraper : scrapers) {
            ScraperInfoResp temp = new ScraperInfoResp();
            BeanUtils.copyProperties(scraper, temp);
            temp.setStatusDesc(ScraperStatusEnum.getStatusDesc(scraper.getStatus()));
            resp.add(temp);
        }
        return resp;
    }

    private boolean validFlatness(List<SysScraper> scrapers, ScraperProcessReq req) {
        for (SysScraper scraper : scrapers) {
            if (Objects.isNull(scraper)) {
                return false;
            }
            if (Objects.isNull(scraper.getMinFlatness())) {
                return false;
            }
            if (Objects.isNull(scraper.getMaxFlatness())) {
                return false;
            }
            if (!between(scraper.getMinFlatness(), scraper.getMaxFlatness(), req.getFlatness())) {
                return false;
            }
        }
        return true;
    }
}
