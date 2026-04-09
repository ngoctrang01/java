package cn.populartech.popular.warehouse.util;

import com.alibaba.cloud.commons.lang.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WmsUtil {

	public static boolean isContainChinese(String str) throws Exception {

	   if (StringUtils.isBlank(str)) {
	   	throw new Exception("str context is empty!");
	   }
	   Pattern p = Pattern.compile("[\u4E00-\u9FA5|\\！|\\，|\\。|\\（|\\）|\\《|\\》|\\“|\\”|\\？|\\：|\\；|\\【|\\】]");
	   Matcher m = p.matcher(str);
	   if (m.find()) {
		   return true;
	   }
	   return false;
	 }
}
