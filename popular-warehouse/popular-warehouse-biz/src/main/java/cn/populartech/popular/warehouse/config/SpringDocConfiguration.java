package cn.populartech.popular.warehouse.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/27 6:00 PM
 * @Modified By
 */
@Configuration
public class SpringDocConfiguration {
	@Autowired
	private OpenAPI openAPI;
	/**
	 *  本地开发模式下去掉微服务配置
	 * --security.oauth2.client.ignoreUrls=/**
	 */
	@Bean
	@ConditionalOnProperty(value = "springdoc.api-docs.single.enabled",matchIfMissing = false)
	public void openAPI() {
		openAPI.getServers().clear();
	}

}
