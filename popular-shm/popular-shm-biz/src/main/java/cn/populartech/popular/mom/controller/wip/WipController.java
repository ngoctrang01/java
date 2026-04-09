package cn.populartech.popular.mom.controller.wip;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.mom.service.RemoteService;
import cn.populartech.popular.mom.service.wip.WipService;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.controller.RemoteServiceController;
import com.alibaba.fastjson.JSONObject;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import cn.populartech.popular.mom.mapper.wip.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lombok.RequiredArgsConstructor;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 有点慌
 * @description: WIP过站Controler
 * @date 2025/6/27 17:01
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wip/wip" )
@Tag(description = "wip" , name = "在制" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WipController {
    private static Logger logger = LoggerFactory.getLogger(RemoteServiceController.class);

    @Autowired
    private  WipMapper wipMapper;

    @Autowired
    private WipService wipService;

    @Autowired
    private  RemoteService remoteService;
    //输出结果全局变量，
    String  sTres="";
    private StringHttpMessageConverter stringHttpMessageConverter;

    @PostMapping("/checkBurnloction")
    public R checkBurnloction(@RequestBody JSONObject jsonParam) {

       String rCount=wipService.checkBurnInContainer(jsonParam);
       //
       Map returnMap=new HashMap();
       if ("OK".equals(rCount)){
           //是老化架条码，带出老化架上的SN
           List<Map> snMap=wipService.getContainerSn(jsonParam);
           returnMap.put("records",snMap);
           returnMap.put("total",snMap.size());
           returnMap.put("mes","OK:老化架扫描");
           return R.ok(returnMap,"OK:老化架扫描") ;
       }
       else {
           returnMap.put("mes","NG:老化架扫描");
           return R.failed(returnMap,"NG:老化架错误") ;
       }
    }

     /*
      * @description:烧机上架
      * @author 有点慌
      * @date 2025/7/1 18:14
      * @version 1.0
      */
    @PostMapping("/burnIn")
    public R burnIn(@RequestBody JSONObject jsonParam) {
        logger.info("burnIn>>>>>>>"+jsonParam.toJSONString());
        //检查SN
        sTres=wipService.checkSn(jsonParam);
        if (sTres!="OK"){
            return  R.failed(sTres);
        }
        //检查途程
        R routeR=remoteService.checkRoute(jsonParam);

        if (routeR.getCode()!=0)
        {
            return routeR;
        }

        //检查是否已近上架老化
        List<Map> checkSnMap=wipService.getSnBurIn(jsonParam);
        if (checkSnMap.size()>0){
            Map returnMap=new HashMap();
            returnMap.put("mes","NG:["+jsonParam.getString("trev")+"]:已上老化架");
            returnMap.put("records",checkSnMap);
            return R.failed(returnMap,"NG:["+jsonParam.getString("trev")+"]:已上老化架") ;
        }

        //插入燒機表
         sTres= wipService.BurnIn(jsonParam);
         if (!"OK".equals(sTres.substring(0,2))){
              return  R.failed(sTres);
         }

         //返回成功数据
        Map returnMap=new HashMap();
        List<Map> snMap=wipService.getSnBurIn(jsonParam);
        returnMap.put("records",snMap);
        returnMap.put("mes",sTres);
        return R.ok(returnMap,"OK:["+jsonParam.getString("trev")+"]:老化上架成功") ;
    }

    @PostMapping("/burnOut")
    public R burnOut(@RequestBody JSONObject jsonParam){
        logger.info("burnOut>>>>>>>"+jsonParam.toJSONString());
        //检查SN
        String gSn="";
        sTres=wipService.checkSn(jsonParam);
        if (!"OK".equals(sTres)){
            //若不是Sn，，检查是否为烧机架
            sTres=wipService.checkBurnInContainer(jsonParam);
            if (!"OK".equals(sTres)){
                return  R.failed(sTres);
            }else{
                //整个老化架的批量Burn Out
                return wipService.BurnOutByContainer(jsonParam);
            }
        }else{
            //单个Sn条码Burn Out
            //检查是否已近上架老化
            List<Map> checkSnMap=wipService.getSnBurIn(jsonParam);
            if (checkSnMap.size()<=0){
                return R.failed("NG:["+jsonParam.getString("trev")+"]:还未老化");
            }
            //以上架，检查是否到达老化时间
            sTres=wipService.checkBurnTime(checkSnMap.get(0));
            if(!"OK".equals(sTres.substring(0,2))){
                return  R.failed(sTres);
            }
            return wipService.BurnOutBySn(jsonParam);
        }
    }


}
