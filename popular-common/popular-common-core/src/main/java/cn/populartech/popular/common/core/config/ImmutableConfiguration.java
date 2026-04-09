package cn.populartech.popular.common.core.config;

import cn.populartech.popular.common.core.factory.YamlPropertySourceFactory;
import org.springframework.context.annotation.PropertySource;

/**
 * 加载不可变配置项,这样的配置文件一舦是放在jar包中的，不会随着环境的变化而变化。
 *
 * @author popular
 * @date 2024/7/20
 */
@PropertySource(value = "classpath:common-config.yml", factory = YamlPropertySourceFactory.class)
public class ImmutableConfiguration {
}
