package cn.populartech.popular.warehouse.service.impl;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/20 11:00 PM
 * @Modified By
 */
public class Test {
	public static void main(String[] args) {
		String[] strings = {"1654827769701470209,0101"
				,"1654828235143385089,0505"
				,"1655441517642387458,0401"
				,"1655442053074653185,0302"
		,"1657016024454795266,0303",
		"1657016188473053186,0403",
		"1657008333749620738,0312",
		"1657008578768277506,0411",
		"1659186986709368833,0701",
		"1659560060658987009,0321"};
		for (String string : strings) {
			String[] split = string.split(",");
			String parentId = split[0];
			Long index = Long.valueOf(parentId);
			String orderType = split[1];

			String[] ids = new String[5];
			for (int i = 0; i < 5; i++) {
				ids[i] = String.valueOf(index + i+1+5);
			}
			System.out.println(String.format("INSERT INTO popularx.sys_menu (menu_id, name, permission, path, parent_id, icon, visible, sort_order, keep_alive, embedded, menu_type, create_by, create_time, update_by, update_time, del_flag, tenant_id) VALUES (%s, '项次-新增', 'wms_orderdetail_add_%s', 'wms_order_add_%s', %s, null, '1', 0, '0', '0', '1', 'admin', '2023-05-20 22:50:31', ' ', null, '0', 1);",ids[0], orderType, orderType, parentId));
			System.out.println(String.format("INSERT INTO popularx.sys_menu (menu_id, name, permission, path, parent_id, icon, visible, sort_order, keep_alive, embedded, menu_type, create_by, create_time, update_by, update_time, del_flag, tenant_id) VALUES (%s, '项次-修改', 'wms_orderdetail_edit_%s', 'wms_order_add_%s', %s, null, '1', 0, '0', '0', '1', 'admin', '2023-05-20 22:50:54', ' ', null, '0', 1);",ids[1], orderType, orderType, parentId));
			System.out.println(String.format("INSERT INTO popularx.sys_menu (menu_id, name, permission, path, parent_id, icon, visible, sort_order, keep_alive, embedded, menu_type, create_by, create_time, update_by, update_time, del_flag, tenant_id) VALUES (%s, '项次-删除', 'wms_orderdetail_del_%s', 'wms_order_add_%s', %s, null, '1', 0, '0', '0', '1', 'admin', '2023-05-20 22:51:59', ' ', null, '0', 1);",ids[2], orderType, orderType, parentId));
			System.out.println(String.format("INSERT INTO popularx.sys_menu (menu_id, name, permission, path, parent_id, icon, visible, sort_order, keep_alive, embedded, menu_type, create_by, create_time, update_by, update_time, del_flag, tenant_id) VALUES (%s, '项次-导出', 'wms_orderdetail_export_%s', 'wms_order_add_%s', %s, null, '1', 0, '0', '0', '1', 'admin', '2023-05-20 22:52:24', ' ', null, '0', 1);",ids[3], orderType, orderType, parentId));
			System.out.println(String.format("INSERT INTO popularx.sys_menu (menu_id, name, permission, path, parent_id, icon, visible, sort_order, keep_alive, embedded, menu_type, create_by, create_time, update_by, update_time, del_flag, tenant_id) VALUES (%s, '项次-查看', 'wms_orderdetail_view_%s', 'wms_order_add_%s', %s, null, '1', 0, '0', '0', '1', 'admin', '2023-05-20 22:52:53', ' ', null, '0', 1);",ids[4], orderType, orderType, parentId));
		}
	}
}
