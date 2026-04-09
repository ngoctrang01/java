package cn.populartech.popular.daemon.quartz;

import cn.populartech.popular.common.feign.annotation.EnablePopularFeignClients;
import cn.populartech.popular.common.security.annotation.EnablePopularResourceServer;
import cn.populartech.popular.common.swagger.annotation.EnableOpenApi;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author frwcloud
 * @date 2019/01/23 定时任务模块
 */
@EnableOpenApi("job")
@EnablePopularFeignClients
@EnablePopularResourceServer
@EnableDiscoveryClient
@SpringBootApplication
public class PopularDaemonQuartzApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopularDaemonQuartzApplication.class, args);
	}

}
