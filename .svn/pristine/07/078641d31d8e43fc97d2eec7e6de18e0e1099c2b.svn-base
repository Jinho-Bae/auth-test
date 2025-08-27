package woori.itgaudit.controller;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import woori.itgaudit.dto.AuthRecordCondition;
import woori.itgaudit.dto.AuthRecordResponse;
import woori.itgaudit.service.AuthRecordService;
import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthVO;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;

@Controller
@RequestMapping(value="/audit")
public class AuthRecordController {

	private static Logger logger = LoggerFactory.getLogger(AuthRecordController.class);
	
	/** AuditService */
	@Resource(name = "authRecordService")
	private AuthRecordService authRecordService;
	
	/** UsersLogService */
	@Autowired
	private UsersLogService usersLogService;
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;
	
	@RequestMapping( value = "/api/auth-record", method = RequestMethod.POST )
	@ResponseBody
	public List<AuthRecordResponse> retrieveAuthRecord(@RequestBody AuthRecordCondition authRecordCondition, HttpServletRequest request, ModelMap model) {
		logger.info("URL : " + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "006_000_000_000_000";
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();
		String userIp = request.getRemoteAddr();
		String reqUrl = request.getRequestURL().toString();
		
		//step2 : 권한체크 및 모델 적재
		int tgtMenuAuthLv = 0;
		JSONArray menuAuthListArray = new JSONArray();
		String jsonData = "";
		try {
			//jsonData = CommonUtil.httpConnectionJson(ssoUserId, currentAppCd, currentMenuCd);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			menuAuthVO.setAppCd(currentAppCd);
			menuAuthVO.setMenuCd(currentMenuCd);
			jsonData = authService.menuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			tgtMenuAuthLv = Integer.parseInt(jsonObj.get("tgtMenuAuthLv").toString());
			menuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## auth json ERROR #############");	
			//e.printStackTrace();
		}
		if (tgtMenuAuthLv < 1) {
			return new ArrayList<AuthRecordResponse>();
		}
		model.addAttribute("tgtMenuAuthLv", 		tgtMenuAuthLv);
		model.addAttribute("menuAuthListArray", 	menuAuthListArray);		
		
		//step2-1 : APP관리자 권한 추출 및 모델 적재
		JSONArray mgrMenuAuthListArray = new JSONArray();
		try {
			//jsonData = CommonUtil.httpConnectionJsonMgr(ssoUserId);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			jsonData = authService.mgrMenuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			mgrMenuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## mgr auth json ERROR #############");	
			//e.printStackTrace();
		}
		model.addAttribute("mgrMenuAuthListArray", 	mgrMenuAuthListArray);		
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);			
		
		//step4 : 원래 로직
		return authRecordService.retrieveAuthRecord(authRecordCondition);
	}
	
	@RequestMapping( value = "/api/auth-record-count", method = RequestMethod.POST )
	@ResponseBody
	public int authRecordCount(@RequestBody AuthRecordCondition authRecordCondition, HttpServletRequest request, ModelMap model) {
		logger.info("URL : " + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "006_000_000_000_000";
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();
		String userIp = request.getRemoteAddr();
		String reqUrl = request.getRequestURL().toString();
		
		//step2 : 권한체크 및 모델 적재
		int tgtMenuAuthLv = 0;
		JSONArray menuAuthListArray = new JSONArray();
		String jsonData = "";
		try {
			//jsonData = CommonUtil.httpConnectionJson(ssoUserId, currentAppCd, currentMenuCd);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			menuAuthVO.setAppCd(currentAppCd);
			menuAuthVO.setMenuCd(currentMenuCd);
			jsonData = authService.menuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			tgtMenuAuthLv = Integer.parseInt(jsonObj.get("tgtMenuAuthLv").toString());
			menuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## auth json ERROR #############");	
			//e.printStackTrace();
		}
		if (tgtMenuAuthLv < 1) {
			return -1;
		}
		model.addAttribute("tgtMenuAuthLv", 		tgtMenuAuthLv);
		model.addAttribute("menuAuthListArray", 	menuAuthListArray);		
		
		//step2-1 : APP관리자 권한 추출 및 모델 적재
		JSONArray mgrMenuAuthListArray = new JSONArray();
		try {
			//jsonData = CommonUtil.httpConnectionJsonMgr(ssoUserId);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			jsonData = authService.mgrMenuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			mgrMenuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## mgr auth json ERROR #############");	
			//e.printStackTrace();
		}
		model.addAttribute("mgrMenuAuthListArray", 	mgrMenuAuthListArray);		
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);			
		
		//step4 : 원래 로직
		return authRecordService.authRecordCount(authRecordCondition);
	}
	
