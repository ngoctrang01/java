package cn.populartech.popular.app;

import cn.populartech.popular.common.feign.annotation.EnablePopularFeignClients;
import cn.populartech.popular.common.security.annotation.EnablePopularResourceServer;
import cn.populartech.popular.common.swagger.annotation.EnableOpenApi;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author popular archetype
 * <p>
 * 项目启动类
 */
@EnableOpenApi("app")
@EnablePopularFeignClients
@EnableDiscoveryClient
@EnablePopularResourceServer
@SpringBootApplication
public class PopularAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopularAppApplication.class, args);
	}

}
