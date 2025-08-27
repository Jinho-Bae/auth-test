package woori.itgaudit.service.impl;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import woori.itgaudit.dto.AuthRecordCondition;
import woori.itgaudit.dto.AuthRecordResponse;
import woori.itgaudit.repository.AuthRecordMapper;
import woori.itgaudit.service.AuthRecordService;

@Service("authRecordService")
public class AuthRecordServiceImpl implements AuthRecordService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AuthRecordServiceImpl.class);
	
	@Resource(name="authRecordMapper")
	private AuthRecordMapper authRecordMapper;

	@Override
	public List<AuthRecordResponse> retrieveAuthRecord(AuthRecordCondition authRecordCondition) {
		
		return authRecordMapper.selectAuthRecord(authRecordCondition);
	}

	@Override
	public int authRecordCount(AuthRecordCondition authRecordCondition) {
		
		return authRecordMapper.selectAuthRecordCount(authRecordCondition);
	}

	@Override
	public void authRecordExcelDownload(AuthRecordCondition authRecordCondition, OutputStream out) throws IOException {
		
		ZipOutputStream zos = null;
		try {
			zos = new ZipOutputStream(out);
			
			byte[] bins = null;
			int limit = 50000;
			int mkFileCount = 100000;
			int downloadCount = authRecordCondition.getTotalCnt();		
			int fileCnt = downloadCount / mkFileCount + (downloadCount % mkFileCount > 0 ? 1 : 0);
			
			List<AuthRecordResponse>resLst = new ArrayList<AuthRecordResponse>(limit);
			
			StringBuilder fileNameSb = new StringBuilder();
			fileNameSb.append("권한변경이력");
			fileNameSb.append("[").append(authRecordCondition.getSrcFrom()).append("~").append(authRecordCondition.getSrcTo()).append("]");
			
			outer: for(int i = 0 ; i < fileCnt ; i++) {
				int cur = i * (mkFileCount/limit);
				String fileName = fileNameSb.toString() + String.format("%03d", i) + ".csv";
				ZipEntry entry = new ZipEntry(fileName);
				entry.setTime(System.currentTimeMillis());
				zos.putNextEntry(entry);
				for(int j = 0 ; j < (mkFileCount/limit) ; j ++) {
					int offset = (cur + j) * limit;
					authRecordCondition.setOffset(offset);
					authRecordCondition.setLimit(limit);
					resLst.clear();
					resLst.addAll(authRecordMapper.selectAuthRecordExcelList(authRecordCondition));
					StringBuilder sb = new StringBuilder();
					if (j == 0) {//제목
						sb.append("순번").append(",")
						.append("일자").append(",")
						.append("부서코드").append(",")
						.append("부서명").append(",")
						.append("사용자 사번").append(",")
						.append("사용자명").append(",")
						.append("최상위메뉴명").append(",")
						.append("하위메뉴명").append(",")
						.append("부여/회수구분").append(",")
						.append("사유").append(",")
						.append(System.lineSeparator());
					}
					
					for(AuthRecordResponse vo : resLst) {
						sb.append(vo.getRn()).append(",")
						.append(vo.getHstDtm()).append(",")
						.append(vo.getUserDeptCd()).append(",")
						.append("\"").append(vo.getUserDeptNm().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append(vo.getUserId()).append(",")
						.append("\"").append(vo.getUserNm().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append("\"").append(vo.getMenuNmTop().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append("\"").append(vo.getMenuNm().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append(vo.getHstCud()).append(",")
						.append("\"").append(vo.getSrNo().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append(System.lineSeparator());
					}
					
					bins = sb.toString().getBytes(Charset.forName("MS949"));
					StreamUtils.copy(bins, zos);
					if(downloadCount < offset || resLst.size() < limit) {
						break outer;
					}
				}
				zos.closeEntry();
			}
			zos.finish();
		} catch (Exception e) {
			LOGGER.error("### AuthRecordService.authRecordExcelDownload() Exception : ", e);
		} finally {
			if (zos != null) {
				zos.close();
			}
		}
	}

//	private String nullCheck(String obj, String defaultStr) {
//		String result = defaultStr;
//		
//		if(obj != null && !"".equals(obj)) {
//			result = String.valueOf(obj);
//		}
//		
//		return result;
//	}
	
}
