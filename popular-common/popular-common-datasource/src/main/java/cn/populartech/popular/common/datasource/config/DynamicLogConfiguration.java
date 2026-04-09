package cn.populartech.popular.common.datasource.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;

/**
 * @author popular
 * @date 2022/8/8
 *
 * 注入SQL 格式化的插件
 */
@ConditionalOnClass(name = "cn.populartech.popular.common.data.mybatis.DruidSqlLogFilter")
public class DynamicLogConfiguration {

}
