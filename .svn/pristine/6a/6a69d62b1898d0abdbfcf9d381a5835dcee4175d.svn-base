package woori.itguser.controller;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import au.com.bytecode.opencsv.CSVWriter;
import woori.com.Paging;
import woori.com.util.CommonUtil;
import woori.com.util.StringUtil;
import woori.itgauth.service.AuthService;
import woori.itggroup.service.GroupService;
import woori.itgmenu.service.MenuAuthVO;
import woori.itgmenu.service.MenuService;
import woori.itguser.service.UserService;
import woori.itguser.service.UserVO;
import woori.itgusersync.service.UserSyncService;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;

@Controller
@RequestMapping(value="/user")
public class UserController {

	private static Logger logger = LoggerFactory.getLogger(UserController.class);
	
	/** UserService */
	@Resource(name = "userService")
	private UserService userService;	
	
	/** GroupService */
	@Resource(name = "groupService")
	private GroupService groupService;		
	
	/** MenuService */
	@Resource(name = "menuService")
	private MenuService menuService;
	
	/** UserSyncService */
	@Resource(name = "userSyncService")
	private UserSyncService userSyncService;
	
	/** UsersLogService */
	@Autowired
	private UsersLogService usersLogService;
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;	
	
		
	
	//사용자관리 > 관리자목록
	@RequestMapping(value = "/mgrList.do")	 
	public String mgrListNew(@ModelAttribute("userVO") UserVO userVO, HttpServletRequest request, ModelMap model) throws Exception {
		logger.info("URL : /user" + request.getRequestURI());
		//step0 : 슈퍼관리자만 진입할수 있다. 
		HttpSession session = request.getSession();
		String sessionUserType = (session.getAttribute("userType")!=null) ? session.getAttribute("userType").toString() : "";
		if (!"SS".equals(sessionUserType)) {
			return "redirect:/error/error1.jsp";
		}
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "001_000_000_000_000";
		String ssoUserId = session.getAttribute("SSOID").toString();
		String userIp = request.getRemoteAddr();
		String reqUrl = request.getRequestURL().toString();
		
		//step2 : 권한체크 및 모델 적재
		int tgtMenuAuthLv = 0;
		JSONArray menuAuthListArray = new JSONArray();
		String jsonData = "";
		try {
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
		}
		if (tgtMenuAuthLv < 1) {
			return "redirect:/error/error1.jsp";
		}
		model.addAttribute("tgtMenuAuthLv", 		tgtMenuAuthLv);
		model.addAttribute("menuAuthListArray", 	menuAuthListArray);		
		
		//step2-1 : APP관리자 권한 추출 및 모델 적재
		JSONArray mgrMenuAuthListArray = new JSONArray();
		try {
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			menuAuthVO.setUserId(ssoUserId);
			jsonData = authService.mgrMenuAuthJsonListNew(menuAuthVO);				
			
			JSONParser jsonParse = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParse.parse(jsonData);
			mgrMenuAuthListArray = (JSONArray) jsonObj.get("menuAuthList");
		} catch (Exception e) {
			logger.info("########## mgr auth json ERROR #############");	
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
		// XSS 공격 방지
		if (userVO.getSearchComNm()!=null && !"".equals(userVO.getSearchComNm())) {
			userVO.setSearchComNm(StringUtil.filterXSS(userVO.getSearchComNm()));
		}
		if (userVO.getSearchWord()!=null && !"".equals(userVO.getSearchWord())) {
			userVO.setSearchWord(StringUtil.filterXSS(userVO.getSearchWord()));
		}			
		userVO.setSearchUserId(StringUtil.filterXSS(userVO.getSearchUserId()));		// 검색 결과가 1명인 경우 값이 들어감
		userVO.setSearchGrpId(StringUtil.filterXSS(userVO.getSearchGrpId()));		// 검색 결과가 1명인 경우 값이 들어감(grpId도 PK로 물려져 있어서 빈값이라도 SET을 해줘야 됨)		
		
		//정렬 colNm은 아래 3개의 값이 아니면 아예 실행이 안된다.
		String tmpColNm = "";
		if (userVO.getColNm() != null 
				&& ("USER_COM_DIS".equals(userVO.getColNm()) 
				|| "USER_DEPT_NM".equals(userVO.getColNm()) 
				|| "USER_NM".equals(userVO.getColNm()))) {
			tmpColNm = userVO.getColNm();
		}
		userVO.setColNm(tmpColNm);
		userVO.setSorting(StringUtil.filterXSS(userVO.getSorting()));
		
		int totCnt = userService.selectMgrTotalCnt(userVO);
		
		Paging pageInfo = new Paging();
		int pageSize = 10;
		if (userVO.getPageSize() != 0) {
			pageSize = userVO.getPageSize();
		}			
		int pageNo = userVO.getPageNo() == 0 ? 1 : userVO.getPageNo();		
		pageInfo.setPageNo(pageNo);
		pageInfo.setPageSize(pageSize);
		pageInfo.setTotalCnt(totCnt);
		userVO.setPageNo(pageNo);
		userVO.setPageSize(pageSize);
		model.addAttribute("pageInfo", 		pageInfo);
		
		List<HashMap<String,Object>> userList = userService.selectMgrList(userVO);
		
		MenuAuthVO menuAuthVO = new MenuAuthVO();
		//검색된 사용자가 한명일 경우엔, 해당 사용자ID로 MENU_AUTH를 조회한다.
		if (userList.size() == 1) {
			//검색된 사용자 1명이 유저일경우
			menuAuthVO.setUserId(userList.get(0).get("USER_ID").toString());
			userVO.setSearchUserId(userList.get(0).get("USER_ID").toString());
		//검색된 사용자가 여러명일경우, 특정 사용자(searchUserId) 또는 특정그룹(searchGrpId)을 선택했을때, 해당 사용자ID(그룹ID)로 MENU_AUTH를 조회한다.
		} else if (userList.size() > 1) {
			if (userVO.getSearchUserId()!=null && !"".equals(userVO.getSearchUserId())) {
				menuAuthVO.setUserId(userVO.getSearchUserId());
			}
		}
		
		List<HashMap<String,Object>> menuAuthListOuterJoin = new ArrayList<HashMap<String,Object>>();
		UserVO searchUserVO = new UserVO(); 
		//searchUserMap => 선택하신 '소속 부서 홍길동(사번)~' 부분 출력할때 쓰이는 ITG_USERS의 사용자 상세정보
		HashMap<String,Object> searchUserMap = new HashMap<String, Object>();
		
		//검색된 사용자가 한명이라면, 해당 유저에 맵핑된 메뉴들 목록도 같이 가져와서 출력한다.
		if (menuAuthVO.getUserId()!=null && !"".equals(menuAuthVO.getUserId())) {
			//menuAuthListOuterJoin은 맵핑된 권한이 없더라도, 모든 메뉴를 가져온다.
			//logger.info("\t\t\t#userId로 조회");
			menuAuthListOuterJoin = menuService.selectMenuAuthListWithUserIdGrpIdOuterJoinNew(menuAuthVO);
			searchUserVO.setUserId(menuAuthVO.getUserId());
			searchUserMap = userService.selectUserNew(searchUserVO);
		}

		model.addAttribute("searchUserMap", 	searchUserMap);					// 회사, 부서, 이름, 사번
		model.addAttribute("userVO", 			userVO);						// 검색 결과, searchUserId(1명 선택 시), 정렬, 페이지
		model.addAttribute("totCnt", 			totCnt);						// 관리자 수	
		model.addAttribute("userList", 			userList);						// 관리자 목록
		model.addAttribute("menuAuthListOuterJoin", 	menuAuthListOuterJoin);	// 권한 목록
		
		return "/itguser/mgrList";
	}
	
	//관리자관리 > 슈퍼관리자여부 업데이트 및 APP별 ADM_YN MERGE
	@RequestMapping(value = "/mergeAdmYn.do", method = RequestMethod.POST, produces = "application/json;charset=utf-8")
	@ResponseBody	
	public String mergeAdmYn(HttpServletRequest request, ModelMap model) throws Exception {
		logger.info("URL : /user" + request.getRequestURI());
		//step0 : 슈퍼관리자만 진입할수 있다. 
		HttpSession session = request.getSession();
		String sessionUserType = (session.getAttribute("userType")!=null) ? session.getAttribute("userType").toString() : "";
		if (!"SS".equals(sessionUserType)) {
			return "redirect:/error/error1.jsp";
		}			
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "001_000_000_000_000";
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
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);
		
		//step4 : 원래 로직		
		JSONObject obj = new JSONObject();
		try {
			String userType = (request.getParameter("userType") == null) ? "" : request.getParameter("userType");	//슈퍼관리자 체크박스 체크 여부에 따라 'SS' 또는 NULL
			String menuAuthMergeUserId 	= request.getParameter("menuAuthMergeUserId");
			String menuAuthMergeSrNo 	= request.getParameter("menuAuthMergeSrNo");
			String menuAuthMergeUpdDesc = request.getParameter("menuAuthMergeUpdDesc");
			
			//VO 및 기타변수 사전정의
			MenuAuthVO menuAuthVO = null;
			String now = null;
			SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmss", java.util.Locale.KOREA);
			now = sdf.format(new Date());
			
			if (menuAuthMergeUserId != null && !"".equals(menuAuthMergeUserId)) {
				//step1 : ITG_MENU_AUTH > MERGE
				String appCd[] 		= request.getParameterValues("appCd");
				String admYn[] 		= request.getParameterValues("admYn");
				for(int i = 0; i < appCd.length; i++){
					menuAuthVO = new MenuAuthVO();
					menuAuthVO.setUserType(userType);
					menuAuthVO.setAppCd(appCd[i]);
					menuAuthVO.setUserId(menuAuthMergeUserId);
					menuAuthVO.setGrpId(0);				//grpId도 FK로 물려져 있어서, 0을 넣어야 함(※실제 ITG_GROUPS에 grpId가 0인 그룹 존재함)
					menuAuthVO.setAuthTgt("USER");		//사용자는 권한대상을 'USER'로 저장
					menuAuthVO.setAdmYn(admYn[i]);
					menuAuthVO.setSrNo(menuAuthMergeSrNo);
					menuAuthVO.setSrDes(menuAuthMergeUpdDesc);
					menuAuthVO.setFstCreId(ssoUserId);
					menuAuthVO.setFstCreDtm(now);
					menuAuthVO.setLstChgId(ssoUserId);
					menuAuthVO.setLstChgDtm(now);
					menuService.mergeAdmYn(menuAuthVO);
				}
	
				//step2 : ITG_USERS > UPDATE
				if (userType != null) { 
					userType = request.getParameter("userType");
				} else {
					userType = "UR";
				}
				UserVO userVO = new UserVO();
				userVO.setUserType(userType);
				userVO.setUserId(menuAuthMergeUserId);
				userService.updateUserNew(userVO);				
				
				obj.put("RESULT", "OK");
			}		
    	} catch (Exception e) {
			logger.error("Exception Occured", e);
			obj.put("RESULT", "ERROR");
    	}			
		
		return StringUtil.filterXSS(obj.toString());
	}		
		
	
	//사용자관리 > 관리자목록 > 사용자동기화
	@RequestMapping(value = "/userSyncJson.do")
	@ResponseBody	
	public String userSyncNew(HttpServletRequest request, ModelMap model) throws Exception {
		logger.info("#UserController.userSync START");
		
		String response = userSyncService.userSync();
		
		logger.info("#UserController.userSync END");
		
		return response;
	}	
	
