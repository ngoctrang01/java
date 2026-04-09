package cn.populartech.popular.warehouse;

import cn.populartech.popular.common.datasource.annotation.EnableDynamicDataSource;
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
@EnableDynamicDataSource
@EnableOpenApi("wms")
@EnablePopularFeignClients
@EnableDiscoveryClient
@EnablePopularResourceServer
@SpringBootApplication
public class PopularWarehouse {
    public static void main(String[] args) {
        SpringApplication.run(PopularWarehouse.class, args);
    }
}
