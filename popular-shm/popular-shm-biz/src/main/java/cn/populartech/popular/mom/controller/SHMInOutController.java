package cn.populartech.popular.mom.controller;


import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

import cn.populartech.popular.mom.dto.InOutDto;

import cn.populartech.popular.mom.service.SHMInOutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/shmInOut" )
@Tag(description = "shmInOut" , name = "新禾出入库" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SHMInOutController {

    @Autowired
    private SHMInOutService shmInOutService;

    @Operation(summary = "通过id删除包装设定" , description = "通过id删除包装设定" )
    @SysLog("通过id删除包装设定" )
    @PostMapping("/createInOrder")
    public R createInOrder(@RequestBody InOutDto inOutDto) {
        return shmInOutService.createInOrder(inOutDto);
    }




}