	@RequestMapping(value = "/downloadMgrCsv.do")
	public void downloadMgrCsvNew(@ModelAttribute("userVO") UserVO userVO, HttpServletRequest request, HttpServletResponse response) {
		logger.info("URL : /user" + request.getRequestURI());
		//step0 : 슈퍼관리자만 진입할수 있다. 
		HttpSession session = request.getSession();
		String sessionUserType = (session.getAttribute("userType")!=null) ? session.getAttribute("userType").toString() : "";
		if (!"SS".equals(sessionUserType)) {
			return;
		}		
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "001_000_000_000_000";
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
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);
		
		//step4 : 원래 로직	
		CSVWriter cw = null;
		try {
			SimpleDateFormat format1 = new SimpleDateFormat("YYYYMMddHHmmss", java.util.Locale.KOREA);
			Date time = new Date();
			StringBuffer fileName = new StringBuffer();
			String today = format1.format(time);
			String page = "관리자관리";
			fileName.append(page).append("_").append(today).append(".csv");

			List<HashMap<String,Object>> userList = new ArrayList<HashMap<String,Object>>();
			userList = userService.selectMgrCsv();
			response.setContentType("application/x-msdownload");
			CommonUtil.setDisposition(fileName.toString(), request, response);

			cw = new CSVWriter(new OutputStreamWriter (response.getOutputStream(),"EUC-KR"),',','"');
			String[] columnsTitle = null;
			String[] columns = null;
			columnsTitle = new String[]{
				"소속", "부서명", "직급", "사용자명", "행번", 
				"시스템", "권한"
			};
			cw.writeNext(columnsTitle);
			
			columns = new String[]{
				"USER_COM_DIS", "USER_DEPT_NM", "USER_LEVEL_NM", "USER_NM", "USER_ID", 
				"MENU_NM", "USER_TYPE"
			};

			if(userList != null && userList.size() > 0){
				for (HashMap<String,Object> user : userList) {
					String[] data = new String[columns.length];
					for (int i = 0; i < columns.length; i++) {
						data[i] = "";
						if(user.get(columns[i]) != null){
							data[i] = String.valueOf(user.get(columns[i]));	
						}
					}
					cw.writeNext(data);
				}
			}
			cw.flush();
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			if(cw != null) {
				try {
					cw.close();
				} catch (IOException e) {
					logger.error(e.getMessage(), e);
				}
			}
		}
	}	
	
	//사용자관리 > 사용자목록
	@RequestMapping(value = "/userList.do")	 
	public String userListNew(@ModelAttribute("userVO") UserVO userVO, HttpServletRequest request, ModelMap model) throws Exception {
		logger.info("URL : /user" + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "002_000_000_000_000";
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
		//검색항목은 꼭 선택되어져야 함
		boolean searchComNmFlag = ( userVO.getSearchComNm()!=null && !"".equals(userVO.getSearchComNm()) );
		boolean searchWordFlag = false;
		searchWordFlag = ( userVO.getSearchWord()!=null && !"".equals(userVO.getSearchWord()) );
		
		//logger.info("#searchComNmFlag = " + searchComNmFlag);
		//logger.info("#searchWordFlag = " + searchWordFlag);
		
		if (searchComNmFlag==true && searchWordFlag==true) {
			// XSS 공격 방지
			userVO.setSearchComNm(StringUtil.filterXSS(userVO.getSearchComNm()));
			userVO.setSearchWord(StringUtil.filterXSS(userVO.getSearchWord()));
			userVO.setSearchUserId(StringUtil.filterXSS(userVO.getSearchUserId()));
			userVO.setSearchGrpId(StringUtil.filterXSS(userVO.getSearchGrpId()));
			//정렬 colNm은 아래 3개의 값이 아니면 아예 실행이 안된다.
			String tmpColNm = "";
			if (userVO.getColNm() != null && ("USER_COM_DIS".equals(userVO.getColNm()) || "USER_DEPT_NM".equals(userVO.getColNm()) || "USER_NM".equals(userVO.getColNm()))) {
				tmpColNm = userVO.getColNm();
			}			
			userVO.setColNm(tmpColNm);
			userVO.setSorting(StringUtil.filterXSS(userVO.getSorting()));
			
			int totCnt = userService.selectUserTotalCntNew(userVO);
			
			Paging pageInfo = new Paging();
			int pageSize = 10;
			if (userVO.getPageSize() != 0) {
				pageSize = userVO.getPageSize();
			}			
			int pageNo = userVO.getPageNo() == 0 ? 1 : userVO.getPageNo();		
			pageInfo.setPageNo(pageNo);
			pageInfo.setPageSize(pageSize);
			pageInfo.setTotalCnt(totCnt);
			userVO.setPageNo(pageNo);
			userVO.setPageSize(pageSize);
			model.addAttribute("pageInfo", 		pageInfo);
			
			List<HashMap<String,Object>> userList = userService.selectUserListNew(userVO);
			
			MenuAuthVO menuAuthVO = new MenuAuthVO();
			//검색된 사용자가 한명일 경우엔, 해당 사용자ID로 MENU_AUTH를 조회한다.
			if (userList.size() == 1) {
				//검색된 사용자 1명이 유저일경우
				if (userList.get(0).get("USER_ID") != null) {
					menuAuthVO.setUserId(userList.get(0).get("USER_ID").toString());
					userVO.setSearchUserId(userList.get(0).get("USER_ID").toString());				
				//검색된 사용자 1명이 그룹일경우
				} else {
					menuAuthVO.setGrpId(Integer.parseInt(userList.get(0).get("GRP_ID").toString()));
					userVO.setSearchGrpId(userList.get(0).get("GRP_ID").toString());
				}
			//검색된 사용자가 여러명일경우, 특정 사용자(searchUserId) 또는 특정그룹(searchGrpId)을 선택했을때, 해당 사용자ID(그룹ID)로 MENU_AUTH를 조회한다.
			} else if (userList.size() > 1) {
				if (userVO.getSearchUserId()!=null && !"".equals(userVO.getSearchUserId())) {
					menuAuthVO.setUserId(userVO.getSearchUserId());
				}
				if (userVO.getSearchGrpId()!=null && !"".equals(userVO.getSearchGrpId())) {
					menuAuthVO.setGrpId(Integer.parseInt(userVO.getSearchGrpId()));
				}				
			}
			
			List<HashMap<String,Object>> menuAuthListOuterJoin = new ArrayList<HashMap<String,Object>>();
			UserVO searchUserVO = new UserVO(); 
			HashMap<String,Object> searchUserMap = new HashMap<String, Object>();
			//검색된 사용자가 한명이라면, 해당 유저에 맵핑된 메뉴들 목록도 같이 가져와서 출력한다.
			if (menuAuthVO.getUserId()!=null && !"".equals(menuAuthVO.getUserId())) {
				//menuAuthListOuterJoin은 맵핑된 권한이 없더라도, 모든 메뉴를 가져온다.
				//logger.info("\t\t\t#userId로 조회");
				menuAuthListOuterJoin = menuService.selectMenuAuthListWithUserIdGrpIdOuterJoinNew(menuAuthVO);
				
				searchUserVO.setUserId(menuAuthVO.getUserId());
				searchUserMap = userService.selectUserNew(searchUserVO);
			} else {
				if (menuAuthVO.getGrpId() > 0) {
					//menuAuthListOuterJoin은 맵핑된 권한이 없더라도, 모든 메뉴를 가져온다.
					logger.info("\t\t\t#grpId로 조회");
					menuAuthListOuterJoin = menuService.selectMenuAuthListWithUserIdGrpIdOuterJoinNew(menuAuthVO);
					
					searchUserMap.put("GRP_NM", groupService.selectGroupName(menuAuthVO.getGrpId()).getGrpNm());
					searchUserMap.put("GRP_ID", menuAuthVO.getGrpId());
				}					
			}
			
			//각 APP에 대하여 선택한 사용자의 ADM_YN 정보 
			//슈퍼관리자라 할지라도, 특정시스템의 SM인 사람의 권한들은 건드리지 못해야 한다. => jsp단에서 메뉴 출력시, 해당메시스템의 SM인 사용자 권한들은 수정하지 못하게 처리한다. 
			HashMap<String,Object> admYnMap = new HashMap<String, Object>();
			if (menuAuthListOuterJoin.size() > 0) {
				String tmpAdmYn = "N";
				for (HashMap<String, Object> hashMap : menuAuthListOuterJoin) {
					if (hashMap.get("MENU_CD").equals("000_000_000_000_000")) {
						tmpAdmYn = (hashMap.get("ADM_YN") == null) ? "N" : (String)hashMap.get("ADM_YN");
						admYnMap.put((String)hashMap.get("APP_CD"), tmpAdmYn);
					}
				}				
			}
			model.addAttribute("admYnMap", 	admYnMap);

			model.addAttribute("searchUserMap", 	searchUserMap);
			model.addAttribute("userVO", 			userVO);
			model.addAttribute("totCnt", 			totCnt);		
			model.addAttribute("userList", 			userList);
			model.addAttribute("menuAuthListOuterJoin", 	menuAuthListOuterJoin);
			
			//로그인한 사용자가 접근가능한 APP_CD 추출(AUTH_LV가 1이상 MENU_AUTH 추출) 피봇으로 ,구분자로 가져옴 (ai_mgr,ai_user,...)
			String sessionUserType = session.getAttribute("userType").toString();
			UserVO ssoUserVO = new UserVO();
			ssoUserVO.setUserId(ssoUserId);
			ssoUserVO.setUserType(sessionUserType);
			String ssoAppSum = userService.selectAppSumNew(ssoUserVO);
			model.addAttribute("ssoAppSum", ssoAppSum);			
		}
		
		return "/itguser/userList";
	}
	
	//사용자관리 > 사용자목록 > 메뉴별 권한 맵핑 저장
	@RequestMapping(value = "/mergeMenuAuthJson.do", method = RequestMethod.POST, produces = "application/json;charset=utf-8")
	@ResponseBody	
	public String mergeMenuAuthNew(HttpServletRequest request, ModelMap model) throws Exception {
		logger.info("URL : /user" + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "002_000_000_000_000";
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
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);
		
		//step4 : 원래 로직		
		JSONObject obj = new JSONObject();
		try {
			String menuAuthMergeUserId 	= request.getParameter("menuAuthMergeUserId");
			String menuAuthMergeGrpId 	= request.getParameter("menuAuthMergeGrpId");
			String menuAuthMergeSrNo 	= request.getParameter("menuAuthMergeSrNo");
			String menuAuthMergeUpdDesc = request.getParameter("menuAuthMergeUpdDesc");
		
//			logger.info("#menuAuthMergeSrNo = " + menuAuthMergeSrNo);
//			logger.info("#menuAuthMergeUpdDesc = " + menuAuthMergeUpdDesc);
//			logger.info("#menuAuthMergeUserId = " + menuAuthMergeUserId);
//			logger.info("#menuAuthMergeGrpId = " + menuAuthMergeGrpId);
			
			//VO 및 기타변수 사전정의
			MenuAuthVO menuAuthVO = null;
			String now = null;
			SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmss", java.util.Locale.KOREA);
			
			//사용자일때 맵핑
			if (menuAuthMergeUserId != null && !"".equals(menuAuthMergeUserId)) {
				//step1 : ITG_USERS > UPDATE
				String userType 			= request.getParameter("userType");
				UserVO userVO = new UserVO();
				userVO.setUserType(userType);
				userVO.setUserId(menuAuthMergeUserId);
				userService.updateUserNew(userVO);
				
				//step2 : ITG_MENU_AUTH > MERGE
				String appCd[] 		= request.getParameterValues("appCd");
				String menuCd[] 	= request.getParameterValues("menuCd");
				String userId[] 	= request.getParameterValues("userId");
				String admYn[] 		= request.getParameterValues("admYn");
				String viewGrayYn[] = request.getParameterValues("viewGrayYn");
				String editGrayYn[] = request.getParameterValues("editGrayYn");
				String viewAuthYn[] = request.getParameterValues("viewAuthYn");
				String editAuthYn[] = request.getParameterValues("editAuthYn");
				
				for(int i = 0; i < appCd.length; i++){
//					logger.info("#appCd["+i+"] = " + appCd[i]);
//					logger.info("#menuCd["+i+"] = " + menuCd[i]);
//					logger.info("#userId["+i+"] = " + userId[i]);
//					logger.info("#admYn["+i+"] = " + admYn[i]);
//					logger.info("#viewAuthYn["+i+"] = " + viewAuthYn[i]);
//					logger.info("#editAuthYn["+i+"] = " + editAuthYn[i]);
					
					menuAuthVO = new MenuAuthVO();
					
					if (appCd[i] != null && !"".equals(appCd[i]) && menuCd[i] != null && !"".equals(menuCd[i])) {
						//현재시간을 미리 가지고 있다가, menuAuth와 MenuAuthHst에 동일한 값을 넣는다.
						now = sdf.format(new Date());
						
						//step2-1 : 실제 권한 Merge할 데이터 SET
						menuAuthVO.setAppCd(appCd[i]);
						menuAuthVO.setMenuCd(menuCd[i]);
						if (userId[i] == null || "".equals(userId[i])) {
							menuAuthVO.setUserId(menuAuthMergeUserId);
						} else {
							menuAuthVO.setUserId(userId[i]);
						}
						
//						logger.info("\t#menuAuthVO.userId = " + menuAuthVO.getUserId());
						
						menuAuthVO.setGrpId(0);				//grpId도 FK로 물려져 있어서, 0을 넣어야 함(※실제 ITG_GROUPS에 grpId가 0인 그룹 존재함)
						menuAuthVO.setAuthTgt("USER");		//사용자는 권한대상을 'USER'로 저장
						menuAuthVO.setAdmYn(admYn[i]);
						
						//아래 4개는 임플단에서 null체크하여 null일시 기본값 'N'으로 셋팅함
						menuAuthVO.setViewGrayYn(viewGrayYn[i]);
						menuAuthVO.setEditGrayYn(editGrayYn[i]);
						menuAuthVO.setViewAuthYn(viewAuthYn[i]);
						menuAuthVO.setEditAuthYn(editAuthYn[i]);
						menuAuthVO.setSrNo(menuAuthMergeSrNo);							// SR 번호 추가, 수정 내용에 대한 컬럼 추가 필요
						menuAuthVO.setSrDes(menuAuthMergeUpdDesc);
						
						menuAuthVO.setFstCreId(ssoUserId);
						
//						logger.info("\t#now = " + now);						
						
						menuAuthVO.setFstCreDtm(now);
						menuAuthVO.setLstChgId(ssoUserId);
						menuAuthVO.setLstChgDtm(now);
						
						//step2-2 : merge 또는 delete
						menuService.mergeMenuAuthNew(menuAuthVO);
					}
				}
				obj.put("RESULT", "OK");
			}			

    	} catch (Exception e) {
			logger.error("Exception Occured", e);
			obj.put("RESULT", "ERROR");
    	}			
		
		return StringUtil.filterXSS(obj.toString());
	}	
	
	@RequestMapping(value = "/downloadUserCsv.do")
	public void downloadUserCsvNew(@ModelAttribute("userVO") UserVO userVO, HttpServletRequest request, HttpServletResponse response) {
		logger.info("URL : /user" + request.getRequestURI());
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "002_000_000_000_000";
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
		
		//step3 : 사용자 로그
		UsersLogServiceVO logVO = new UsersLogServiceVO();
		logVO.setUserId(ssoUserId);
		logVO.setAppCd(currentAppCd);
		logVO.setMenuCd(currentMenuCd);
		logVO.setUserIp(userIp);
		logVO.setReqUrl(reqUrl);
		usersLogService.insertUsersLogNew(logVO);
		
		//step4 : 원래 로직	
		CSVWriter cw = null;
		try {
			SimpleDateFormat format1 = new SimpleDateFormat("YYYYMMddHHmmss", java.util.Locale.KOREA);
			Date time = new Date();
			StringBuffer fileName = new StringBuffer();
			String today = format1.format(time);
			String page = "사용자관리";
			fileName.append(page).append("_").append(today).append(".csv");

			List<HashMap<String,Object>> userList = new ArrayList<HashMap<String,Object>>();
			if ((userVO.getSearchComNm()!=null && !"".equals(userVO.getSearchComNm())) && (userVO.getSearchWord()!=null && !"".equals(userVO.getSearchWord()))) {
				userList = userService.selectUserCsv(userVO);
			}
			response.setContentType("application/x-msdownload");
			CommonUtil.setDisposition(fileName.toString(), request, response);

			cw = new CSVWriter(new OutputStreamWriter (response.getOutputStream(),"EUC-KR"),',','"');
			String[] columnsTitle = null;
			String[] columns = null;
			columnsTitle = new String[]{
				"소속", "부서명", "직급", "사용자명", "행번", 
				"단계", "시스템", "메뉴", "VIEW권한", "EDIT권한", "관리자여부", "권한"
			};
			cw.writeNext(columnsTitle);
	
			columns = new String[]{
				"USER_COM_DIS", "USER_DEPT_NM", "USER_LEVEL_NM", "USER_NM", "USER_ID", 
				"MENU_DEPTH", "APP_NM", "MENU_NM", "VIEW_AUTH_YN", "EDIT_AUTH_YN", "ADM_YN", "USER_TYPE"
			};

			if(userList != null && userList.size() > 0){
				for (HashMap<String,Object> user : userList) {
					String[] data = new String[columns.length];
					for (int i = 0; i < columns.length; i++) {
						data[i] = "";
						if(user.get(columns[i]) != null){
							data[i] = String.valueOf(user.get(columns[i]));
						}
					}
					cw.writeNext(data);
				}
			}
			cw.flush();
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
		} finally {
			if(cw != null) {
				try {
					cw.close();
				} catch (IOException e) {
					logger.error(e.getMessage(), e);
				}
			}
		}
	}
	
}
