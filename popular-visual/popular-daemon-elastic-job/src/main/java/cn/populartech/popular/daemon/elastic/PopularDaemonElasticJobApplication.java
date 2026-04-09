/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */

package cn.populartech.popular.daemon.elastic;

import cn.populartech.popular.common.feign.annotation.EnablePopularFeignClients;
import cn.populartech.popular.common.job.annotation.EnablePopularXxlJob;
import cn.populartech.popular.common.security.annotation.EnablePopularResourceServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author popular
 * @date 2018/7/24 分布式任务调度模块
 */
@EnablePopularXxlJob
@EnablePopularFeignClients
@EnablePopularResourceServer
@EnableDiscoveryClient
@SpringBootApplication
public class PopularDaemonElasticJobApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopularDaemonElasticJobApplication.class, args);
	}

}