	@RequestMapping (value = "/auth-record")
	public String authRecord(HttpServletRequest request, ModelMap model) {
		logger.info("URL : " + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "006_000_000_000_000";
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();
		String userIp = request.getRemoteAddr();
		String reqUrl = request.getRequestURL().toString();
		
		//step2 : 권한체크 및 모델 적재
		int tgtMenuAuthLv = 0;
		JSONArray menuAuthListArray = new JSONArray();
		String jsonData = "";
		try {
			//jsonData = CommonUtil.httpConnectionJson(ssoUserId, currentAppCd, currentMenuCd);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			menuAuthVO.setAppCd(currentAppCd);
			menuAuthVO.setMenuCd(currentMenuCd);
			jsonData = authService.menuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			tgtMenuAuthLv = Integer.parseInt(jsonObj.get("tgtMenuAuthLv").toString());
			menuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## auth json ERROR #############");	
			//e.printStackTrace();
		}
		if (tgtMenuAuthLv < 1) {
			return "redirect:/error/error1.jsp";
		}
		model.addAttribute("tgtMenuAuthLv", 		tgtMenuAuthLv);
		model.addAttribute("menuAuthListArray", 	menuAuthListArray);		
		
		//step2-1 : APP관리자 권한 추출 및 모델 적재
		JSONArray mgrMenuAuthListArray = new JSONArray();
		try {
			//jsonData = CommonUtil.httpConnectionJsonMgr(ssoUserId);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			jsonData = authService.mgrMenuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			mgrMenuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## mgr auth json ERROR #############");	
			//e.printStackTrace();
		}
		model.addAttribute("mgrMenuAuthListArray", 	mgrMenuAuthListArray);		
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);			
		
		//step4 : 원래 로직
		return "itgaudit/auditAuthRecord";
	}
	
	@RequestMapping (value = "/auth-record/download", method = RequestMethod.GET)
	public void authRecordExcelDownloadGET(@RequestParam("appCdList") List<String> appCdList,/**메뉴명 목록*/ 
			@RequestParam("srcFrom") String srcFrom,/**검색시작일*/ 
			@RequestParam("srcTo") String srcTo,/**검색종료일*/
			@RequestParam("srcUserDeptCd") String srcUserDeptCd,/**부서코드*/
			@RequestParam("srcUserDeptNm") String srcUserDeptNm,/**부서명*/
			@RequestParam("srcUserId") String srcUserId,/**사용자 사번*/
			@RequestParam("srcUserNm") String srcUserNm,/**사용자명*/
			@RequestParam("totalCnt") int totalCnt/**전체 건수*/ 
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception{
		logger.info("URL : " + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "006_000_000_000_000";
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();
		String userIp = request.getRemoteAddr();
		String reqUrl = request.getRequestURL().toString();
		
		//step2 : 권한체크 및 모델 적재
		int tgtMenuAuthLv = 0;
		JSONArray menuAuthListArray = new JSONArray();
		String jsonData = "";
		try {
			//jsonData = CommonUtil.httpConnectionJson(ssoUserId, currentAppCd, currentMenuCd);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			menuAuthVO.setAppCd(currentAppCd);
			menuAuthVO.setMenuCd(currentMenuCd);
			jsonData = authService.menuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			tgtMenuAuthLv = Integer.parseInt(jsonObj.get("tgtMenuAuthLv").toString());
			menuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## auth json ERROR #############");	
			//e.printStackTrace();
		}
		if (tgtMenuAuthLv < 1) {
			return;
		}
		model.addAttribute("tgtMenuAuthLv", 		tgtMenuAuthLv);
		model.addAttribute("menuAuthListArray", 	menuAuthListArray);		
		
		//step2-1 : APP관리자 권한 추출 및 모델 적재
		JSONArray mgrMenuAuthListArray = new JSONArray();
		try {
			//jsonData = CommonUtil.httpConnectionJsonMgr(ssoUserId);
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			jsonData = authService.mgrMenuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			mgrMenuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## mgr auth json ERROR #############");	
			//e.printStackTrace();
		}
		model.addAttribute("mgrMenuAuthListArray", 	mgrMenuAuthListArray);		
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);			
		
		//step4 : 원래 로직
		StringBuilder sb = new StringBuilder();
		
		AuthRecordCondition authRecordCondition = new AuthRecordCondition();
		authRecordCondition.setAppCdList(appCdList);
		authRecordCondition.setSrcFrom(srcFrom);
		authRecordCondition.setSrcTo(srcTo);
		authRecordCondition.setSrcUserDeptCd(srcUserDeptCd);
		authRecordCondition.setSrcUserDeptNm(srcUserDeptNm);
		authRecordCondition.setSrcUserId(srcUserId);
		authRecordCondition.setSrcUserNm(srcUserNm);
		authRecordCondition.setTotalCnt(totalCnt);
		
		sb.append("권한변경이력");
		sb.append("[").append(authRecordCondition.getSrcFrom()).append("~").append(authRecordCondition.getSrcTo()).append("]");
		response.setContentType("application/zip");
		response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + URLEncoder.encode(sb.toString(), "UTF-8") + ".zip;");
		authRecordService.authRecordExcelDownload(authRecordCondition, response.getOutputStream());
		
	}
}
