package cn.populartech.popular.common.audit.handle;

import cn.populartech.popular.admin.api.entity.SysAuditLog;
import cn.populartech.popular.common.audit.annotation.Audit;
import org.javers.core.Changes;

import java.util.List;

/**
 * @author popular
 * @date 2023/2/26
 *
 * 审计日志处理器
 */
public interface IAuditLogHandle {

	void handle(Audit audit, Changes changes);

	void asyncSend(List<SysAuditLog> auditLogList);

}
