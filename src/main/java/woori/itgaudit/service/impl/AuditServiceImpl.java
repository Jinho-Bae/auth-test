package woori.itgaudit.service.impl;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import au.com.bytecode.opencsv.CSVWriter;
import woori.itgaudit.dto.AuditCondition;
import woori.itgaudit.dto.AuditResponse;
import woori.itgaudit.repository.AuditMapper;
import woori.itgaudit.service.AuditService;

@Service("auditService")
public class AuditServiceImpl implements AuditService {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(AuditServiceImpl.class);

	@Resource(name="auditMapper")
	private AuditMapper auditMapper;
	
	@Override
	public List<AuditResponse> retrieveAuthMart(AuditCondition auditCondition) {
		// 하위메뉴 제외(subMenuExclYn) 값(Y|N)에 따라 쿼리 분기
		if ("Y".equalsIgnoreCase(auditCondition.getSubMenuExclYn())) {
			return auditMapper.selectAuthMartTopMenu(auditCondition);
		} else {
			return auditMapper.selectAuthMartSubMenu(auditCondition);
		}
	}

	@Override
	public int retrieveAuthMartCount(AuditCondition auditCondition) {
		if ("Y".equalsIgnoreCase(auditCondition.getSubMenuExclYn())) {
			return auditMapper.selectAuthMartTopMenuCount(auditCondition);
		} else {
			return auditMapper.selectAuthMartSubMenuCount(auditCondition);
		}
	}
	
	@Override
	public void downloadCsv(AuditCondition auditCondition, HttpServletResponse response) {
		// pagination 처리 안되게 값 변경
		auditCondition.setPageNo(0);
		auditCondition.setPageSize(0);
		
		CSVWriter cw = null;
		List<AuditResponse> listCsv = null;
		try {
			cw = new CSVWriter(new OutputStreamWriter (response.getOutputStream(),"EUC-KR"),',','"');
			String[] columnsTitle = new String[] {"순번", "최상위메뉴명", "하위메뉴명", "부서코드", "부서명", "행번", "직원명", 
					"권한존재여부", "권한부여일", "최종접속일", "권한회수일", "권한부여사유", "권한회수사유"};
			cw.writeNext(columnsTitle);
			
			if ("Y".equalsIgnoreCase(auditCondition.getSubMenuExclYn())) {
				listCsv = auditMapper.selectAuthMartTopMenu(auditCondition);
			} else {
				listCsv = auditMapper.selectAuthMartSubMenu(auditCondition);
			}
			
			if (listCsv != null && listCsv.size() > 0) {
				for (AuditResponse item : listCsv) {
					String[] data = new String[columnsTitle.length];
					List<String> tempList = new ArrayList<String>();
					tempList.add(item.getOrder());
					tempList.add(item.getMenuNmTop());
					tempList.add(item.getMenuNm());
					tempList.add(item.getUserDeptCd());
					tempList.add(item.getUserDeptNm());
					tempList.add(item.getUserId());
					tempList.add(item.getUserNm());
					tempList.add(item.getAuthYn());
					tempList.add(item.getHstDtmC());
					tempList.add(item.getMaxAccessDtm());
					tempList.add(item.getHstDtmD());
					tempList.add(item.getSrNoC());
					tempList.add(item.getSrNoD());
					
					tempList.toArray(data);
					
					cw.writeNext(data);
				}
			}
			
			cw.flush();
		} catch (UnsupportedEncodingException e) {
			LOGGER.error("### AuditService.downloadCsv() Exception : ", e);
		} catch (IOException e) {
			LOGGER.error("### AuditService.downloadCsv() Exception : ", e);
		} finally {
			if(cw != null) {
				try {
					cw.close();
				} catch (IOException e) {
					LOGGER.error("### AuditService.downloadCsv() Exception : ", e);
				}
			}
		}
	}

	@Override
	public void downloadExcel(AuditCondition auditCondition, OutputStream out) {
		// pagination 처리 안되게 값 변경
		auditCondition.setPageNo(0);
		auditCondition.setPageSize(0);
		
		ZipOutputStream zos = null;
		try {
			zos = new ZipOutputStream(out);
			
			byte[] bins = null;
			int limit = 50000;
			int mkFileCount = 100000;
			int downloadCount;
			if ("Y".equalsIgnoreCase(auditCondition.getSubMenuExclYn())) {
				downloadCount = auditMapper.selectAuthMartTopMenuCount(auditCondition);
			} else {
				downloadCount = auditMapper.selectAuthMartSubMenuCount(auditCondition);
			}
			int fileCnt = downloadCount / mkFileCount + (downloadCount % mkFileCount > 0 ? 1 : 0);
			
			List<AuditResponse>resLst = new ArrayList<AuditResponse>(limit);
			
			StringBuilder fileNameSb = new StringBuilder();
			fileNameSb.append("권한현황");
//			fileNameSb.append("[").append(authRecordCondition.getSrcFrom()).append("~").append(authRecordCondition.getSrcTo()).append("]");
			
			outer: for(int i = 0 ; i < fileCnt ; i++) {
				int cur = i * (mkFileCount/limit);
				String fileName = fileNameSb.toString() + String.format("%03d", i) + ".csv";
				ZipEntry entry = new ZipEntry(fileName);
				entry.setTime(System.currentTimeMillis());
				zos.putNextEntry(entry);
				for(int j = 0 ; j < (mkFileCount/limit) ; j ++) {
					int offset = (cur + j) * limit;
					auditCondition.setOffset(offset);
					auditCondition.setLimit(limit);
					resLst.clear();
					if ("Y".equalsIgnoreCase(auditCondition.getSubMenuExclYn())) {
						resLst.addAll(auditMapper.selectAuthMartTopMenu(auditCondition));
					} else {
						resLst.addAll(auditMapper.selectAuthMartSubMenu(auditCondition));
					}
					StringBuilder sb = new StringBuilder();
					if (j == 0) {//제목
						sb.append("순번").append(",")
						.append("최상위메뉴명").append(",")
						.append("하위메뉴명").append(",")
						.append("부서코드").append(",")
						.append("부서명").append(",")
						.append("행번").append(",")
						.append("직원명").append(",")
						.append("권한존재여부").append(",")
						.append("권한부여일").append(",")
						.append("최종접속일").append(",")
						.append("권한회수일").append(",")
						.append("권한부여사유").append(",")
						.append("권한회수사유").append(",")
						.append(System.lineSeparator());
					}
					
					for(AuditResponse vo : resLst) {
						sb.append(vo.getOrder()).append(",")
						.append("\"").append(vo.getMenuNmTop().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append("\"").append(vo.getMenuNm().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append(vo.getUserDeptCd()).append(",")
						.append("\"").append(vo.getUserDeptNm().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append(vo.getUserId()).append(",")
						.append("\"").append(vo.getUserNm().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append(vo.getAuthYn()).append(",")
						.append(vo.getHstDtmC()).append(",")
						.append(vo.getMaxAccessDtm()).append(",")
						.append(vo.getHstDtmD()).append(",")
						.append("\"").append(vo.getSrNoC().replaceAll("\"", "\"\"")).append("\"").append(",")
						.append("\"").append(vo.getSrNoD().replaceAll("\"", "\"\"")).append("\"").append(",")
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
			LOGGER.error("### AuditService.downloadExcel() Exception : ", e);
		} finally {
			if (zos != null) {
				try {
					zos.close();
				} catch (IOException e) {
					LOGGER.error("### AuditService.downloadExcel() Exception : ", e);
				}
			}
		}
	}


}
