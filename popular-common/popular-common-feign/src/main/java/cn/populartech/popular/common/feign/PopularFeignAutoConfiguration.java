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

package cn.populartech.popular.common.feign;

import cn.populartech.popular.common.feign.endpoint.FeignClientEndpoint;
import cn.populartech.popular.common.feign.interceptor.PopularFeignInnerRequestInterceptor;
import cn.populartech.popular.common.feign.interceptor.PopularFeignRequestCloseInterceptor;
import feign.Feign;
import org.springframework.boot.actuate.autoconfigure.endpoint.condition.ConditionalOnAvailableEndpoint;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.PopularFeignClientsRegistrar;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * @author popular
 * @date 2020/2/8
 * <p>
 * feign 自动化配置
 */
@Configuration
@ConditionalOnClass(Feign.class)
@Import(PopularFeignClientsRegistrar.class)
@AutoConfigureAfter(EnableFeignClients.class)
public class PopularFeignAutoConfiguration {

    /**
     * feign actuator endpoint
     * @param context
     * @return FeignClientEndpoint
     */
    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnAvailableEndpoint
    public FeignClientEndpoint feignClientEndpoint(ApplicationContext context) {
        return new FeignClientEndpoint(context);
    }

    /**
     * add http connection close header
     *
     * @return PopularFeignRequestCloseInterceptor
     */
    @Bean
    public PopularFeignRequestCloseInterceptor pigFeignRequestCloseInterceptor() {
        return new PopularFeignRequestCloseInterceptor();
    }

    /**
     * add inner request header
     *
     * @return PopularFeignInnerRequestInterceptor
     */
    @Bean
    public PopularFeignInnerRequestInterceptor pigFeignInnerRequestInterceptor() {
        return new PopularFeignInnerRequestInterceptor();
    }
}
