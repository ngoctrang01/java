package cn.populartech.popular.mom.controller;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.VO.gQcLot.TypeAndItemReqVo;
import cn.populartech.popular.mom.VO.gQcLot.TypeAndItemSaveReqVo;
import cn.populartech.popular.mom.VO.gQcLot.*;
import cn.populartech.popular.mom.service.GQcLotService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gQcLot")
@Tag(description = "品质检验",name = "品质检验")
public class GQcLotController {

    @Autowired
    private GQcLotService gQcLotService;

    @Operation(summary = "品质检验列表")
    @PostMapping("/pageList")
    @Inner(value = false)
    public R<Page<GQcLotPageRespVo>> pageList(@RequestBody GQcLotPageReqVo req) {
        Page<GQcLotPageRespVo> page = gQcLotService.pageList(req);
        return R.ok(page);
    }

    @Operation(summary = "品质检验按钮")
    @PostMapping("/qualityInspect/{lotNo}")
    @Inner(value = false)
    public R<QualityInspectRespVo> qualityInspect(@PathVariable String lotNo) {
        QualityInspectRespVo resp = gQcLotService.qualityInspect(lotNo);
        return R.ok(resp);
    }

    @Operation(summary = "扫描sn码得到结果")
    @PostMapping("/getTypeItemBySn")
    @Inner(value = false)
    public R<TypeAndItemRespVo> getTypeItemBySn(@RequestBody @Validated TypeAndItemReqVo req) {
        TypeAndItemRespVo vo = gQcLotService.getTypeItemBySn(req);
        return R.ok(vo);
    }

    @Operation(summary = "保存检验记录")
    @PostMapping("/saveTypeItemBySn")
    @Inner(value = false)
    public R<Void> saveTypeItemBySn(@RequestBody @Validated TypeAndItemSaveReqVo req) {
        gQcLotService.saveTypeItemBySn(req);
        return R.ok();
    }

    @Operation(summary = "批次允收按钮")
    @PostMapping("/batchAcceptable")
    @Inner(value = false)
    public R<Void> batchAcceptable(@RequestBody @Validated BatchInspectReqVo req) {
        gQcLotService.batchAcceptable(req);
        return R.ok();
    }

    @Operation(summary = "批次批退按钮")
    @PostMapping("/batchBatchReturn")
    @Inner(value = false)
    public R<Void> batchBatchReturn(@RequestBody @Validated BatchInspectReqVo req) {
        gQcLotService.batchBatchReturn(req);
        return R.ok();
    }

    @Operation(summary = "大项允收按钮")
    @PostMapping("/typeAcceptable")
    @Inner(value = false)
    public R<Void> typeAcceptable(@RequestBody @Validated TypeInspectReqVo req) {
        gQcLotService.typeAcceptable(req);
        return R.ok();
    }

    @Operation(summary = "大项批退按钮")
    @PostMapping("/typeBatchReturn")
    @Inner(value = false)
    public R<Void> typeBatchReturn(@RequestBody @Validated TypeInspectReqVo req) {
        gQcLotService.typeBatchReturn(req);
        return R.ok();
    }

    @Operation(summary = "检验批号下拉")
    @GetMapping("/pullDown/{lotNo}")
    @Inner(value = false)
    public R<List<String>> pullDown(@PathVariable String lotNo) {
        List<String> res = gQcLotService.pullDown(lotNo);
        return R.ok(res);
    }

    @Operation(summary = "根据批号得到所有sn下拉")
    @GetMapping("/pullDownSnByLotNo/{lotNo}")
    @Inner(value = false)
    public R<List<String>> pullDownSnByLotNo(@PathVariable String lotNo) {
        List<String> res = gQcLotService.pullDownSnByLotNo(lotNo);
        return R.ok(res);
    }

}
