package cn.populartech.popular.mom.service.wip;

import cn.populartech.popular.common.core.util.R;
import com.alibaba.fastjson.JSONObject;

import java.util.List;
import java.util.Map;

public interface WipService {
    public String checkSn(JSONObject jsonParam);

    public  String BurnIn(JSONObject jsonParam);

    public  R BurnOutBySn(JSONObject jsonParam);

    public  R BurnOutByContainer(JSONObject jsonParam);

    public  String checkBurnInContainer(JSONObject jsonParam);

    public List<Map> getContainerSn(JSONObject jsonParam);

    public  List<Map> getSnBurIn(JSONObject jsonParam);

    public String checkBurnTime(Map burnMap);
}
