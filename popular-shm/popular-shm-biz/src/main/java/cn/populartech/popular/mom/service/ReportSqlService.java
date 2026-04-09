package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.ReportDto;
import com.alibaba.fastjson.JSONObject;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

public interface ReportSqlService {
	public Map callHistogram( ReportDto jsonParam);

	public List callTabulation( ReportDto jsonParam);

	public String callSingleValue(ReportDto jsonParam);
}
