package woori.com.controller;

import java.util.HashMap;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import woori.com.util.CommonUtil;
import woori.itguser.service.UserService;
import woori.itguser.service.UserVO;

@Controller
public class SsoController {

	/** UserService */
	@Resource(name = "userService")
	private UserService userService;	
	
	/**
	 * SSO정보를 처리한다.
	 * @param request
	 * @return String
	 * @exception Exception
	 */
	@RequestMapping(value = "/checkLoginInfo2.do")	 
	public String checkLoginInfo2(HttpServletRequest request) throws Exception {
		
		// 전달 인자(변수)
		// - FINDATA : 암호화된 사용자 정보 - JSON 형태 {"ENT_CODE":"회사코드","USER_ID":"사번","REAL_UNIT_CODE":"점코드","UNIT_CODE":"부서코드"}
		// - RDTDATA : return url 정보(공백)
		// - RNDDATA : rnd data(getssoid.jsp or login_exec.jsp 참조)
		//ex)FINDATA : {"USER_ID":"20200227", "ENT_CODE":"B1", "UNIT_CODE":"B1H02", "CURRENT_TIME":"2017-07-19 13:47:19"}

		String idValue  = request.getParameter("loginId"); // return url정보(공백)
		String pwValue  = request.getParameter("loginPw"); // random data(미사용)
		String reqGbnValue  = request.getParameter("REQ_GBN"); // 포털 구분
		
		String finData = "{\"ENT_CODE\":\"B1\",\"USER_ID\":\"" + idValue + "\",\"CURRENT_TIME\":\"2017-07-19 13:47:19\",\"UNIT_CODE\":\"B1H44\"}";

		String keyValue     = "!insight.woorifg";       // 암호화 Key정보(16자리)
		String nextUrl = "forward:/error/error1.jsp";
		
		HttpSession session = request.getSession();
		
		String encryptValue = CommonUtil.encryptAES(finData, keyValue);
		
		if((null != encryptValue && !"".equals(encryptValue)) || null == session.getAttribute("SSOID") || "".equals(session.getAttribute("SSOID")) ){	
			session.setAttribute("SSOID", null);
	
			if(null != encryptValue && !"".equals(encryptValue)){
				
				HashMap<String,Object> userMap = new HashMap<String, Object>();
				UserVO userVO = new UserVO();
				userVO.setUserId(idValue);
				userMap = userService.selectUserNew(userVO);
				if (userMap.get("USER_TYPE") != null) {
					session.setAttribute("userType", userMap.get("USER_TYPE").toString());
				}
				
				String decStrAES = CommonUtil.decryptAES(encryptValue, keyValue); // 암호화된 사용자정보 복호화 처리
				JSONObject jsonObj = new JSONObject(decStrAES);
				session.setAttribute("FINDATA", encryptValue);
				session.setAttribute("SSOID", jsonObj.get("USER_ID"));
				session.setAttribute("ENT_CODE", jsonObj.get("ENT_CODE"));
				session.setAttribute("UNIT_CODE", jsonObj.get("UNIT_CODE")); 
				session.setAttribute("REQ_GBN", reqGbnValue != null ? reqGbnValue : "");
				
				nextUrl = "redirect:/user/userList.do";
				
			}
		}
		
		return nextUrl;
	}	
	
}
