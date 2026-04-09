package cn.populartech.popular.warehouse.enums;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/6/18 8:42 PM
 * @Modified By
 */
public enum RtnoEntityStatusEnum {
	/**
	 * 根据 0：初始，1：收料中，2：收料完成 这几个状态生成枚举对象
	 */
	INIT(0, "初始"),
	RECEIVING(1, "收料中"),
	RECEIVED(2, "收料完成");

	private Integer code;
	private String desc;

	RtnoEntityStatusEnum(Integer code, String desc) {
		this.code = code;
		this.desc = desc;
	}

	public Integer getCode() {
		return this.code;
	}

	public String getDesc() {
		return this.desc;
	}

	/**
	 * 根据code获取desc
	 */
	public static String getDescByCode(Integer code) {
		for (RtnoEntityStatusEnum rtnoEntityStatusEnum : RtnoEntityStatusEnum.values()) {
			if (rtnoEntityStatusEnum.getCode().equals(code)) {
				return rtnoEntityStatusEnum.getDesc();
			}
		}
		return null;
	}

	/**
	 * 根据desc获取code
	 */
	public static Integer getCodeByDesc(String desc) {
		for (RtnoEntityStatusEnum rtnoEntityStatusEnum : RtnoEntityStatusEnum.values()) {
			if (rtnoEntityStatusEnum.getDesc().equals(desc)) {
				return rtnoEntityStatusEnum.getCode();
			}
		}
		return null;
	}



}
