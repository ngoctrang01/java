package cn.populartech.popular.common.sensitive.core;

/**
 * @author popular
 * @date 2024/6/27
 */
@FunctionalInterface
public interface SensitiveStrategyFunction<T, U, R> {

    R apply(T t, U u);
}
