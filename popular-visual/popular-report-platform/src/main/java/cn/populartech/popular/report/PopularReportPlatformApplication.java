package cn.populartech.popular.report;

import cn.populartech.popular.common.feign.annotation.EnablePopularFeignClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 业务模板
 *
 * @author lr
 * @since 2023-04-05
 */
@EnablePopularFeignClients
@SpringBootApplication
public class PopularReportPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopularReportPlatformApplication.class);
	}

}
