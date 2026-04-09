package cn.populartech.popular.mom.enums;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/6/18 8:27 PM
 * @Modified By
 */
public enum EnableEnum {
	Y("Y", "可用"),
	N("N", "不可用");

	private String code;
	private String desc;

	EnableEnum(String code, String desc) {
		this.code = code;
		this.desc = desc;
	}

	public String getCode() {
		return this.code;
	}

	public String getDesc() {
		return this.desc;
	}

	public static EnableEnum getEnumByCode(String code) {
		for (EnableEnum enableEnum : EnableEnum.values()) {
			if (enableEnum.getCode().equals(code)) {
				return enableEnum;
			}
		}
		return null;
	}

	/**
	 * 根据code获取desc
	 */
	public static String getDescByCode(String code) {
		for (EnableEnum enableEnum : EnableEnum.values()) {
			if (enableEnum.getCode().equals(code)) {
				return enableEnum.getDesc();
			}
		}
		return null;
	}

	/**
	 * 根据desc获取code
	 */
	public static String getCodeByDesc(String desc) {
		for (EnableEnum enableEnum : EnableEnum.values()) {
			if (enableEnum.getDesc().equals(desc)) {
				return enableEnum.getCode();
			}
		}
		return null;
	}
}
