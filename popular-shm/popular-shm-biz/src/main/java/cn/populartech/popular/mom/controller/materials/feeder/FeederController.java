package cn.populartech.popular.mom.controller.materials.feeder;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.feeder.FeederInfoResp;
import cn.populartech.popular.mom.dto.materials.feeder.FeederListReq;
import cn.populartech.popular.mom.dto.materials.feeder.FeederMaintainQueryReq;
import cn.populartech.popular.mom.dto.materials.feeder.FeederProcessReq;
import cn.populartech.popular.mom.dto.materials.feeder.FeederQueryReq;
import cn.populartech.popular.mom.dto.materials.feeder.FeederTypeResp;
import cn.populartech.popular.mom.service.materials.FeederService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/materials/feeder")
@Tag(description = "feeder", name = "飞达管理")
public class FeederController {

    @Autowired
    private FeederService feederService;

    @PostMapping("/info")
    @Operation(summary = "飞达信息", description = "飞达信息")
    public R<List<FeederInfoResp>> feederInfo(@RequestBody FeederQueryReq req) {
        return feederService.getFeederInfo(req);
    }

    @PostMapping("/list")
    @Operation(summary = "飞达列表", description = "飞达信息")
    public R<List<FeederInfoResp>> feederInfo(@RequestBody FeederListReq req) {
        return feederService.queryFeederInfo(req);
    }

    @PostMapping("/maintain/info")
    @Operation(summary = "飞达保养信息", description = "飞达保养信息")
    public R<List<FeederInfoResp>> feederMaintainInfo(@RequestBody FeederMaintainQueryReq req) {
        return feederService.getFeederMaintainInfo(req);
    }

    @PostMapping("/process")
    @Operation(summary = "飞达执行", description = "飞达执行")
    public R<List<FeederInfoResp>> feederProcess(@RequestBody FeederProcessReq req) {
        return feederService.feederProcess(req);
    }

    @GetMapping("/typeList")
    @Operation(summary = "飞达类型列表", description = "飞达类型列表")
    public R<List<FeederTypeResp>> feedertypeList() {
        return feederService.feederTypeList();
    }
}
