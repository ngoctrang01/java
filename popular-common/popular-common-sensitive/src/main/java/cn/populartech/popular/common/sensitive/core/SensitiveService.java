package cn.populartech.popular.common.sensitive.core;

import cn.populartech.popular.common.sensitive.annotation.Sensitive;

/**
 * 脱敏逻辑增强处理
 *
 * @author popular
 * @date 2024/6/27
 */
public interface SensitiveService {
    /**
     * 是否脱敏
     */
    boolean isSensitive(Sensitive sensitive);
}
