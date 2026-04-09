package cn.populartech.popular.common.audit.handle;

import cn.populartech.popular.common.audit.annotation.Audit;
import cn.populartech.popular.common.audit.support.DataAuditor;
import cn.populartech.popular.common.audit.support.SpelParser;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.javers.core.Changes;
import org.springframework.util.StringUtils;

import java.util.Optional;

/**
 * javers 比较实现
 *
 * @author popular
 * @date 2023/2/26
 */
@RequiredArgsConstructor
public class JavesCompareHandle implements ICompareHandle {

	private final Optional<IAuditLogHandle> auditLogHandleOptional;

	/**
	 * 比较两个对象是否变更，及其变更后如何审计
	 * @param oldVal 原有值
	 */
	@Override
	public Changes compare(Object oldVal, ProceedingJoinPoint joinPoint, Audit audit) {
		Object newVal = SpelParser.parser(joinPoint,
				StringUtils.hasText(audit.newVal()) ? audit.newVal() : audit.spel());
		Changes compare = DataAuditor.compare(oldVal, newVal);
		auditLogHandleOptional.ifPresent(handle -> handle.handle(audit, compare));
		return compare;
	}

}
