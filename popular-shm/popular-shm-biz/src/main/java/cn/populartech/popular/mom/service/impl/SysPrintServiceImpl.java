package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import cn.populartech.popular.mom.entity.SysPrintEntity;
import cn.populartech.popular.mom.entity.SysRuleGroupParam;
import cn.populartech.popular.mom.entity.SysRuleParam;
import cn.populartech.popular.mom.mapper.SequenceMapper;
import cn.populartech.popular.mom.mapper.SysBarcodeSqlMapper;
import cn.populartech.popular.mom.mapper.SysPrintMapper;
import cn.populartech.popular.mom.service.SysBarcodeSqlService;
import cn.populartech.popular.mom.service.SysPrintService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 条码数据源
 *
 * @author pig
 * @date 2024-02-23 10:17:07
 */
@Service
public class SysPrintServiceImpl extends ServiceImpl<SysPrintMapper, SysPrintEntity> implements SysPrintService {

	@Autowired
	private  SequenceMapper sequenceMapper;

	@Override
	public IPage getSysPrintPage(Page page, SysPrintEntity entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());

		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		List<Map> modeList = baseMapper.getSysBarcodeSql(paramMap);
		int count = baseMapper.getSysBarcodeSqlCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}

	@Override
	public List<Map> doSql(String sql) {
		return baseMapper.doSql(sql);
	}


	public String createSequence(List<SysRuleParam> ruleParamList, List<SysRuleGroupParam> ruleList) throws Exception {
		//---生成序列
		String reCode = "";
		String codeText = "";
		//获取替换原代码
		for (SysRuleParam param : ruleParamList) {
			if ("Code".equals(param.getParameItem())) {
				reCode = param.getParameValue();
			}
			if ("CodeText".equals(param.getParameItem())) {
				codeText = param.getParameValue();
			}
		}
		if (StringUtils.isEmpty(reCode) || StringUtils.isEmpty(codeText)) {
			throw new Exception("未配置特征码，请检查规则配置！！");
		}
		int codeType = 1;
		Calendar calendar = Calendar.getInstance();
		for (SysRuleParam param : ruleParamList) {
			//替换月
			if (reCode.indexOf("mm") > 0) {
				if ("Month".equals(param.getParameItem())) {
					String[] months = param.getParameValue().split(",");
					String MM = String.valueOf(LocalDateTime.now().getMonthValue());
					if (months.length > 0 && months.length >= Integer.valueOf(MM).intValue()) {
						for (String month : months) {
							int currMonth = getCharIndex(param.getParameValue(), month);
							if (Integer.valueOf(MM).intValue() == currMonth) {
								reCode = reCode.replaceAll("mm", month);
							}
						}
					} else {
						reCode = reCode.replaceAll("mm", MM);
					}
				}
			}

			if (reCode.indexOf("MM") > 0) {
				String MM = String.valueOf(LocalDateTime.now().getMonthValue());
				MM = fill(MM, '0', 2, false);
				reCode = reCode.replaceAll("MM", MM);
			}

			if (reCode.indexOf("DD") > 0) {
				String DD = String.valueOf(LocalDateTime.now().getDayOfMonth());
				DD = fill(DD, '0', 2, false);
				reCode = reCode.replaceAll("DD", DD);
			}

			//替换天
			if (reCode.indexOf("dd") > 0) {
				if ("Day".equals(param.getParameItem())) {
					String[] days = param.getParameValue().split(",");
					String DD = String.valueOf(LocalDateTime.now().getDayOfMonth());
					if (days.length > 0 && days.length >= Integer.valueOf(DD).intValue()) {
						for (String day : days) {
							int currDay = getCharIndex(param.getParameValue(), day);
							if (Integer.valueOf(DD).intValue() == currDay) {
								reCode = reCode.replaceAll("dd", day);
							}
						}
					} else {
						reCode = reCode.replaceAll("dd", DD);
					}
				}
			}

			//替换年的周
			if (reCode.indexOf("WW") > 0) {
				if ("Week User Define".equals(param.getParameName())) {
					String[] weeks = param.getParameValue().split(",");
					int WW = calendar.get(Calendar.WEEK_OF_YEAR);
					if (weeks.length > 0 && weeks.length >= Integer.valueOf(WW).intValue()) {
						for (String week : weeks) {
							int currWeek = getCharIndex(param.getParameValue(), week);
							if (WW == currWeek) {
								reCode = reCode.replaceAll("DD", week);
							}
						}
					} else {
						reCode = reCode.replaceAll("WW", WW + "");
					}
				}
			}

			//替换周的天
			if (reCode.indexOf("K") > 0) {
				if ("'Day of Week User Define'".equals(param.getParameName())) {
					String[] WDS = param.getParameValue().split(",");
					int WD = calendar.get(Calendar.DAY_OF_WEEK - 1);
					if (WDS.length > 0 && WDS.length >= Integer.valueOf(WD).intValue()) {
						for (String wd : WDS) {
							int currWeek = getCharIndex(param.getParameValue(), wd);
							if (WD == currWeek) {
								reCode = reCode.replaceAll("K", wd);
							}
						}
					} else {
						reCode = reCode.replaceAll("K", WD + "");
					}
				}
			}

			if ("Code Type".equals(param.getParameItem()) && null != param.getParameValue() && "2".equals(param.getParameValue())) {
				codeType = 2;
			}
		}

		//替换年的天
		if (reCode.indexOf("FFF") > 0) {
			String day = calendar.get(Calendar.DAY_OF_YEAR) + "";
			reCode = reCode.replaceAll("FFF", fill(day, '0', 3, false));
		}

		//替换序列S
		if (reCode.indexOf("S") >= 0) {

			String regex = "(S)\\1*";

			Pattern pattern = Pattern.compile(regex);
			Matcher matcher = pattern.matcher(reCode);

			StringBuffer sbf = new StringBuffer();
			while (matcher.find()) {
				sbf.append(matcher.group());
			}

			List<Map> sequenceList = sequenceMapper.getSequence("seq_" + ruleList.get(0).getRuleId());
			if (null ==sequenceList || sequenceList.size()==0) {
				throw new Exception("未绑定序列生成规则！");
			}
			int seq = (int)sequenceList.get(0).get("current_value")+ (int)sequenceList.get(0).get("increment_val");
			Map map = new HashMap();
			map.put("seqName", "seq_" + ruleList.get(0).getRuleId());
			map.put("seq", seq);
			sequenceMapper.updateSequence(map);
			String seqStr = seq + "";
			if (codeType == 2) {
				seqStr = Integer.toString(seq, 16);
			}
			reCode = reCode.replaceAll(sbf.toString(), fill(seqStr, '0', sbf.length(), false));
		}
		//替换年
		if (reCode.indexOf("YYYY") >= 0) {
			String yyyy = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy"));
			reCode = reCode.replaceAll("YYYY", yyyy);
		} else if (reCode.indexOf("YY") >= 0) {
			String yy = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yy"));
			reCode = reCode.replaceAll("YY", yy);
		}
		reCode = replaceCode(reCode, codeText);
		return reCode;
	}

	private String replaceCode(String str1, String str2) {
		StringBuffer stringBuffer = new StringBuffer(str1);
		// 输入的字符串
		String regex = "(C)\\1*"; // 匹配
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(str1);
		while (matcher.find()) {
			int i = matcher.start();
			int end = matcher.end();
			String tihu = str2.substring(i, end);
			stringBuffer.replace(i, end, tihu);
		}
		return stringBuffer.toString();
	}

	public static String fill(String src, char fillChar, int len, boolean isRight) {
		if (src == null || fillChar == '\0')
			return null;
		StringBuffer sb = new StringBuffer();
		if (src.getBytes().length >= len)
			return src;
		for (int i = 0; i < len - src.getBytes().length; i++) {
			sb.append(fillChar);
		}
		if (isRight)
			sb.insert(0, src);
		else
			sb.append(src);
		return sb.toString();
	}

	public static int getCharIndex(String str, String charStr) {
		String sqStr = str.substring(0, str.indexOf(charStr));
		int count = 0;
		int i = 0;
		while (sqStr.indexOf(",", i) >= 0) {
			count++;
			i = sqStr.indexOf(",", i) + ",".length();
		}
		return count + 1;
	}

}