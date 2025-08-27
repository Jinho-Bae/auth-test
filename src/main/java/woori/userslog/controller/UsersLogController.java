package woori.userslog.controller;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonProcessingException;

import woori.com.util.StringUtil;
import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthVO;
import woori.userslog.service.DayAccessRequestDTO;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;
import woori.userslog.service.DTO.IntervalRequestDTO;

@Controller
public class UsersLogController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(UsersLogController.class);
	
	/** UsersLogService */
	@Resource(name = "usersLogService")
	private UsersLogService usersLogService;
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;
	
	static private final String currentAppCd = "itg_authmgr";
	static private final String currentMenuCd = "001_000_000_000_000";
	
	/**
	 * 
	 */
	@RequestMapping(value = "/accessLog/{type}")
	@ResponseBody
	public String accessLogList(@PathVariable("type") String type, 
//			@ModelAttribute DayAccessRequestDTO dayAccessRequestDTO,
//			@ModelAttribute IntervalRequestDTO intervalRequestDTO
			@ModelAttribute("requestDTO") Object requestDTO) {
		String result = null;
		try {
			switch (type) {
			case "day":
				System.out.println("RequestDTO: " + (DayAccessRequestDTO) requestDTO);
				result = usersLogService.findDayAccessLog((DayAccessRequestDTO) requestDTO);
				System.out.println("findDayAccessLog: " + result);
				break;
			case "interval":
				System.out.println("RequestDTO: " + (IntervalRequestDTO) requestDTO);
				result = usersLogService.findIntervalLog((IntervalRequestDTO) requestDTO);
				System.out.println("findIntervalLog: " + result);
				break;
	
			default:
				break;
			}
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage());
		}
		
		return result;
	}
	
	@ModelAttribute("requestDTO")
	public Object getRequestDTO(@PathVariable(value = "type", required = false) String type) {
		if (type == null) {
			return null;
		}
		
		if ("day".equals(type)) {
			return new DayAccessRequestDTO();
		} else if ("interval".equals(type)) {
			return new IntervalRequestDTO();
		}
		throw new IllegalArgumentException("Invalid type: " + type);
	}
	
	@RequestMapping(value = "/accessLog")
	public String accessLog(HttpServletRequest request, ModelMap model) {
		
		LOGGER.info("URL : " + request.getRequestURI());
		
		HttpSession session = request.getSession();
		String ssoUserId = session.getAttribute("SSOID").toString();
		LOGGER.info("SSOID : " + ssoUserId);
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
			LOGGER.info("error message:" + e.getMessage());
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
		
		return "/usersLog/usersLog";
		
	}
	
	/**
	 * 사용자를 로그를 등록한다. 
	 * @param codeVO - 저장할 userId, menuId가 담긴 usersLogVO
	 * @param model
	 * @exception Exception
	 */
	public String usersLogInsert(HttpServletRequest request, HttpServletResponse response) throws Exception {
		JSONObject jsObj = new JSONObject();
		
		UsersLogServiceVO vo = new UsersLogServiceVO();
		
		String userId = request.getParameter("userId");
		String menuId = request.getParameter("menuId");
		
	try {
			vo.setUserId(userId);
			vo.setMenuId(menuId);
			
			usersLogService.insertUsersLog(vo);
			jsObj.put("RESULT", "OK");
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			jsObj.put("RESULT", e);
		}

		return StringUtil.filterXSS(jsObj.toString());
	}
	
}
