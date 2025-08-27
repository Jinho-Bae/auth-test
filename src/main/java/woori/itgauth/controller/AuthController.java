package woori.itgauth.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import woori.com.util.StringUtil;
import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthHstVO;
import woori.itgmenu.service.MenuAuthVO;
import woori.itgmenu.service.MenuService;
import woori.itguser.service.UserService;
import woori.itguser.service.UserVO;
import woori.itgusersync.service.UserSyncService;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;

@Controller
@RequestMapping(value="/auth")
public class AuthController {

	private static Logger logger = LoggerFactory.getLogger(AuthController.class);

	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;
	
	/** UserSyncService */
	@Resource(name = "userSyncService")
	private UserSyncService userSyncService;

	/** UserService */
	@Resource(name = "userService")
	private UserService userService;	
	
	/** MenuService */
	@Resource(name = "menuService")
	private MenuService menuService;	
	
	/** UsersLogService */
	@Autowired
	private UsersLogService usersLogService;
	
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/authMulti.do")
	public String authMulti(@ModelAttribute("userVO") UserVO userVO, HttpServletRequest request, ModelMap model) throws Exception {
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "005_000_000_000_000";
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
		MenuAuthVO menuAuthVO = new MenuAuthVO();
		menuAuthVO.setUserId("dummy");
		menuAuthVO.setGrpId(0);
		
		List<HashMap<String,Object>> menuAuthListOuterJoin = new ArrayList<HashMap<String,Object>>();
		menuAuthListOuterJoin = menuService.selectMenuAuthListWithUserIdGrpIdOuterJoinNew(menuAuthVO);
		model.addAttribute("userVO", 					userVO);
		model.addAttribute("menuAuthListOuterJoin", 	menuAuthListOuterJoin);		
		
		//로그인한 사용자가 접근가능한 APP_CD 추출(AUTH_LV가 1이상 MENU_AUTH 추출) 피봇으로 ,구분자로 가져옴 (ai_mgr,ai_user,...)
		String sessionUserType = session.getAttribute("userType").toString();
		UserVO ssoUserVO = new UserVO();
		ssoUserVO.setUserId(ssoUserId);
		ssoUserVO.setUserType(sessionUserType);
		String ssoAppSum = userService.selectAppSumNew(ssoUserVO);
		model.addAttribute("ssoAppSum", ssoAppSum);			
		
		return "/itgauth/authMulti";
	}
	
