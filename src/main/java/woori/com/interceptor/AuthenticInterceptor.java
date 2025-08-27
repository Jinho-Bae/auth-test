package woori.com.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

public class AuthenticInterceptor extends HandlerInterceptorAdapter {

	private static final Logger logger = LoggerFactory.getLogger(AuthenticInterceptor.class);

	@Override
	public boolean preHandle(HttpServletRequest request,
			HttpServletResponse response,
			Object handler) throws Exception {

		logger.debug("#preHandle Inner");
		
		HttpSession session = request.getSession();
		String requestURI 	= request.getRequestURI();

		logger.debug("requestURI: {}", requestURI);

		if ( !requestURI.equalsIgnoreCase("/checkLoginInfo2.do") ) {
			if(null == session.getAttribute("SSOID") || "".equals(session.getAttribute("SSOID"))){
				logger.debug("#preHandle : SSOID is null");
				response.sendRedirect("/error/error3.jsp");		//세션종료알림
				return false;				
			}else{
				logger.debug("#preHandle : SSOID is not null");
				return true;
			}
		} else {
			return true;
		}
	}

}
