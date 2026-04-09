package cn.populartech.popular.mom.controller;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.VO.gSnStatus.FinalApprovalBean;
import cn.populartech.popular.mom.VO.gSnStatus.FinalApprovalReqVo;
import cn.populartech.popular.mom.VO.gSnStatus.GSnStatusCodeInfoVo;
import cn.populartech.popular.mom.VO.gSnStatus.QuerySnStatusBean;
import cn.populartech.popular.mom.service.GSnStatusService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 成品编号 前端控制器
 * </p>
 *
 * @author yzf
 * @since 2025-07-18
 */
@RestController
@RequestMapping("/gSnStatus")
@Tag(description = "结批送检",name = "结批送检")
public class GSnStatusController {
	private static final Logger LOGGER = LoggerFactory.getLogger(GSnStatusController.class);



    @Autowired
    private GSnStatusService gSnStatusService;

    @Operation(summary ="扫描条码获取条码信息" )
    @GetMapping("/getCodeInfo/{code}")
    @Inner(value = false)
    public R<GSnStatusCodeInfoVo> getInfoByCode(@PathVariable String code) {
        return R.ok(gSnStatusService.getCodeInfo(code));
    }

    @Operation(summary = "结批")
    @PostMapping("/batchApproval")
    @Inner(value = false)
    public R<Void> batchApproval(@RequestBody @Validated FinalApprovalReqVo req){
        gSnStatusService.batchApproval(req);
        return R.ok();
    }

	@Operation(summary = "结批")
	@PostMapping("/batchApproval1")
	public R batchApproval1(@RequestBody FinalApprovalBean req) throws Exception {
		gSnStatusService.batchApproval1(req);
		return R.ok("结批成功！");
	}

	@Operation(summary = "重工查询")
	@PostMapping("/getSnStatusByCondition")
	public R<Void> getSnStatusByCondition(@RequestBody QuerySnStatusBean req){
		LOGGER.error("getSnStatusByCondition" + req.toString());
		return gSnStatusService.getSnStatusByCondition(req);
	}

	@Operation(summary = "重工提交")
	@PostMapping("/submitRework")
	public R<Void> submitRework(@RequestBody QuerySnStatusBean req){
		LOGGER.error("submitRework" + req.toString());
		return gSnStatusService.submitRework(req);
	}

}