package woori.itgaudit.service;

import java.io.OutputStream;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import woori.itgaudit.dto.AuditCondition;
import woori.itgaudit.dto.AuditResponse;

public interface AuditService {

	List<AuditResponse> retrieveAuthMart(AuditCondition auditCondition);
	
	int retrieveAuthMartCount(AuditCondition auditCondition);
	
	void downloadCsv(AuditCondition auditCondition, HttpServletResponse response);

	void downloadExcel(AuditCondition auditCondition, OutputStream out);

}
