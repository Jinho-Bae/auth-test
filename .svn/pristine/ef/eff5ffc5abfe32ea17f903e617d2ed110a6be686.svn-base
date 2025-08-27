package woori.itgauth.controller;

import java.util.Properties;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import woori.com.util.PropertiesUtil;
import woori.com.util.StringUtil;
import woori.itgauth.service.AuthService;

@Controller
@RequestMapping(value="/api")
public class AuthApiController {
	
	private static Logger logger = LoggerFactory.getLogger(AuthApiController.class);
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;

	@RequestMapping(method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE}, value="/menu-auth", produces = "application/json;charset=utf-8")
	@ResponseBody
	public String menuAuth(@RequestParam(required=false) String ids
							,@RequestParam(required=false) String app
							,@RequestParam(required=false) String menu
							,@RequestParam(required=false) String period
							,@RequestParam(required=false) String des
							,@RequestParam(required=false) String method
							,HttpServletRequest request) throws Exception {
		String jsonData = "";
		String httpMethod = request.getMethod();
		logger.info("### remote address : " + request.getRemoteAddr() + 
				" / ids : " + ids + " / app : " + app + " / menu : " + menu + " / period : " + period + " / des : " + des + " / method : " + 
				(httpMethod.equals("GET") ? "GET" : method == null ? "POST" : method ) + " ###");
		
		// 통합 권한 URL property
		Properties prop = PropertiesUtil.getProperties();
		String active = prop.getProperty("active");
		
		// 동기화 여부 확인
		if (active.equals("prd")) {
			String isSynchronized = authService.checkSynchronization();
			if (!isSynchronized.equals("true")) {
				return StringUtil.filterXSS(isSynchronized);
			}
		}
		
		if (httpMethod.equals("GET")) {
			jsonData = authService.getId(app, menu, period);
		} else {
			if (method != null) {
				httpMethod = method.toUpperCase();
			}
			jsonData = authService.setMenuAuth(ids, app, menu, des, httpMethod);
		}
		
		if (jsonData != null) {
			return StringUtil.filterXSS(jsonData);
		} else {
			return "{}";
		}
	}
}
