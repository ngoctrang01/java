package cn.populartech.popular.mom.controller;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.dto.ReportQueryDto;
import cn.populartech.popular.mom.service.SHMReportService;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/SHMReportController")
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SHMReportController {

    @Autowired
    private  SHMReportService shmReportService;


    @PostMapping("/getInStockReport")
   // @Inner(value = false)
    public R getInStockReport(@ParameterObject Page page,@RequestBody ReportQueryDto queryDto){
        return R.ok(shmReportService.getInStockReport(page,queryDto));
    }

    @PostMapping("/getInStockArrearReport")
    // @Inner(value = false)
    public R getInStockArrearReport(@ParameterObject Page page,@ParameterObject ReportQueryDto queryDto){
        return R.ok(shmReportService.getInStockArrearReport(page,queryDto));
    }


    @PostMapping("/getDefectReport")
    // @Inner(value = false)
    public R getDefectReport(@ParameterObject Page page,@ParameterObject ReportQueryDto queryDto){
        return R.ok(shmReportService.getDefectReport(page,queryDto));
    }
}
