package cn.populartech.popular.warehouse.util;

import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/14 9:20 PM
 * @Modified By
 */

public class QrcodeUtils {

	/**
	 * 解析料号二维码信息
	 * @param msg
	 */
	public static ReelQrcodeContent parseReelQrcode(String msg){
		if (StringUtils.isBlank(msg)){
			return null;
		}
		String[] split = msg.split(";");
		// split.length = 6 为原料二维码， split.length = 1 为成品二维码
		if (split.length != 6 && split.length != 1){
			return null;
		}
		for (String s : split) {
			if (StringUtils.isBlank(s)){
				return null;
			}
		}

		if (split.length == 1){
			// 成品二维码
			ReelQrcodeContent reelQrcodeContent = new ReelQrcodeContent(split[0]);
			return reelQrcodeContent;
		} else if (split.length == 6){
			// 原料二维码
			ReelQrcodeContent reelQrcodeContent = new ReelQrcodeContent(split[0], split[1], split[2], split[3], Integer.valueOf(split[4]), split[5]);
			return reelQrcodeContent;
		}
		return null;
	}
}
