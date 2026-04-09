package cn.populartech.popular.warehouse.enums;

import cn.populartech.popular.common.core.exception.CheckedException;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Mo Jianyue
 * @Description 枚举类
 * @Date: 2023/5/5 5:23 PM
 * @Modified By
 */
public enum OrderTypeEnum {
	YUAN_CAI_LIAO_SHOU_LIAO("0101", "原材料入库"),
	YUAN_CAI_LIAO_TUI_LIAO("0505", "原材料退料"),
	GONG_DAN_FA_LIAO("0401", "工单发料(产线发料)"),
	GONG_DAN_TUI_LIAO("0302", "工单退料"),
	ZA_SHOU_DAN("0303", "杂收单(其他入库)"),
	ZA_FA_DAN("0403", "杂发单(其他出库)"),
	CHENG_PIN_RU_KU_DAN("0312", "成品入库单"),
	CHENG_PIN_CHU_KU_DAN("0411", "成品出库单"),
	CHENG_PIN_TUI_HUO_DAN("0421", "成品退货单"),
	PAN_DIAN_DAN("0701", "盘点单"),
	DIAO_BO_DAN("0321", "调拨单");

	private String orderType;
	private String desc;

	OrderTypeEnum(String orderType, String desc) {
		this.orderType = orderType;
		this.desc = desc;
	}

	public static String checkCodeAuth(String orderType) {
		for (OrderTypeEnum orderTypeEnum : OrderTypeEnum.values()) {
			if (orderTypeEnum.getOrderType().equals(orderType)) {
				return orderType;
			}
		}
		throw new CheckedException("单据类型不正确");
	}

	public static OrderTypeEnum getByCode(String orderType) {
		for (OrderTypeEnum orderTypeEnum : OrderTypeEnum.values()) {
			if (orderTypeEnum.getOrderType().equals(orderType)) {
				return orderTypeEnum;
			}
		}
		return null;
	}

	public String getOrderType() {
		return orderType;
	}

	public String getDesc() {
		return desc;
	}

	public static List<OrderTypeEnum> allOrderVendorType = new ArrayList<OrderTypeEnum>(){
		{
//			add(YUAN_CAI_LIAO_SHOU_LIAO); 取消供应商
			add(YUAN_CAI_LIAO_TUI_LIAO);
		}
	};


	/**
	 * app收料的时候需要校验仓库和储位
	 */
	public static List<OrderTypeEnum> appNeedLocation = new ArrayList<OrderTypeEnum>(){
		{
			add(YUAN_CAI_LIAO_SHOU_LIAO);
			add(GONG_DAN_TUI_LIAO);
			add(ZA_SHOU_DAN);
			add(CHENG_PIN_RU_KU_DAN);
			add(PAN_DIAN_DAN);
		}
	};

	public static List<OrderTypeEnum> allOrderRelationOrderType = new ArrayList<OrderTypeEnum>(){
		{
			add(YUAN_CAI_LIAO_SHOU_LIAO);
			add(YUAN_CAI_LIAO_TUI_LIAO);
			add(GONG_DAN_FA_LIAO);
			add(GONG_DAN_TUI_LIAO);
			add(ZA_FA_DAN);
			add(ZA_SHOU_DAN);
			add(CHENG_PIN_RU_KU_DAN);
			add(CHENG_PIN_CHU_KU_DAN);
			add(DIAO_BO_DAN);

		}
	};

	/**
	 * 判断code是否为 hasVendor
	 */
	public static boolean isOrderVendorType(String orderType){
		OrderTypeEnum byCode = getByCode(orderType);
		return allOrderVendorType.contains(byCode);
	}

	/**
	 * 判断code是否为 hasRelationOrderType
	 */
	public static boolean isOrderRelationOrderType(String orderType){
		OrderTypeEnum byCode = getByCode(orderType);
		return allOrderRelationOrderType.contains(byCode);
	}

	/**
	 * 单据详情一定有仓库id的类型
	 */
	public static List<OrderTypeEnum> allOrderDetailHasWarehouseIdOrderType = new ArrayList<OrderTypeEnum>(){
		{
			add(YUAN_CAI_LIAO_SHOU_LIAO);
			add(GONG_DAN_TUI_LIAO);
			add(ZA_SHOU_DAN);
			add(CHENG_PIN_RU_KU_DAN);
			add(PAN_DIAN_DAN);
			add(DIAO_BO_DAN);

		}
	};

	public static boolean isOrderDetailHasWarehouseIdOrderType(String orderType){
		OrderTypeEnum byCode = getByCode(orderType);
		return allOrderDetailHasWarehouseIdOrderType.contains(byCode);
	}

	public static List<OrderTypeEnum> allOrderDetailHasTargetWarehouseIdOrderType = new ArrayList<OrderTypeEnum>(){
		{
			add(DIAO_BO_DAN);
		}
	};

	public static boolean isOrderDetailHasTargetWarehouseIdOrderType(String orderType){
		OrderTypeEnum byCode = getByCode(orderType);
		return allOrderDetailHasTargetWarehouseIdOrderType.contains(byCode);
	}

	public static boolean isAppNeedLocation(String orderType){
		OrderTypeEnum byCode = getByCode(orderType);
		return appNeedLocation.contains(byCode);
	}


}
