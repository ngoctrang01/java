package cn.populartech.popular.warehouse.enums;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/6/18 9:27 PM
 * @Modified By
 */
public enum QmsIqcLotEntityEnum {
	/**
	 * 根据 0:创建,1:PartLinking,2:准备,3:检查中,5:Hold 生成枚举类型
	 */
	CREATE(0, "创建"),
	PART_LINKING(1, "PartLinking"),
	PREPARE(2, "准备"),
	CHECKING(3, "检查中"),
	HOLD(5, "Hold");

	private Integer code;
	private String desc;

	QmsIqcLotEntityEnum(Integer code, String desc) {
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
		for (QmsIqcLotEntityEnum qmsIqcLotEntityEnum : QmsIqcLotEntityEnum.values()) {
			if (qmsIqcLotEntityEnum.getCode().equals(code)) {
				return qmsIqcLotEntityEnum.getDesc();
			}
		}
		return null;
	}
}
