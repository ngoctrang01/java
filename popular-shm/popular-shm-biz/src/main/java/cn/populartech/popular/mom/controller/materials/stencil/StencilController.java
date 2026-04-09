package cn.populartech.popular.mom.controller.materials.stencil;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.feeder.FeederTypeResp;
import cn.populartech.popular.mom.dto.materials.stencil.*;
import cn.populartech.popular.mom.entity.SysStencil;
import cn.populartech.popular.mom.service.materials.StencilService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/materials/stencil")
@Tag(description = "stencil", name = "钢网管理")
public class StencilController {

    @Autowired
    private StencilService stencilService;

    @PostMapping("/info")
    @Operation(summary = "钢网信息查询", description = "钢网信息查询")
    public R<StencilInfoResp> stencilInfo(@RequestBody StencilInfoReq req) {
        return stencilService.getStencilInfo(req);
    }

    @PostMapping("/list")
    @Operation(summary = "钢网列表查询", description = "钢网列表查询")
    public R<List<StencilListInfoResp>> stencilList(@RequestBody StencilListReq req) {
        return stencilService.stencilList(req);
    }

    @PostMapping("/process")
    @Operation(summary = "钢网执行", description = "钢网执行")
    public R<List<StencilInfoResp>> stencilProcess(@RequestBody StencilProcessReq req) {
        return stencilService.stencilProcess(req);
    }

    @PostMapping("/valid")
    @Operation(summary = "钢网校验", description = "钢网校验")
    public R stenciltypeList(@RequestBody StencilValidReq req) {
        return stencilService.stencilValid(req);
    }
}
