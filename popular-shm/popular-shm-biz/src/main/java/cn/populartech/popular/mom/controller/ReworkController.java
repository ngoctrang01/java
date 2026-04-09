package cn.populartech.popular.mom.controller;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.VO.rework.ClearSnRelateReqVo;
import cn.populartech.popular.mom.VO.rework.GSnReworkRespVo;
import cn.populartech.popular.mom.service.ReWorkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rework")
@Tag(description = "重工",name = "重工")
public class ReworkController {

    @Autowired
    private ReWorkService reWorkService;

    @Operation(summary = "根据抽验批号查sn")
    @GetMapping("/getSnByLotNo/{lotNo}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnByLotNo(@PathVariable String lotNo) {
        List<GSnReworkRespVo> res = reWorkService.getSnByLotNo(lotNo);
        return R.ok(res);
    }

    @Operation(summary = "根据工单查sn")
    @GetMapping("/getSnByWorkOrder/{workOrder}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnByWorkOrder(@PathVariable String workOrder) {
        List<GSnReworkRespVo> res = reWorkService.getSnByWorkOrder(workOrder);
        return R.ok(res);
    }

    @Operation(summary = "根据栈板号查sn")
    @GetMapping("/getSnByPalletNo/{palletNo}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnByPalletNo(@PathVariable String palletNo) {
        List<GSnReworkRespVo> res = reWorkService.getSnByPalletNo(palletNo);
        return R.ok(res);
    }

    @Operation(summary = "根据箱号查sn")
    @GetMapping("/getSnByCartonNo/{cartonNo}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnByCartonNo(@PathVariable String cartonNo) {
        List<GSnReworkRespVo> res = reWorkService.getSnByCartonNo(cartonNo);
        return R.ok(res);
    }

    @Operation(summary = "根据彩盒号查sn")
    @GetMapping("/getSnByBoxNo/{boxNo}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnByBoxNo(@PathVariable String boxNo) {
        List<GSnReworkRespVo> res = reWorkService.getSnByBoxNo(boxNo);
        return R.ok(res);
    }

    @Operation(summary = "根据连板号号查sn")
    @GetMapping("/getSnByPanelNo/{panelNo}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnByPanelNo(@PathVariable String panelNo) {
        List<GSnReworkRespVo> res = reWorkService.getSnByPanelNo(panelNo);
        return R.ok(res);
    }

    @Operation(summary = "根据sn码查sn")
    @GetMapping("/getSnBySn/{sn}")
    @Inner(value = false)
    public R<List<GSnReworkRespVo>> getSnBySn(@PathVariable String sn) {
        List<GSnReworkRespVo> res = reWorkService.getSnBySn(sn);
        return R.ok(res);
    }


    @Operation(summary = "执行按钮-清除sn码的关联信息")
    @PostMapping("/clearSnRelateInfo")
    @Inner(value = false)
    public R<List<Void>> clearSnRelateInfo(@RequestBody @Validated ClearSnRelateReqVo req) {
        reWorkService.clearInspectInfo(req);
        return R.ok();
    }

    @Operation(summary = "新增重工单号")
    @GetMapping("/addReworkCode")
    @Inner(value = false)
    public R<String> addReworkCode() {
        String res = reWorkService.addReworkCode();
        return R.ok(res);
    }


}
