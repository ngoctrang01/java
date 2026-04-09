package cn.populartech.popular.mom.controller;


import cn.populartech.popular.common.core.util.R;
import com.alibaba.fastjson.JSONObject;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/active" )
@Tag(description = "active", name = "管理")
public class ActiveController {

//	@ApiOperation(value = "分页查询", notes = "分页查询")
//	@GetMapping("/queryModel" )
//	public List queryModel() {
//		return null;
//	}
//
//	@PostMapping("/saveModel")
//	public R saveModel(@RequestBody JSONObject jsonParam){
//		String executor = jsonParam.getString("executor");
//		return R.ok();
//	}

}
