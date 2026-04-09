
项目描述 ....




| 姓名 | 角色 | 时间      |
| ---- | ---- |---------|
| xxx  | 开发 | 2023-01 |
|      |      |         |
|      |      |         |




```
项目根目录
├── xxx-api -- 业务接口(实体,DTO,utils,feign接口)
├── xxx-biz -- 业务实现[默认服务端口 : 6060] 
```


原料收料扫码参数：
{
"actionType": 1,
"id": 16,
"qrcodeMsg": "04.08.0172101;P02;aa;aa;10;123"
}

原材料入库扫码调试参数：
{
"orderType": "0101",
"actionType": 1,
"id": 75,
"qrcodeMsg": "04.08.0172101;P02;aa;aa;1;1",
"warehouseId": 7,
"locationNo": "RT002"
}