	@RequestMapping(value = "/mergeAuthMultiJson.do")
	@ResponseBody
	public String mergeAuthMulti(HttpServletRequest request, ModelMap model) throws Exception {
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();		
		
		JSONObject obj = new JSONObject();
		try {
			logger.info("#AuthController.mergeAuthMultu START");
			try {
				//SR_NO, SR_DES
				String srNo = (request.getParameter("menuAuthMergeSrNo") == null) ? "" : String.valueOf(request.getParameter("menuAuthMergeSrNo").trim());				
				String srDes = (request.getParameter("menuAuthMergeUpdDesc") == null) ? "" : String.valueOf(request.getParameter("menuAuthMergeUpdDesc").trim());
				
				//권한데이터들
				String appCd[] 		= request.getParameterValues("appCd");
				String menuCd[] 	= request.getParameterValues("menuCd");
				String userId[] 	= request.getParameterValues("userId");
				String admYn[] 		= request.getParameterValues("admYn");
				String viewGrayYn[] = request.getParameterValues("viewGrayYn");
				String editGrayYn[] = request.getParameterValues("editGrayYn");
				String viewAuthYn[] = request.getParameterValues("viewAuthYn");
				String editAuthYn[] = request.getParameterValues("editAuthYn");
				
				List<MenuAuthHstVO> tmpMenuAuthHstList = new ArrayList<MenuAuthHstVO>();
				for (int i = 0; i < appCd.length; i++) {
					MenuAuthHstVO menuAuthHstVO = new MenuAuthHstVO();
					menuAuthHstVO.setHstId(ssoUserId);					
					menuAuthHstVO.setAppCd(appCd[i]);
					menuAuthHstVO.setMenuCd(menuCd[i]);
					menuAuthHstVO.setUserId("dummy");
					menuAuthHstVO.setGrpId(0);
					menuAuthHstVO.setAuthTgt("USER");
					menuAuthHstVO.setViewGrayYn(viewGrayYn[i]);
					menuAuthHstVO.setEditGrayYn(editGrayYn[i]);
					menuAuthHstVO.setViewAuthYn(viewAuthYn[i]);
					menuAuthHstVO.setEditAuthYn(editAuthYn[i]);
					menuAuthHstVO.setSrNo(srNo);
					menuAuthHstVO.setSrDes(srDes);
					menuAuthHstVO.setFstCreId(ssoUserId);
					menuAuthHstVO.setLstChgId(ssoUserId);
					tmpMenuAuthHstList.add(menuAuthHstVO);
				}
				
				//회사 또는 개인
				String multiType = (request.getParameter("multiType") == null) ? "" : String.valueOf(request.getParameter("multiType").trim());
				if ("company".equals(multiType)) {
					String userComDis = (request.getParameter("userComDis") == null) ? "" : String.valueOf(request.getParameter("userComDis").trim());
					if ("우리은행".equals(userComDis) || "우리에프아이에스".equals(userComDis)) {
						authService.mergeAuthMultiForCompany(userComDis, tmpMenuAuthHstList);
					}
				} else if ("person".equals(multiType)) {
					//권한부여할 대상자 사번들
					String targetUserIds = (request.getParameter("userIds") == null) ? "" : String.valueOf(request.getParameter("userIds").trim());
					authService.mergeAuthMultiForPerson(targetUserIds, tmpMenuAuthHstList);
				}
				obj.put("RESULT", "OK");
				
			} catch (Exception e) {
				logger.error("#authService.mergeAuthMultu() Exception : " + e.toString());
			}
			logger.info("#AuthController.mergeAuthMultu END");
    	} catch (Exception e) {
			logger.error("Exception Occured", e);
			obj.put("RESULT", "ERROR");
    	}			
		return StringUtil.filterXSS(obj.toString());
	}
	
	
	
	
	
	
	
	
/* 8월 31일 특정인원 이슈알럿 권한 일괄 부여시 1회성으로 사용되던 로직 
	@RequestMapping(value = "/deleteAuth.do")
	@ResponseBody	
	public String deleteAuth(HttpServletRequest request, ModelMap model) throws Exception {
		JSONObject obj = new JSONObject();
		try {
			logger.info("#AuthController.deleteAuth START");
			try {
				//권한해제할 app코드
				String targetAppCd = (request.getParameter("delAppCd") == null) ? "" : String.valueOf(request.getParameter("delAppCd").trim());
				//권한해제시 예외처리할 사번들
				String exceptUserIds = (request.getParameter("exceptUserIds") == null) ? "" : String.valueOf(request.getParameter("exceptUserIds").trim());
				
				if (!"".equals(targetAppCd)) {
					MenuAuthVO menuAuthVO = new MenuAuthVO();
					menuAuthVO.setAppCd(targetAppCd);					
					
					String[] userIdArr = exceptUserIds.split(",");
					List<MenuAuthVO> tmpMenuAuthList = new ArrayList<MenuAuthVO>();
					MenuAuthVO tmpMenuAuthVO = new MenuAuthVO();
					for (String userId : userIdArr) {
						tmpMenuAuthVO.setUserId(userId);
						tmpMenuAuthList.add(tmpMenuAuthVO);
					}
					menuAuthVO.setMenuAuthList(tmpMenuAuthList);
					
					authService.deleteAuth(menuAuthVO);
					obj.put("RESULT", "OK");					
				}

			} catch (Exception e) {
				logger.error("#authService.deleteAuth() Exception : " + e.toString());
			}
			logger.info("#AuthController.deleteAuth END");
    	} catch (Exception e) {
			logger.error("Exception Occured", e);
			obj.put("RESULT", "ERROR");
    	}			
		return StringUtil.filterXSS(obj.toString());
	}		
	
	@RequestMapping(value = "/insertAuth.do")
	@ResponseBody	
	public String insertAuth(HttpServletRequest request, ModelMap model) throws Exception {
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();		
		
		JSONObject obj = new JSONObject();
		try {
			logger.info("#AuthController.insertAuth START");
			try {
				//SR_NO, SR_DES
				String srNo = (request.getParameter("srNo") == null) ? "" : String.valueOf(request.getParameter("srNo").trim());				
				String srDes = (request.getParameter("srDes") == null) ? "" : String.valueOf(request.getParameter("srDes").trim());
				
				//권한부여할 app코드
				String targetAppCd = (request.getParameter("insAppCd") == null) ? "" : String.valueOf(request.getParameter("insAppCd").trim());
				//권한부여할 대상자 사번들
				String targetUserIds = (request.getParameter("insUserIds") == null) ? "" : String.valueOf(request.getParameter("insUserIds").trim());
				if (!"".equals(targetAppCd) && !"".equals(targetUserIds)) {
					String[] userIdArr = targetUserIds.split(",");
					MenuAuthHstVO menuAuthHstVO = new MenuAuthHstVO();
					menuAuthHstVO.setHstId(ssoUserId);
					menuAuthHstVO.setSrNo(srNo);
					menuAuthHstVO.setSrDes(srDes);
					menuAuthHstVO.setAppCd(targetAppCd);
					for (String userId : userIdArr) {
						menuAuthHstVO.setUserId(userId);
						authService.insertAuth(menuAuthHstVO);
					}
					obj.put("RESULT", "OK");					
				}
			} catch (Exception e) {
				logger.error("#authService.insertAuth() Exception : " + e.toString());
			}
			logger.info("#AuthController.insertAuth END");
    	} catch (Exception e) {
			logger.error("Exception Occured", e);
			obj.put("RESULT", "ERROR");
    	}			
		return StringUtil.filterXSS(obj.toString());
	}	
*/	
	
