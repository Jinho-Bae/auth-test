package woori.itgaudit.service;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import woori.itgaudit.dto.AuthRecordCondition;
import woori.itgaudit.dto.AuthRecordResponse;

public interface AuthRecordService {

	List<AuthRecordResponse> retrieveAuthRecord(AuthRecordCondition authRecordCondition);

	int authRecordCount(AuthRecordCondition authRecordCondition);

	void authRecordExcelDownload(AuthRecordCondition authRecordCondition,  OutputStream out) throws IOException;

}
