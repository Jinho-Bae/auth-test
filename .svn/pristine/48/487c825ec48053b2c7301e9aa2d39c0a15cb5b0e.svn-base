package woori.itgauth.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import woori.itgauth.service.AuthService;
import woori.itgmenu.service.MenuAuthHstVO;
import woori.itgmenu.service.MenuAuthVO;
import woori.itgmenu.service.MenuService;
import woori.itguser.service.UserService;
import woori.itguser.service.UserVO;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import javax.annotation.Resource;

@Service("authService")
@Transactional(rollbackFor = {Exception.class})
public class AuthServiceImpl implements AuthService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AuthServiceImpl.class);
	
	private static final String menuCdLevel1 = "000_000_000_000_000";
	
	@Resource(name="authMapper")
	private AuthMapper authMapper;	
	
	/** MenuService */
	@Resource(name = "menuService")
	private MenuService menuService;
	
	/** UserService */
	@Resource(name = "userService")
	private UserService userService;	
	
	private String replaceNull(String str) {
		if (str == null) {
			return "";
		} else {
			return str;
		}
	}	
	
	@SuppressWarnings("unchecked")
	@Override
	public String menuAllAuthJsonListNew(MenuAuthVO menuAuthVO) {

		JSONObject obj = new JSONObject();
		List<HashMap<String,Object>> menuAuthList = new ArrayList<HashMap<String,Object>>();
		if (!"".equals(replaceNull(menuAuthVO.getUserId()))) {
			try {
				menuAuthList = menuService.selectMenuAuthListNew(menuAuthVO);
			} catch (Exception e) {
				LOGGER.info("#AuthServiceImpl menuAllAuthJsonListNew Exception");
			}
		}
	    obj.put("menuAuthList", menuAuthList);
	    return obj.toString();
	}

	@SuppressWarnings("unchecked")
	@Override
	public String menuAuthJsonListNew(MenuAuthVO menuAuthVO) {

		JSONObject obj = new JSONObject();
		
		int tgtMenuAuthLv = 0; 
		List<HashMap<String,Object>> menuAuthList = new ArrayList<HashMap<String,Object>>();
		if ( 	!"".equals(replaceNull(menuAuthVO.getAppCd())) && 
				!"".equals(replaceNull(menuAuthVO.getMenuCd())) &&
				!"".equals(replaceNull(menuAuthVO.getUserId()))
			) {
			
			try {
				menuAuthList = menuService.selectMenuAuthListNew(menuAuthVO);
			} catch (Exception e) {
				LOGGER.info("#AuthServiceImpl selectMenuAuthListNew Exception");
			}
			for (HashMap<String, Object> hashMap : menuAuthList) {
				if ( menuAuthVO.getAppCd().equals(hashMap.get("APP_CD").toString()) && menuAuthVO.getMenuCd().equals(hashMap.get("MENU_CD").toString()) ) {
					tgtMenuAuthLv = Integer.parseInt(hashMap.get("AUTH_LV").toString());
				}
			}			
		}

		obj.put("tgtMenuAuthLv", tgtMenuAuthLv);
	    obj.put("menuAuthList", menuAuthList);
	    		
		return obj.toString();
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public String mgrMenuAuthJsonListNew(MenuAuthVO menuAuthVO) {

		JSONObject obj = new JSONObject();
		
		List<HashMap<String,Object>> menuAuthList = new ArrayList<HashMap<String,Object>>();
		if ( 	!"".equals(replaceNull(menuAuthVO.getUserId())) 
			) {
			//관리자시스템인것만 추출한다. (where USE_YN = 'Y' AND MENU_TYPE = 'ADM' AND MENU_DEPTH = 0)
			try {
				menuAuthList = menuService.selectMgrMenuAuthListNew(menuAuthVO);
			} catch (Exception e) {
				LOGGER.info("#AuthServiceImpl mgrMenuAuthJsonListNew Exception");
			}
		}

	    obj.put("menuAuthList", menuAuthList);
		return obj.toString();		
		
	}

	
	
	
	
	
	
	
	
	
	
	@Override
	public void mergeAuthMultiForCompany(String userComDis, List<MenuAuthHstVO> menuAuthHstList) {
		UserVO userVO = new UserVO();
		userVO.setPageSize(-1);	userVO.setPageNo(-1);	//★페이징처리를 하지 않고, 모든 데이터를 불러와야 한다.
		userVO.setUserComDis(userComDis);
		try {
			List<HashMap<String,Object>> userList = userService.selectUserListNew(userVO);
			if(userList != null && userList.size() > 0){
				//특정회사에 있는 사원들만 추출하여 LOOP
				for (HashMap<String,Object> user : userList) {
					if(user.get("USER_ID") != null){
						//권한데이터 LOOP돌리면서 바깥LOOP 사원의 사번을 USER_ID로 SET하여 authMapper.mergeAuthMultiForPerson로 처리
						for (MenuAuthHstVO menuAuthHstVO : menuAuthHstList) {
							try {
								menuAuthHstVO.setUserId(String.valueOf(user.get("USER_ID")));
								authMapper.mergeAuthMultiForPerson(menuAuthHstVO);
							} catch (Exception e) {
								LOGGER.info("#AuthServiceImpl mergeAuthMultiForCompany Exception : " + e);
							}	
						}						
					}
				}
			}			
		} catch (Exception e) {
			LOGGER.info("#AuthServiceImpl mergeAuthMultiForCompany Exception : " + e);
		}
	}

	@Override
	public void mergeAuthMultiForPerson(String targetUserIds, List<MenuAuthHstVO> menuAuthHstList) {
		if (!"".equals(targetUserIds)) {
			String[] userIdArr = targetUserIds.split(",");
			//입력한 사번들을 ,로 구분하여 LOOP
			for (String userId : userIdArr) {
				//권한데이터 LOOP돌리면서 바깥LOOP 사원의 사번을 USER_ID로 SET하여 authMapper.mergeAuthMultiForPerson로 처리
				for (MenuAuthHstVO menuAuthHstVO : menuAuthHstList) {
					try {
						menuAuthHstVO.setUserId(userId.trim());
						authMapper.mergeAuthMultiForPerson(menuAuthHstVO);
					} catch (Exception e) {
						LOGGER.info("#AuthServiceImpl mergeAuthMultiForPerson Exception : " + e);
					}	
				}				
			}
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public String getId(String app, String menu, String period) {
		
		JSONObject obj = new JSONObject();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
		
		int periodInt = 0;
		StringBuilder sbNotLoggedinEmployees = new StringBuilder();
		StringBuilder sbNewEmployees = new StringBuilder();
		StringBuilder sbDeptMovedEmployees = new StringBuilder();
		String notLoggedinEmployees = "";
		String newEmployees = "";
		String deptMovedEmployees = "";
		
		// app == null > error message return
		if (app == null || app.equals("")) {
			LOGGER.warn("### parameter(app) null WARNING ### ");
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "parameter app is required");
			return obj.toString();
		}
		
		try {
			if (period == null || period.equals("")) {
				periodInt = 12;
			} else {
				// parseInt되지 않음 -> code "FAIL"
				try {
					periodInt = Integer.parseInt(period);
				} catch (Exception e) {
					LOGGER.warn("### parameter(period) type validation WARNING ### ");
					obj.put("code", "FAIL");
					obj.put("timeStamp", formatter.format(new Date()));
					obj.put("message", "period is NOT a valid type");
					return obj.toString();
				}
				
				// 1 ~ 60 범위에 들지 않음 -> code "FAIL"
				if (periodInt < 1 || periodInt > 60) {
					LOGGER.warn("### parameter(period) out of range WARNING ### ");
					obj.put("code", "FAIL");
					obj.put("timeStamp", formatter.format(new Date()));
					obj.put("message", "period is out of range. It should be in the range of 1 to 60");
					return obj.toString();
				}
			}
			
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("app", app);
			map.put("menu", menu);
			map.put("period", periodInt);
			
			List<String> notLoggedinEmployeeList = authMapper.selectNotLoggedinEmployeeList(map);
			if (notLoggedinEmployeeList != null && notLoggedinEmployeeList.size() > 0) {
				for (String employee : notLoggedinEmployeeList) {
					sbNotLoggedinEmployees.append(employee + ",");
				}
				notLoggedinEmployees = sbNotLoggedinEmployees.substring(0, sbNotLoggedinEmployees.length() - 1);
			}
			LOGGER.debug("notLoggedinEmployees : " + notLoggedinEmployees.toString());
			
			List<String> newEmployeeList = authMapper.selectNewEmployeeList(map);
			if (newEmployeeList != null && newEmployeeList.size() > 0) {
				for (String employee : newEmployeeList) {
					sbNewEmployees.append(employee + ",");
				}
				newEmployees = sbNewEmployees.substring(0, sbNewEmployees.length()-1);
			}
			LOGGER.debug("newEmployees : " + sbNewEmployees.toString());
			
			List<String> deptMovedEmployeeList = authMapper.selectDeptMovedEmployeeList(map);
			if (deptMovedEmployeeList != null && deptMovedEmployeeList.size() > 0) {
				for (String employee : deptMovedEmployeeList) {
					sbDeptMovedEmployees.append(employee + ",");
				}
				deptMovedEmployees = sbDeptMovedEmployees.substring(0, sbDeptMovedEmployees.length()-1);
			}
			LOGGER.debug("deptMovedEmployees : " + sbDeptMovedEmployees.toString());
			
			obj.put("code", "SUC1");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("notLoggedinEmployees", notLoggedinEmployees);
			obj.put("newEmployees", newEmployees);
			obj.put("deptMovedEmployees", deptMovedEmployees);
			
			return obj.toString();
		} catch (Exception e) {
			LOGGER.error("### DB 조회 ERROR ###", e);
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "DB error");
			return obj.toString();
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public String setMenuAuth(String ids, String app, String menu, String des, String httpMethod) {
		LOGGER.debug("des : " + des);
		
		JSONObject obj = new JSONObject();
		JSONObject tmpObj;
		JSONArray results = new JSONArray();	// [{"id" : 사번, "success" : number, "fail" : number}, ...]
		String[] idArr = null;
		List<String> menuArr = null;
		int totalCount = 0;
		int totalSuccessCount = 0;
		int successCount = 0;
		int menuAuthCount = 0;
		String tmpMsg = "";
		MenuAuthVO menuAuthVO = null;
		HashSet<String> idSet = new HashSet<String>();
		int lengthIdArray;
		
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
		
		if (httpMethod == null || (
						!httpMethod.equalsIgnoreCase("GET") && !httpMethod.equalsIgnoreCase("POST") && !httpMethod.equalsIgnoreCase("DELETE")
				)) {
			LOGGER.error("### httpMethod validation error ### ");
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "httpMethod validation error. it should be GET, POST or DELETE");
			return obj.toString();
		}
		
//		// ids 유효성 검사
//		// 1. != null 2. 전체 사번 개수가 20,000을 초과하지 않는지 3. ,구분자로 쪼갰을 때 8자리의 숫자인지
		if (ids == null || ids.equals("")) {
			LOGGER.warn("### parameter(ids) null WARNING ### ");
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "parameter ids is required");
			return obj.toString();
		} else if (ids.length() > 179999) {
			LOGGER.warn("### parameter(ids) can't be over 20000 WARNING ### ");
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "the number of id can't be over 20,000");
			return obj.toString();
		} else {
			idArr = ids.split(",");
			lengthIdArray = idArr.length;
			LOGGER.debug("lengthIdArray : " + lengthIdArray);
			for (String id : idArr) {
				if (id.length() != 8) {
					LOGGER.warn("### parameter(ids) type validation(8-digit) WARNING ### ");
					obj.put("code", "FAIL");
					obj.put("timeStamp", formatter.format(new Date()));
					obj.put("message", "parameter ids should be 8-digit number");
					return obj.toString();
				}
			}
		}
		
		// app_cd 유효성 검사
		if (app == null || app.equals("")) {
			LOGGER.warn("### parameter(app) validation WARNING ### ");
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "parameter app is required");
			return obj.toString();
		} else {
			MenuAuthVO vo = new MenuAuthVO();
			vo.setAppCd(app);
			vo.setMenuCd(menu);
			int isMenuValid = authMapper.checkMenuExistence(vo);
			LOGGER.debug("isMenuValid: " + isMenuValid);
			if (isMenuValid == 0) {
				LOGGER.warn("### parameter(app) validation WARNING ### ");
				obj.put("code", "FAIL");
				obj.put("timeStamp", formatter.format(new Date()));
				obj.put("message", "parameters app, menu are not valid");
				return obj.toString();
			}
		}
		
		menuAuthVO = new MenuAuthVO();
		
		try {
			// insert
			// 전 menu 조회
			if (menu == null || menu.equals("")) {
				LOGGER.debug("selectMenuList");
				menuArr = authMapper.selectMenuList(app);
				for (String menuCd : menuArr) {
					LOGGER.debug("menuCd : " + menuCd);
				}
			}
			if (httpMethod.equals("POST")) {
				tmpMsg = "inserted";
				for (String id : idArr) {
					tmpObj = new JSONObject();
					
					menuAuthVO.setUserId(id);
					menuAuthVO.setAppCd(app);
					menuAuthVO.setSrDes(des);
					
					// menu 미입력 시
					successCount = 0;
					if (menu == null || menu.equals("")) {
						if (menuArr != null) {
							menuAuthCount = menuArr.size();
							for (String tmpMenu : menuArr) {
								LOGGER.debug("tmpMenu : " + tmpMenu);
								menuAuthVO.setMenuCd(tmpMenu);
								int tmpCount = authMapper.insertMenuAuth(menuAuthVO);
								successCount += tmpCount;
								// insert가 정상적으로 처리되어야 history 적재
								if (tmpCount == 1) {
									authMapper.insertMenuAuthHistCreate(menuAuthVO);
								}
							}
						}
					} else {
						// menu 입력 시
						menuAuthCount = 1;
						menuAuthVO.setMenuCd(menu);
						
						// menu 파라미터가 level1이 아닌 경우
						if (!menuCdLevel1.equals(menu)) {
							// 해당 app에 1단계 메뉴 (000_000_000_000_000) 존재하는지 확인
							int menuAuthCountLevel1 = authMapper.selectMenuAuthListCountLevel1(menuAuthVO);
							LOGGER.debug("menuAuthCountLevel1: " + menuAuthCountLevel1);
							
							// 1단계 메뉴 미존재 시 INSERT
							if (menuAuthCountLevel1 == 0) {
								int resultCount = authMapper.insertMenuAuthLevel1(menuAuthVO);
								// 삭제 성공 시 이력 INSERT
								if (resultCount == 1) {
									authMapper.insertMenuAuthLevel1HistCreate(menuAuthVO);
								}
							}
						}
						
						// 입력받은 menu에 대한 권한 INSERT
						successCount = authMapper.insertMenuAuth(menuAuthVO);
						// INSERT가 정상적으로 처리되어야 history 적재
						if (successCount == 1) {
							authMapper.insertMenuAuthHistCreate(menuAuthVO);
						}
					}
					totalCount += menuAuthCount;
					totalSuccessCount += successCount;
					tmpObj.put("id", id);
					tmpObj.put("success", successCount);
					tmpObj.put("fail", menuAuthCount - successCount);
					results.add(tmpObj);
				}
			} else {
				// delete
				tmpMsg = "deleted";
				for (String id : idArr) {
					tmpObj = new JSONObject();
					
					menuAuthVO.setUserId(id);
					menuAuthVO.setAppCd(app);
					menuAuthVO.setSrDes(des);
					
					// menu 미입력 시
					successCount = 0;
					if (menu == null || menu.equals("")) {
						// 실제 DB 데이터 조회한 count
						menuAuthCount = authMapper.selectMenuAuthListCount(menuAuthVO);
						if (menuArr != null) {
							for (String tmpMenu : menuArr) {
								LOGGER.debug("tmpMenu : " + tmpMenu);
								menuAuthVO.setMenuCd(tmpMenu);
								int tmpCount = authMapper.deleteMenuAuth(menuAuthVO);
								successCount += tmpCount;
								// delete가 정상적으로 처리되어야 history 적재
								if (tmpCount == 1) {
									authMapper.insertMenuAuthHistDelete(menuAuthVO);
								}
							}
						}
					} else {
						// menu 입력 시
						menuAuthCount = 1;
						menuAuthVO.setMenuCd(menu);
						successCount = authMapper.deleteMenuAuth(menuAuthVO);
						// delete가 정상적으로 처리되어야 history 적재
						if (successCount == 1) {
							authMapper.insertMenuAuthHistDelete(menuAuthVO);
						}
						// menu 파라미터가 level1이 아닌 경우
						if (!menuCdLevel1.equals(menu)) {
							// 해당 menu권한 삭제 후 해당 app에 모든 2단계 이하 권한이 1개라도 존재하는 지 확인
							int menuAuthCountUnderLevel1 = authMapper.selectMenuAuthListCountUnderLevel1(menuAuthVO);
							// 2단계 이하 권한 존재하지 않으면, 1단계 메뉴(000_000_000_000_000) 회수
							if (menuAuthCountUnderLevel1 == 0) {
								int resultCount = authMapper.deleteMenuAuthLevel1(menuAuthVO);
								// 삭제 성공 시 이력 INSERT
								if (resultCount == 1) {
									authMapper.insertMenuAuthLevel1HistDelete(menuAuthVO);
								}
							}
						}
					}
					totalCount += menuAuthCount;
					totalSuccessCount += successCount;
					tmpObj.put("id", id);
					tmpObj.put("success", successCount);
					tmpObj.put("fail", menuAuthCount - successCount);
					results.add(tmpObj);
				}
			}
		} catch (Exception e) {
			LOGGER.error("### DB error {} ### ", httpMethod, e);
			obj.put("code", "FAIL");
			obj.put("timeStamp", formatter.format(new Date()));
			obj.put("message", "DB error");
			return obj.toString();
		}
		
		
		obj.put("timeStamp", formatter.format(new Date()));
		String code = totalCount == totalSuccessCount ? "SUC1" : "SUC2";
		obj.put("message", totalSuccessCount + " row " + tmpMsg + " among " + totalCount);
		obj.put("code", code);
		obj.put("results", results);
		
		return obj.toString();
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public String checkSynchronization() {
		// 오늘 날짜가 아닌 동기화날짜가 USER 테이블에 있는 지 
		UserVO unsynchronizedVO = authMapper.selectUnsynchronizedUser();
		LOGGER.debug("userCount : " + unsynchronizedVO.getTotalCnt());
		if (unsynchronizedVO.getTotalCnt() > 0) {
			JSONObject obj = new JSONObject();
			obj.put("code", "FAIL");
			obj.put("message", "USER TABLE SYNCHRONIZATION FAILED. Unsynchronized user data exists. The oldest unsynchronized date : " + unsynchronizedVO.getLstSynDtm());
			return obj.toString();
		} else { 
			return "true";
		}
	}

}
