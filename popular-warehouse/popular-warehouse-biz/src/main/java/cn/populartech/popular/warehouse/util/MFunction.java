package cn.populartech.popular.warehouse.util;

import java.io.Serializable;
import java.util.function.Function;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/25 10:03 PM
 * @Modified By
 */
public interface MFunction<T,R> extends Serializable, Function<T,R> {

}