	// 특정사용자에 대한 모든 메뉴의 auth정보를 리턴
	// bigmain에서만 사용
	@SuppressWarnings("unchecked")
	@RequestMapping(value="/getAllMenuAuthJson.do", produces = "application/json;charset=utf-8")
	@ResponseBody
	protected String menuAllAuthJsonListNew(@ModelAttribute("menuAuthVO") MenuAuthVO menuAuthVO) throws Exception {
		
		String jsonData = authService.menuAllAuthJsonListNew(menuAuthVO);
		if (jsonData != null) {
			return StringUtil.filterXSS(jsonData);
		} else {
			return "{}";
		}

	}
	
	// 사용자권한 Json 리스트 리턴
	// ~/auth/getMenuAuthJson.do?appCd=bigmain&menuCd=000_000_000_000_000&userId=90165901
	@SuppressWarnings("unchecked")
	@RequestMapping(value="/getMenuAuthJson.do", produces = "application/json;charset=utf-8")
	@ResponseBody
	protected String menuAuthJsonListNew(@ModelAttribute("menuAuthVO") MenuAuthVO menuAuthVO) throws Exception {
		
		String jsonData = authService.menuAuthJsonListNew(menuAuthVO);
		if (jsonData != null) {
			return StringUtil.filterXSS(jsonData);
		} else {
			return "{}";
		}		
		
	}
	
	// 관리자권한 Json 리스트 리턴 (각 관리자 어플리케이션(ex.ai_mgr, wpbdalertmgr, itg_authmgr, woori_etl_admin)의 GNB영역에 들어갈 관리자어플리케이션의 링크들)
	// ~/auth/getMgrMenuAuthJson.do?userId=90165901
	@SuppressWarnings("unchecked")
	@RequestMapping(value="/getMgrMenuAuthJson.do", produces = "application/json;charset=utf-8")
	@ResponseBody
	protected String mgrMenuAuthJsonListNew(@ModelAttribute("menuAuthVO") MenuAuthVO menuAuthVO) throws Exception {
		
		String jsonData = authService.mgrMenuAuthJsonListNew(menuAuthVO);
		if (jsonData != null) {
			return StringUtil.filterXSS(jsonData);
		} else {
			return "{}";
		}			
		
	}
	
}
