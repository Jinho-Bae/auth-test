package woori.itgaudit.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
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

import woori.itgaudit.dto.AuditCondition;
import woori.itgaudit.dto.AuditResponse;
import woori.itgaudit.service.AuditService;
import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthVO;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;

@Controller
@RequestMapping(value="/audit")
public class AuditController {
	
	private static Logger LOGGER = LoggerFactory.getLogger(AuditController.class);

	/** AuditService */
	@Resource(name = "auditService")
	private AuditService auditService;
	
	/** UsersLogService */
	@Autowired
	private UsersLogService usersLogService;
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;
	
	static private final String currentAppCd = "itg_authmgr";
	static private final String currentMenuCd = "006_000_000_000_000";
	
	@RequestMapping( value = "/api/auth-mart", method = RequestMethod.POST )
	@ResponseBody
	public List<AuditResponse> retrieveAuthMart(@RequestBody AuditCondition auditCondition, HttpServletRequest request) {
		
		LOGGER.info("URL : " + request.getRequestURI());
		LOGGER.debug("auditCondition : " + auditCondition.toString());
		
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
			LOGGER.info("########## auth json ERROR #############");	
		}
		if (tgtMenuAuthLv < 1) {
			return new ArrayList<AuditResponse>();
		}
		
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
			LOGGER.info("########## mgr auth json ERROR #############");	
		}
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);
		
		//step4 : 원래 로직
		
		return auditService.retrieveAuthMart(auditCondition);
	}
	
	@RequestMapping( value = "/api/auth-mart-count", method = RequestMethod.POST )
	@ResponseBody
	public int retrieveAuthMartCount(@RequestBody AuditCondition auditCondition, HttpServletRequest request) {
		
		LOGGER.debug("auditCondition : " + auditCondition.toString());
		return auditService.retrieveAuthMartCount(auditCondition);
	}
	
	@RequestMapping( value = "/api/auth-mart/excel", method = RequestMethod.GET )
	@ResponseBody
	public void downloadAuthMartExcel(@RequestParam(value="appCd", required=false) String[] appCd
			, @RequestParam(value="authYn", required=false) String authYn
			, @RequestParam(value="subMenuExclYn", required=false) String subMenuExclYn
			, @RequestParam(value="userDeptCd", required=false) String userDeptCd
			, @RequestParam(value="userDeptNm", required=false) String userDeptNm
			, @RequestParam(value="userId", required=false) String userId
			, @RequestParam(value="userNm", required=false) String userNm
			, @RequestParam(value="criteria", required=false) String criteria
			, @RequestParam(value="startDate", required=false) String startDate
			, @RequestParam(value="endDate", required=false) String endDate
			, HttpServletRequest request, HttpServletResponse response) {
		
		LOGGER.info("URL : " + request.getRequestURI());
		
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
			LOGGER.info("########## auth json ERROR #############");	
		}
		if (tgtMenuAuthLv < 1) {
			return;
		}
		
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
			LOGGER.info("########## mgr auth json ERROR #############");	
			//e.printStackTrace();
		}
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);
		
		//step4 : 원래 로직
		
		AuditCondition auditCondition = new AuditCondition();
		auditCondition.setAppCd(appCd);
		auditCondition.setAuthYn(authYn);
		auditCondition.setSubMenuExclYn(subMenuExclYn);
		auditCondition.setUserDeptCd(userDeptCd);
		auditCondition.setUserDeptNm(userDeptNm);
		auditCondition.setUserId(userId);
		auditCondition.setUserNm(userNm);
		auditCondition.setCriteria(criteria);
		auditCondition.setStartDate(startDate);
		auditCondition.setEndDate(endDate);
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("권한현황");
		response.setContentType("application/zip");
		try {
			response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + URLEncoder.encode(sb.toString(), "UTF-8") + ".zip;");
			auditService.downloadExcel(auditCondition, response.getOutputStream());
		} catch (UnsupportedEncodingException e) {
			LOGGER.error("### AuditController.downloadAuthMartExcel() Exception : ", e);
		} catch (IOException e) {
			LOGGER.error("### AuditController.downloadAuthMartExcel() Exception : ", e);
		}
	}
	
	@RequestMapping( value = "/auth-mart" )
	public String authMart(HttpServletRequest request, ModelMap model) {
		LOGGER.info("URL : " + request.getRequestURI());
		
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
			LOGGER.info("########## auth json ERROR #############");	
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
			LOGGER.info("########## mgr auth json ERROR #############");	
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
		
		return "itgaudit/auditAuthMart";
	}
}
