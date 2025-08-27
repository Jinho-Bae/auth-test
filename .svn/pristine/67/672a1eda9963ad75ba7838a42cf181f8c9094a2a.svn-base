package woori.itgmenu.controller;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import au.com.bytecode.opencsv.CSVWriter;
import woori.com.util.CommonUtil;
import woori.com.util.StringUtil;
import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthVO;
import woori.itgmenu.service.MenuService;
import woori.itgmenu.service.MenuVO;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;

@Controller
@RequestMapping(value="/menu")
public class MenuController {

	private static final Logger LOGGER = LogManager.getLogger();
	
	/** MenuService */
	@Resource(name = "menuService")
	private MenuService menuService;	
	
	/** UsersLogService */
	@Autowired
	private UsersLogService usersLogService;
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;	
	
	//메뉴 목록
	@RequestMapping(value = "/menuList.do")	 
	public String menuListNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, ModelMap model) throws Exception {
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "004_000_000_000_000";
		HttpSession session = request.getSession();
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
			LOGGER.error("########## auth json ERROR #############");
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
			LOGGER.error("########## mgr auth json ERROR #############");	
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
		//메뉴 검색결과
		List<HashMap<String,Object>> searchMenuList = new ArrayList<HashMap<String,Object>>();
		if (menuVO.getSearchWord()!=null && !"".equals(menuVO.getSearchWord())) {
			menuVO.setSearchWord(menuVO.getSearchWord());	// XSS 공격 방어
			searchMenuList = menuService.selectMenuListNew(menuVO);
		}
		LOGGER.info("#searchMenuList.size() = " + searchMenuList.size());
		
		//menuList는 조회조건없이 모든 메뉴를 가져온다.
		List<HashMap<String,Object>> menuList = menuService.selectMenuListNew(new MenuVO());
		LOGGER.info("#menuList.size() = " + menuList.size());

		model.addAttribute("menuVO", 			menuVO);
		model.addAttribute("searchMenuList", 	searchMenuList);	// 검색한 메뉴 리스트
		model.addAttribute("menuList", 			menuList);			// 메뉴 리스트 전체
		
		return "/itgmenu/menuList";
	}
	
	//메뉴 목록 리턴 JSON
	@SuppressWarnings("unchecked")
	@RequestMapping(value="/selectMenuListJson.do", produces = "application/json;charset=utf-8")
	@ResponseBody
	public String selectMenuListJsonNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		JSONObject obj = new JSONObject();
		List<HashMap<String,Object>> menuList = menuService.selectMenuListNew(menuVO);		
		obj.put("menuList", menuList);
		obj.put("menuCnt", menuList.size());
		
		return StringUtil.filterXSS(obj.toString());		
	}
	
	//Hierarchy 메뉴 목록 리턴 JSON (특정메뉴의 부모들을 다 순차적으로 가져옴)
	@SuppressWarnings("unchecked")
	@RequestMapping(value="/selectMenuListHierarchyJson.do", produces = "application/json;charset=utf-8")
	@ResponseBody
	public String selectMenuListHierarchyJsonNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		JSONObject obj = new JSONObject();
		List<MenuVO> tmpMenuList = new ArrayList<MenuVO>();
		MenuVO tmpMenuVO = null;
		for (int i=0 ; i<=menuVO.getMenuDepth() ; i++) {
			tmpMenuVO = new MenuVO();
			tmpMenuVO.setMenuDepth(i);
			if (i == 0) {
				tmpMenuVO.setMenuCd("000_000_000_000_000");
			} else if (i == 1) {
				//2일땐 111_000_000_000_000
				tmpMenuVO.setMenuCd(menuVO.getMenuCd().substring(0, 3) + "_000_000_000_000");
			} else if (i == 2) {
				//3일땐 111_222_000_000_000
				tmpMenuVO.setMenuCd(menuVO.getMenuCd().substring(0, 7) + "_000_000_000");				
			} else if (i == 3) {
				//4일땐 111_222_333_000_000
				tmpMenuVO.setMenuCd(menuVO.getMenuCd().substring(0, 11) + "_000_000");				
			} else if (i == 4) {
				//5일땐 111_222_333_444_000
				tmpMenuVO.setMenuCd(menuVO.getMenuCd().substring(0, 15) + "_000");				
			} else if (i == 5) {
				//6일땐 111_222_333_444_555
				tmpMenuVO.setMenuCd(menuVO.getMenuCd());				
			}
			tmpMenuList.add(tmpMenuVO);
		}
		menuVO.setMenuList(tmpMenuList);
		
		obj.put("menuDepth", menuVO.getMenuDepth());
		obj.put("appCd", menuVO.getAppCd());
		obj.put("menuCd", menuVO.getMenuCd());
		obj.put("useYn", menuVO.getUseYn());
		obj.put("menuType", menuVO.getMenuType());
		obj.put("viewYn", menuVO.getViewYn());
		obj.put("editYn", menuVO.getEditYn());
		
		List<HashMap<String,Object>> menuListHierarchy = menuService.selectMenuListHierarchyNew(menuVO);		
		obj.put("menuListHierarchy", menuListHierarchy);		// 직계 부모의 메뉴들 + 본인
		obj.put("menuCnt", menuListHierarchy.size());			// 개수
		
		return StringUtil.filterXSS(obj.toString());
	}		
	
	//메뉴 등록	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/insertMenuJson.do", method = RequestMethod.POST, produces = "application/json;charset=utf-8")
	@ResponseBody
	public String insertMenuNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "004_000_000_000_000";
		HttpSession session = request.getSession();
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
			LOGGER.error("########## auth json ERROR #############");	
		}
		if (tgtMenuAuthLv < 1) {
			return "";
		}
		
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
			LOGGER.error("########## mgr auth json ERROR #############");	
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
		JSONObject jsObj = new JSONObject();
		int resultCnt = 0;
		try {
			LOGGER.debug("authToUserYn : " + menuVO.getAuthToUserYn());
			LOGGER.debug("menuVO.toString() : " + menuVO.toString());
			menuVO.setFstCreId(ssoUserId);
			menuVO.setLstChgId(ssoUserId);
			List<HashMap<String,Object>> menuList = menuService.selectMenuListNew(menuVO);
			if (menuList != null && menuList.size() > 0) {
				jsObj.put("RESULT", "DUPL");	// APP_CD, MENU_CD 를 조회해서 중복인 지 체크
			}else {
				//사용자 입력값 XSS 처리
				menuVO.setAppCd(StringUtil.filterXSS(menuVO.getAppCd()));
				menuVO.setMenuCd(StringUtil.filterXSS(menuVO.getMenuCd()));
				menuVO.setMenuUrl(StringUtil.filterXSS(menuVO.getMenuUrl()));
				menuVO.setMenuNm(StringUtil.filterXSS(menuVO.getMenuNm()));
				
				resultCnt = menuService.insertMenuNew(menuVO);
				jsObj.put("RESULT", "OK");
				jsObj.put("resultCnt", resultCnt);
			}
		} catch (Exception e) {
			LOGGER.error("########## MenuController > insertMenuNew Exception #############", e);
			jsObj.put("RESULT", "ERROR");
		}
		return StringUtil.filterXSS(jsObj.toString());
	}
	
	//메뉴 수정
	@RequestMapping(value = "/updateMenuJson.do", method = RequestMethod.POST, produces = "application/json;charset=utf-8")
	@ResponseBody
	public String updateMenuNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "004_000_000_000_000";
		HttpSession session = request.getSession();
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
			LOGGER.error("########## auth json ERROR #############");	
		}
		if (tgtMenuAuthLv < 1) {
			return "";
		}
		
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
			LOGGER.error("########## mgr auth json ERROR #############");	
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
		JSONObject jsObj = new JSONObject();
		int resultCnt = 0;
		try {
			menuVO.setLstChgId(ssoUserId);
			
			//사용자 입력값 XSS 처리
			menuVO.setAppCd(StringUtil.filterXSS(menuVO.getAppCd()));
			menuVO.setMenuCd(StringUtil.filterXSS(menuVO.getMenuCd()));
			menuVO.setMenuUrl(StringUtil.filterXSS(menuVO.getMenuUrl()));
			menuVO.setMenuNm(StringUtil.filterXSS(menuVO.getMenuNm()));
			
			resultCnt = menuService.updateMenuNew(menuVO);
			jsObj.put("resultCnt", resultCnt);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			jsObj.put("RESULT", "ERROR");
		}
		return StringUtil.filterXSS(jsObj.toString());
	}		
	
	//메뉴 활성/비활성
	@RequestMapping(value = "/useYnUpdateJson.do", method = RequestMethod.POST, produces = "application/json;charset=utf-8")
	@ResponseBody
	public String deleteMenuNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		JSONObject jsObj = new JSONObject();
		int resultCnt = 0;
		try {
			HttpSession session = request.getSession();
			menuVO.setLstChgId(session.getAttribute("SSOID").toString());
			resultCnt = menuService.useYnUpdate(menuVO);
			jsObj.put("resultCnt", resultCnt);
		} catch (Exception e) {
			LOGGER.error("########## MenuController > deleteMenuNew Exception #############");
			jsObj.put("RESULT", "ERROR");
		}
		return StringUtil.filterXSS(jsObj.toString());
	}	
	
	//CSV다운로드
	@RequestMapping(value = "/downloadMenuCsv.do")
	public void downloadMenuCsvNew(@ModelAttribute("menuVO") MenuVO menuVO, HttpServletRequest request, HttpServletResponse response) {
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "004_000_000_000_000";
		HttpSession session = request.getSession();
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
			LOGGER.error("########## auth json ERROR #############");	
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
			String page = "메뉴관리";
			fileName.append(page).append("_").append(today).append(".csv");
			
			List<HashMap<String,Object>> menuList = new ArrayList<HashMap<String,Object>>();
			menuList = menuService.selectMenuListNew(menuVO);
			response.setContentType("application/x-msdownload");
			CommonUtil.setDisposition(fileName.toString(), request, response);

			cw = new CSVWriter(new OutputStreamWriter (response.getOutputStream(),"EUC-KR"),',','"');
			String[] columnsTitle = null;
			String[] columns = null;
			columnsTitle = new String[]{"어플리케이션코드", "메뉴코드", "메뉴Depth", "메뉴URL", "메뉴명", "메뉴유형", "VIEW메뉴", "EDIT메뉴", "사용여부", "최초등록자ID", "최초등록일시", "최종등록자ID", "최종등록일시"};
			cw.writeNext(columnsTitle);
			columns = new String[]{"APP_CD","MENU_CD","MENU_DEPTH","MENU_URL","MENU_NM","MENU_TYPE","VIEW_YN","EDIT_YN","USE_YN","FST_CRE_ID","FST_CRE_DTM","LST_CHG_ID","LST_CHG_DTM"};

			if(menuList != null && menuList.size() > 0){
				for (HashMap<String,Object> menu : menuList) {
					String[] data = new String[columns.length];
					for (int i = 0; i < columns.length; i++) {
						data[i] = "";
						if(menu.get(columns[i]) != null){
							if (columns[i].equals("FST_CRE_DTM") || columns[i].equals("LST_CHG_DTM")) {
								SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
								Date date = sdf.parse(String.valueOf(menu.get(columns[i])));
								SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
								String sDate = sdf2.format(date);
								data[i] = sDate;
							} else if (columns[i].equals("MENU_DEPTH")) {
								data[i] = String.valueOf(Integer.parseInt(String.valueOf(menu.get(columns[i]))) + 1);
							} else {
								data[i] = String.valueOf(menu.get(columns[i]));	
							}
						}
					}
					cw.writeNext(data);
				}
			}
			cw.flush();
		} catch (Exception e) {
			LOGGER.error("########## MenuController > downloadMenuCsvNew Exception #############");
		} finally {
			if(cw != null) {
				try {
					cw.close();
				} catch (IOException e) {
					LOGGER.error("########## MenuController > downloadMenuCsvNew Exception #############");
				}
			}
		}
	}	

	
	
}
