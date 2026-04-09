-- 该脚本不要直接执行， 注意维护菜单的父节点ID 默认 父节点-1 , 默认租户 1


-- 按钮父菜单ID
set @parentId = @@identity;

1649700727964254210
-- 菜单对应按钮SQL

insert into `sys_menu` ( `menu_id`,`parent_id`, `permission`, `menu_type`, `path`, `icon`, `del_flag`, `create_time`, `sort_order`, `update_time`, `name`, `tenant_id`)
values (1682415074529,1649700727964254210, 'mom_sysPartIqcTesttype_view', '1', null, '1',  '0', null, '0', null, 'IQC测试项目管理-大项表单查看', 1);

    insert into `sys_menu` ( `menu_id`,`parent_id`, `permission`, `menu_type`, `path`, `icon`, `del_flag`, `create_time`, `sort_order`, `update_time`, `name`, `tenant_id`)
    values (1682415074530,1649700727964254210, 'mom_sysPartIqcTesttype_add', '1', null, '1',  '0', null, '1', null, 'IQC测试项目管理-大项表单新增', 1);

    insert into `sys_menu` (`menu_id`, `parent_id`, `permission`, `menu_type`, `path`, `icon`,  `del_flag`, `create_time`, `sort_order`, `update_time`, `name`, `tenant_id`)
    values (1682415074531,1649700727964254210, 'mom_sysPartIqcTesttype_edit', '1', null, '1',  '0', null, '2', null, 'IQC测试项目管理-大项表单修改', 1);

    insert into `sys_menu` (`menu_id`, `parent_id`, `permission`, `menu_type`, `path`, `icon`, `del_flag`, `create_time`, `sort_order`, `update_time`, `name`, `tenant_id`)
    values (1682415074532,1649700727964254210, 'mom_sysPartIqcTesttype_del', '1', null, '1',  '0', null, '3', null, 'IQC测试项目管理-大项表单删除', 1);

    insert into `sys_menu` ( `menu_id`,`parent_id`, `permission`, `menu_type`, `path`, `icon`, `del_flag`, `create_time`, `sort_order`, `update_time`, `name`, `tenant_id`)
    values (1682415074533,1649700727964254210, 'mom_sysPartIqcTesttype_export', '1', null, '1',  '0', null, '3', null, '导入导出', 1);