package cn.populartech.popular.mom.controller.materials.scraper;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperInfoResp;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperListReq;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperProcessReq;
import cn.populartech.popular.mom.dto.materials.stencil.*;
import cn.populartech.popular.mom.service.materials.ScraperService;
import cn.populartech.popular.mom.service.materials.StencilService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/materials/scraper")
@Tag(description = "scraper", name = "刮刀管理")
public class ScraperController {

    @Autowired
    private ScraperService scraperService;

    @PostMapping("/list")
    @Operation(summary = "刮刀列表查询", description = "刮刀列表查询")
    public R<List<ScraperInfoResp>> scraperList(@RequestBody ScraperListReq req) {
        return scraperService.scraperList(req);
    }

    @PostMapping("/process")
    @Operation(summary = "刮刀执行", description = "刮刀执行")
    public R<List<ScraperInfoResp>> scraperProcess(@RequestBody ScraperProcessReq req) {
        return scraperService.scraperProcess(req);
    }

    @PostMapping("/valid")
    @Operation(summary = "刮刀校验", description = "刮刀校验")
    public R scraperValid(@RequestBody ScraperListReq req) {
        return scraperService.scraperValid(req);
    }
}
