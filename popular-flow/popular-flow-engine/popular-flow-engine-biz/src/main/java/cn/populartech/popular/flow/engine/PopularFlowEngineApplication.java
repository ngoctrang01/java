package cn.populartech.popular.flow.engine;

import cn.populartech.popular.common.feign.annotation.EnablePopularFeignClients;
import cn.populartech.popular.common.security.annotation.EnablePopularResourceServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author popular archetype
 * <p>
 * 项目启动类
 */
@EnablePopularFeignClients
@EnableDiscoveryClient
@EnablePopularResourceServer
@SpringBootApplication
public class PopularFlowEngineApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopularFlowEngineApplication.class, args);
	}

}
