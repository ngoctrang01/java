package cn.populartech.popular.warehouse.util;

import cn.hutool.core.util.StrUtil;

import java.io.Serializable;
import java.lang.invoke.SerializedLambda;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static cn.hutool.core.text.CharSequenceUtil.EMPTY;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/25 10:00 PM
 * @Modified By
 */
public class LambdaUtil {

	public static final String GET = "get";

	public static final String IS = "is";

	private static final Map<Class<?>, SerializedLambda> CLASS_LAMBDA_CACHE = new ConcurrentHashMap<>();

	/**
	 * 转换方法引用为属性名
	 *
	 * @param fn
	 * @param <T>
	 * @return
	 */
	public static <T,R> String convertToFieldName(MFunction<T,R> fn) {
		SerializedLambda lambda = getSerializedLambda(fn);
		String methodName = lambda.getImplMethodName();
		if (methodName.startsWith(GET)) {
			methodName = methodName.substring(3);
		} else if (methodName.startsWith(IS)) {
			methodName = methodName.substring(2);
		} else {
			throw new IllegalArgumentException("无效的getter方法：" + methodName);
		}
		return firstToLowerCase(methodName);
	}

	public static SerializedLambda getSerializedLambda(Serializable fn) {
		SerializedLambda lambda = CLASS_LAMBDA_CACHE.get(fn.getClass());
		// 先检查缓存中是否存在
		if (lambda == null) {
			try {
				// 提取SerializedLambda并缓存
				Method method = fn.getClass().getDeclaredMethod("writeReplace");
				method.setAccessible(Boolean.TRUE);
				lambda = (SerializedLambda) method.invoke(fn);
				CLASS_LAMBDA_CACHE.put(fn.getClass(), lambda);
			} catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
		return lambda;
	}


	/**
	 * 首字母转换小写
	 *
	 * @param str 需要转换的字符串
	 * @return 转换好的字符串
	 */
	public static String firstToLowerCase(final String str) {
		if (StrUtil.isEmpty(str)) {
			return EMPTY;
		}
		return str.substring(0, 1).toLowerCase() + str.substring(1);
	}
}
