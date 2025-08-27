package woori.com.controller;

import java.util.HashMap;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import woori.com.util.CommonUtil;
import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthVO;
import woori.itguser.service.UserService;
import woori.itguser.service.UserVO;

@Controller
public class BridgeController {
	static final String encryptionKey	= "!insight.woorifg";
	static final String appCd		 	= "itg_authmgr";

	/** UserService */
	@Resource(name = "userService")
	private UserService userService;	
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;
	
	private static final Logger logger = LoggerFactory.getLogger(BridgeController.class);
	
	//브리지 콘트롤러
	@RequestMapping(value = "/bridge.do")	 
	public String bridge(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String returnPage = null;
		
		//암호화한 사용자 사번을 복호화하여 권한체크 및 세션에 저장한다.
		String encId 	= request.getParameter("encId");
		String encryptValue	 = request.getParameter("FINDATA");  // 암호화된 사용자 정보
		String decId 	= "";
		int tgtMenuAuthLv = 0;
		JSONArray menuAuthListArray = new JSONArray();
		String jsonData = "";		
		try {
			//step0 : 사번 복호화
			if (encryptValue == null || "".equals(encryptValue)) {
				decId	= CommonUtil.decryptAES(encId, encryptionKey).trim();
				session.setAttribute("encId", encId);
				logger.info("decId from encId : " + decId);
			} else {
				String decStrAES = "";
				if (encryptValue != null) {
					decStrAES = CommonUtil.decryptAES(encryptValue, encryptionKey).trim(); // 암호화된 사용자정보 복호화 처리
				}
				org.json.JSONObject jsonObj = new org.json.JSONObject(decStrAES);
				decId = jsonObj.getString("USER_ID");
				session.setAttribute("FINDATA", encryptValue);
				logger.info("decId from FINDATA = " + decId);
			}
			//step0-1 : userType체크 
			UserVO userVO = new UserVO();
			userVO.setUserId(decId);
			HashMap<String, Object> userMap = userService.selectUserNew(userVO);
			String userType = userMap.get("USER_TYPE").toString();				
			
			//step1 : 권한체크
			//jsonData = CommonUtil.httpConnectionJson(decId, appCd, "000_000_000_000_000");
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(decId);
			menuAuthVO.setAppCd(appCd);
			menuAuthVO.setMenuCd("000_000_000_000_000");
			jsonData = authService.menuAuthJsonListNew(menuAuthVO);
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			tgtMenuAuthLv = Integer.parseInt(jsonObj.get("tgtMenuAuthLv").toString());
			menuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");				
			
			//APP 자체에 EDIT권한이 아니면 튕겨낸다.
			if (tgtMenuAuthLv < 1) {
				return "redirect:/error/error1.jsp";
			}
			//APP 하위 메뉴에 authLv가 1인 메뉴가 하나도 없으면 튕겨낸다.
			int lv1Cnt = 0;
			String menuUrl = "";
			for (int i=0 ; i<menuAuthListArray.size() ; i++) {
				JSONObject menuAuthObj = (JSONObject) menuAuthListArray.get(i);
				if (!"0".equals(menuAuthObj.get("MENU_DEPTH").toString())) {
					if (Integer.parseInt(menuAuthObj.get("AUTH_LV").toString()) >= 1) {
						//관리자관리(001_000_000_000_000)는 슈퍼관리자가 아닐경우엔 bypass시킨다.
						if ( ("001_000_000_000_000".equals(menuAuthObj.get("MENU_CD").toString()) && !"SS".equals(userType)) == false) {
							lv1Cnt++;
							if (menuAuthObj.get("MENU_URL") != null) {
								menuUrl = menuAuthObj.get("MENU_URL").toString();
								break;
							}								
						}
					}							
				}
			}
			if (lv1Cnt == 0) {
				return "redirect:/error/error1.jsp";
			}
			
			//step3 : userId 및 userType 세션저장
			session.setAttribute("SSOID", decId);
			if (userType != null && !"".equals(userType)) {
				session.setAttribute("userType", userType);
			} else {
				session.setAttribute("userType", "");
			}
			
			//step4 : reqUrl이 있으면 해당 url로 포워딩 없으면 lv3인 첫번째 메뉴로 포워딩
			String reqUrl 	= request.getParameter("reqUrl");
			if (reqUrl!=null && !"".equals(reqUrl)) {
				if (reqUrl.indexOf("http") > -1) {
					return "redirect:/error/error1.jsp";	//reqUrl은 내부서버로만 동작해야 함
				}					
				return "redirect:"+reqUrl;
			} else {
				if (!"".equals(menuUrl)) {
					return "redirect:"+menuUrl;
				} else {
					return "redirect:/error/error1.jsp";
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.debug(e.toString());
		}			

		
		
		return returnPage;
	}
	
}
