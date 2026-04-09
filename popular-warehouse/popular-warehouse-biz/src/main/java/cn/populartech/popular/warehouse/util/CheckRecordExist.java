package cn.populartech.popular.warehouse.util;


import cn.populartech.popular.common.core.exception.CheckedException;

import java.util.function.Function;

public class CheckRecordExist {
	public CheckRecordExist() {
	}

	public static <T, ID, ROW> void check(T entity, MFunction<T, ID> fn, Function<ID, ROW> search) {
		ID id = fn.apply(entity);
		if (search.apply(id) == null) {
			String fieldName = LambdaUtil.convertToFieldName(fn);
			throw new CheckedException(fieldName + " = " + id + " 对应的记录不存在");
		}
	}

	public static <T, ID, ROW> void checkIfExits(T entity, MFunction<T, ID> fn, Function<ID, ROW> search) {
		ID id = fn.apply(entity);
		if (id != null && search.apply(id) == null) {
			String fieldName = LambdaUtil.convertToFieldName(fn);
			throw new CheckedException(fieldName + " = " + id + " 对应的记录不存在");
		}
	}

	public static <T, ID, ROW> void check(T entity, MFunction<T, ID> fn, Function<ID, ROW> search, String message) {
		ID id = fn.apply(entity);
		if (search.apply(id) == null) {
			throw new CheckedException(message);
		}
	}
}
