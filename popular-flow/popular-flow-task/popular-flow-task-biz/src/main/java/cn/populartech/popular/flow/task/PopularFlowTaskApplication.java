package cn.populartech.popular.flow.task;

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
@EnableOpenApi("task")
@EnablePopularFeignClients
@EnableDiscoveryClient
@EnablePopularResourceServer
@SpringBootApplication
public class PopularFlowTaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopularFlowTaskApplication.class, args);
	}

}
