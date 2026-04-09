package cn.populartech.popular.mp.entity.vo;

import cn.populartech.popular.mp.entity.WxAccountFans;
import cn.populartech.popular.mp.entity.WxAccountTag;
import lombok.Data;

import java.util.List;

/**
 * 粉丝Vo 对象
 *
 * @author popular
 * @date 2022/1/5
 */
@Data
public class WxAccountFansVo extends WxAccountFans {

	/**
	 * 标签名称列表
	 */
	private List<WxAccountTag> tagList;

}
