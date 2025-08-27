package woori.itggroup.controller;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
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
import javax.transaction.Transactional;

import org.json.simple.JSONArray;
//import org.json.JSONObject;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import au.com.bytecode.opencsv.CSVWriter;
import woori.com.Paging;
import woori.com.util.CommonUtil;
import woori.com.util.StringUtil;
import woori.itgauth.service.AuthService;
import woori.itggroup.service.GroupMemberVO;
import woori.itggroup.service.GroupService;
import woori.itggroup.service.GroupVO;
import woori.itgmenu.service.MenuAuthVO;
import woori.itguser.service.UserVO;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;

@Controller
//@RequestMapping(value="/group")
public class GroupController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GroupController.class);
	
	@Resource(name = "groupService")
	private GroupService groupService;
	
	/** UsersLogService */
	@Autowired
	private UsersLogService usersLogService;	
	
	/** AuthService */
	@Resource(name = "authService")
	private AuthService authService;	
	
	//그룹관리 > 그룹목록
	//@RequestMapping(value = "/groupList.do")
	public String groupList(@ModelAttribute("groupVO") GroupVO groupVO, HttpServletRequest request, ModelMap model) throws Exception {
		LOGGER.info("GroupController : /group/groupList.do");
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
		// searchWord XSS 처리
		groupVO.setSearchWord(StringUtil.filterXSS(groupVO.getSearchWord()));
		groupVO.setSearchCriteria(StringUtil.filterXSS(groupVO.getSearchCriteria()));
		int totCnt = groupService.selectGroupCnt(groupVO);
		LOGGER.debug("totCnt = " + totCnt);
		
		Paging pageInfo = new Paging();
		int pageNo = groupVO.getPageNo() == 0 ? 1 : groupVO.getPageNo();
		int pageSize = 10;
		if (groupVO.getPageSize() != 0) {
			pageSize = groupVO.getPageSize();
		}
		
		// 필요한지 확인 필요
		groupVO.setPageNo(pageNo);
		groupVO.setPageSize(pageSize);
		
		String searchCriteria = groupVO.getSearchCriteria();
		String searchWord = groupVO.getSearchWord();
		LOGGER.debug(searchCriteria + " " + searchWord + "에 대해 검색");
		
		List<GroupVO> groupListOrigin = null;
		// 검색 경우의 수에 대해 searchCriteria, searchWord 값이 어떻게 들어오는지 확인 필요
		// 최초 페이지에 들어올 땐 둘 다 null
		// 빈칸으로 검색 시 searchWord ""
		if (searchCriteria != null && !searchCriteria.equals("")) {
			if (searchCriteria.equals("grpNm")) {
				LOGGER.debug("검색 조건 그룹명");
				groupListOrigin = groupService.selectGroupList(groupVO);
			} else {
				LOGGER.debug("검색 조건 그룹명이 아닌 나머지 중 하나");
				groupListOrigin = groupService.selectGroupListAll(groupVO);		// parameter 삭제 필요
			}
		} else {
			LOGGER.debug("검색 조건 없음");
			groupListOrigin = groupService.selectGroupList(groupVO);
		}
		// 둘 다 null && searchCriteria.equals("grpNm")일 때와
		// 
		List<GroupVO> groupList = new ArrayList<GroupVO>();
		
//		groupVO.setSearchWord(searchWord);
		
		boolean isSearched = false;
		if (searchCriteria != null && !searchCriteria.equals("") 
				&& !searchCriteria.equals("grpNm")) {
			UserVO userVO = new UserVO();
			if (searchCriteria.equals("userId")) {
				userVO.setUserId(searchWord);
			} else if (searchCriteria.equals("userNm")) {
				userVO.setUserNm(searchWord);
			}
			List<GroupMemberVO> groupMemberList = groupService.selectGroupMemberList(userVO);
			LOGGER.debug("listorigin size : " + groupListOrigin.size() + " list size : " + groupMemberList.size());
			totCnt = 0;
			for (GroupVO gVO : groupListOrigin) {
				for (GroupMemberVO gmVO : groupMemberList) {
					// groupListOrigin의 for문 돌면서 gmVO에 해당하는 것만 groupList에 넣는다.
					if (gmVO.getGrpId() == gVO.getGrpId()) {
						groupList.add(gVO);
						totCnt++;
						break;
					}
				}
			}
			isSearched = true;
		}
		if (isSearched) {
			model.addAttribute("groupList", groupList);
		} else {
			model.addAttribute("groupList", groupListOrigin);
		}

		pageInfo.setPageNo(pageNo);
		pageInfo.setPageSize(pageSize);
		pageInfo.setTotalCnt(totCnt);
		model.addAttribute("pageInfo", pageInfo);
		model.addAttribute("totCnt", totCnt);
		// model.addAttribute("groupMemberList", groupMemberList);
		return "/itggroup/groupList";
	}
	
	//@RequestMapping(value = "/groupWrite.do")
	public String groupInsert(@ModelAttribute("groupVO") GroupVO groupVO
								,HttpServletRequest request, ModelMap model) throws Exception {
		LOGGER.info("GroupController : /group/groupInsert.do");
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
			LOGGER.error("########## auth json ERROR #############");
		}
		if (tgtMenuAuthLv < 1) {
			return "redirect:/error/error1.jsp";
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
		model.addAttribute("cuFlag", "C");
		return "itggroup/groupDtl";
	}
	
	//@RequestMapping(value = "/groupDtl.do")
	public String groupUpdate(@RequestParam("grpId") int grpId, @ModelAttribute("groupVO") GroupVO groupVO
								, HttpServletRequest request, ModelMap model) throws Exception {
		LOGGER.info("GroupController : /group/groupUpdate.do");
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
			//jsonData = CommonUtil.httpConnectionJsonMgr(ssoUserId);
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
		LOGGER.debug("queryString : grpId=" + grpId);
		LOGGER.debug("search: " + groupVO.getSearchCriteria() + " " + groupVO.getSearchWord());
		List<UserVO> groupUserList = groupService.selectGroupUserList(grpId);
		//System.out.println(groupUserList.toString());
		GroupVO groupVO1 = groupService.selectGroupName(grpId);
		LOGGER.debug("grpNm: " + groupVO1.getGrpNm());
		model.addAttribute("groupUserList", groupUserList);
		model.addAttribute("grpNm", groupVO1.getGrpNm());
		model.addAttribute("cuFlag", "U");
		return "itggroup/groupDtl";
	}
	
	//@RequestMapping(value = "/groupUserList.do")
	public String groupUserList(@RequestParam(required=false) String searchWord
								,@RequestParam(required=false) String searchCriteria
								,@RequestParam int grpId
								,@ModelAttribute("userVO") UserVO userVO
								, HttpServletRequest request, ModelMap model) throws Exception {
		LOGGER.info("GroupController : /group/groupUserList.do");
		// 부모창에서 검색으로 들어온 경우, queryString으로 받은 검색어를 SQL query parameter로 담기
		// 검색어 XSS 처리
		userVO.setUserNm(StringUtil.filterXSS(userVO.getUserNm()));
		userVO.setUserId(StringUtil.filterXSS(userVO.getUserId()));
		userVO.setUserLevelNm(StringUtil.filterXSS(userVO.getUserLevelNm()));
		userVO.setUserDeptNm(StringUtil.filterXSS(userVO.getUserDeptNm()));
		
		//페이징 처리
		int totCnt = groupService.selectUserListCnt(userVO);
		Paging pageInfo = new Paging();
		int pageNo = userVO.getPageNo() == 0 ? 1 : userVO.getPageNo();
		int pageSize = 10;
		if (userVO.getPageSize() != 0) {
			pageSize = userVO.getPageSize();
		}
		pageInfo.setPageNo(pageNo);
		pageInfo.setPageSize(pageSize);
		pageInfo.setTotalCnt(totCnt);
		model.addAttribute("pageInfo", pageInfo);
		model.addAttribute("totCnt", totCnt);
		userVO.setPageNo(pageNo);
		userVO.setPageSize(pageSize);		
		List<HashMap<String, Object>> userList = groupService.selectUserList(userVO);
		LOGGER.debug("검색할 data: " + userVO.getUserComDis() + " " + userVO.getUserNm() + " " + 
					userVO.getUserDeptNm() + " " + userVO.getUserId() + " " + userVO.getUserLevelNm());
		
		List<UserVO> groupUserList = groupService.selectGroupUserList(grpId);	// 서버에서 받아오는 게 아니라 부모창에서 받아오는 것으로 수정 요
		model.addAttribute("groupUserList", groupUserList);
		model.addAttribute("userList", userList);
		model.addAttribute("userVO", userVO);
		return "itggroup/groupUserList";
	}
	
	//@RequestMapping(value = "/create.do")
	@Transactional
	public String createGroup(@ModelAttribute("groupVO") GroupVO groupVO
								,HttpServletRequest request
								,RedirectAttributes redirectAttributes) throws Exception {
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
			LOGGER.error("########## auth json ERROR #############");
		}
		if (tgtMenuAuthLv < 1) {
			return "redirect:/error/error1.jsp";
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
		// 그룹명 XSS 처리
		String grpNm = StringUtil.filterXSS(groupVO.getGrpNm());
		// 그룹명 100 byte 초과 체크
		if (grpNm.getBytes().length > 100) {
			return "redirect:/error/error2.jsp";
		}
		groupVO.setGrpNm(grpNm);
		// 그룹 등록한 사용자
		// GroupVO groupVO = new GroupVO();
		groupVO.setFstRegId(ssoUserId);
		// groupVO.setGrpNm(grpNm);
		LOGGER.debug("FST_REG_ID : " + groupVO.getFstRegId());
		LOGGER.debug("grpNm : " + groupVO.getGrpNm());
		
//		System.out.println("grpNm : " + groupVO.getGrpNm());
		// 그룹 생성
		int resultCnt = groupService.insertGroup(groupVO);
//		System.out.println(resultCnt == 1 ? "insert success" : "insert fail");
		int grpId = groupVO.getGrpId();
		LOGGER.debug("생성된 pk(grpId) : " + grpId);
		String[] userIdArr = request.getParameterValues("userIdSent");
		
		GroupMemberVO groupMemberVO = new GroupMemberVO();
		List<GroupMemberVO> tmpGroupMemberList =  new ArrayList<GroupMemberVO>();
		GroupMemberVO tmpGroupMemberVO = null;
		if (userIdArr != null) {
			for (int i = 0; i < userIdArr.length; i++) {
				tmpGroupMemberVO = new GroupMemberVO();
				tmpGroupMemberVO.setUserId(userIdArr[i]);
				tmpGroupMemberVO.setGrpId(grpId);
				tmpGroupMemberVO.setFstRegId(ssoUserId);
				tmpGroupMemberList.add(tmpGroupMemberVO);
			}
			
			if (tmpGroupMemberList!=null && tmpGroupMemberList.size()>0) {
				groupMemberVO.setGroupMemberList(tmpGroupMemberList);
				groupService.insertAllGroupMember(groupMemberVO);	
			}
		} else {
			LOGGER.info("userId arr is null");
		}
		redirectAttributes.addFlashAttribute("groupVO", groupVO);
		return "redirect:groupList.do";
	}
	
	//@RequestMapping(value = "/update.do")
	@Transactional
	public String updateGroup(@RequestParam("grpId") int grpId
								,@ModelAttribute("groupVO") GroupVO groupVO
								,HttpServletRequest request
								,RedirectAttributes redirectAttributes) throws Exception {
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
			LOGGER.error("########## auth json ERROR #############");
		}
		if (tgtMenuAuthLv < 1) {
			return "redirect:/error/error1.jsp";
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
		// 그룹명 XSS 처리
		String grpNm = StringUtil.filterXSS(groupVO.getGrpNm());
		// 그룹명 100 byte 초과 체크
		if (grpNm.getBytes().length > 100) {
			return "redirect:/error/error2.jsp";
		}
		groupVO.setGrpNm(grpNm);
		// 필요한 것 : userId(GroupMemberVO), grpId(GroupMemberVO), fstRegId, lstChgId(ssoId)
		// 기존 GROUPS_MEMBER를 전부 삭제하고 새로 생성
		LOGGER.debug("/group/update.do" + "grpId: " + grpId);
		
		String[] userIdArr = request.getParameterValues("userIdSent");
		groupService.updateGroup(userIdArr, grpId, ssoUserId);
		LOGGER.debug("grpNmSent: " + groupVO.getGrpNm());
		if (groupVO.getGrpNm().equals("")) {
			LOGGER.debug("수정하지 않음");
		} else {
			groupService.updateGroup(grpId, ssoUserId, groupVO.getGrpNm());
		}
		String searchWord = "";
		String searchCriteria = "";
		if (groupVO.getSearchWord() != null) {
			searchWord = "&searchWord=" + groupVO.getSearchWord();
		}
		if (groupVO.getSearchCriteria() != null) {
			searchCriteria = "&searchCriteria=" + groupVO.getSearchCriteria();
		}
		LOGGER.debug("searchWord : " + searchWord + "searchCriteria" + searchCriteria);
		redirectAttributes.addFlashAttribute("groupVO", groupVO);
		return "redirect:groupList.do";
	}
	
	//@RequestMapping(value = "/delete.do")
	@Transactional
	public String deleteGroup(@ModelAttribute GroupVO groupVO
								,HttpServletRequest request) throws Exception {
		LOGGER.info("/group/delete.do " + groupVO.getGrpId());
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
			LOGGER.error("########## auth json ERROR #############");
		}
		if (tgtMenuAuthLv < 1) {
			return "redirect:/error/error1.jsp";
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
		int resultCnt = groupService.deleteGroup(groupVO);
		return "redirect:groupList.do";
	}
	
	//@RequestMapping(value = "/duplicateCheck.do", method = RequestMethod.POST, produces = "application/json;charset=utf-8")
	@ResponseBody
	public String duplicateCheck(@ModelAttribute("groupVO") GroupVO groupVO) throws Exception {
		JSONObject obj = new JSONObject();
		// grpNm XSS 처리
		groupVO.setGrpNm(StringUtil.filterXSS(groupVO.getGrpNm()));
		boolean isValid = groupService.selectGroupOne(groupVO) == 0 ? true : false;
		if (isValid) {
			LOGGER.debug("중복하지 않음");
			obj.put("isValid", true);
			//return Collections.singletonMap("success", "true");
		} else {
			obj.put("isValid", false);
			//return Collections.singletonMap("success", "false");
		}
		return StringUtil.filterXSS(obj.toString());
	}
	
	//@RequestMapping(value = "/downloadCsv.do", method = RequestMethod.POST)
	public void downloadCsv(@ModelAttribute("groupVO") GroupVO groupVO, HttpServletRequest request, HttpServletResponse response) {

		LOGGER.info("/group/downloadCsv.do " + "csvType: " + groupVO.getCsvType());
		
		//step1 : 접근하려는 app,menu,사용자정보 설정
		String currentAppCd = "itg_authmgr";
		String currentMenuCd = "003_000_000_000_000";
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
			String page = groupVO.getCsvType() == 0 ? "역할그룹관리_그룹" : "역할그룹관리_사용자";

			String searchCriteria = groupVO.getSearchCriteria();
			String searchWord = groupVO.getSearchWord();
			LOGGER.debug(searchCriteria + " " + groupVO.getSearchWord() + "에 대해 검색");
			
			fileName.append(page).append("_").append(today).append(".csv");
			response.setContentType("application/x-msdownload");
			CommonUtil.setDisposition(fileName.toString(), request, response);
			cw = new CSVWriter(new OutputStreamWriter (response.getOutputStream(),"EUC-KR"),',','"');
			String[] columnsTitle = null;
			String[] columns = null;
			
			if (groupVO.getCsvType() == 0) {
				List<GroupVO> groupList = groupService.selectGroupListAll(groupVO);
				
				columnsTitle = new String[]{"그룹 ID", "역할그룹명", "사용자 수", "최초 등록자 ID", "최초 등록 일시", "최종 등록자 ID", "최종 등록 일시"};
				cw.writeNext(columnsTitle);
				columns = new String[]{"getGrpId", "getGrpNm", "getMemberCnt", "getFstRegId", "getFstRegDtm", "getLstChgId", "getLstChgDtm"};
				
				if(groupList != null && groupList.size() > 0){
					for (GroupVO group : groupList) {
						String[] data = new String[columns.length];
						for (int i = 0; i < columns.length; i++) {
							String methodName = columns[i];
							Method m = GroupVO.class.getMethod(methodName);
							if(m.invoke(group) != null){
//								if (columns[i].equals("getFstRegDtm") || columns[i].equals("getLstChgDtm")) {
//									SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
//									Date date = sdf.parse(String.valueOf(m.invoke(group)));
//									SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//									String sDate = sdf2.format(date);
//									data[i] = sDate;
//								} else {
//									data[i] = String.valueOf(m.invoke(group));	
//								}
								data[i] = String.valueOf(m.invoke(group));
							}
						}
						cw.writeNext(data);
					}
				}
				
			} else if (groupVO.getCsvType() == 1) {
				UserVO userVO = new UserVO();
				if (searchCriteria.equals("userId")) {
					userVO.setUserId(searchWord);
				} else if (searchCriteria.equals("userNm")) {
					userVO.setUserNm(searchWord);
				} else if (searchCriteria.equals("grpNm")) {
					userVO.setSearchWord(searchWord);
				}
				List<GroupMemberVO> groupMemberListOrigin = groupService.selectGroupMemberList(userVO);
				List<GroupMemberVO> groupMemberList = new ArrayList<GroupMemberVO>();
				boolean isSearched = false;
				// 검색한 데이터
				if (searchCriteria != null) {
					List<GroupVO> groupList = groupService.selectGroupListAll(groupVO);
					LOGGER.debug("listorigin size : " + groupMemberListOrigin.size() + " list size : " + groupList.size());
					for (GroupMemberVO gmVO : groupMemberListOrigin) {
						for (GroupVO gVO : groupList) {
							// groupMemberListOrigin의 for문 돌면서 gVO에 해당하는 것만 groupMemberList에 넣는다.
							if (gmVO.getGrpId() == gVO.getGrpId()) {
//							System.out.println("gVO id=" + gVO.getGrpId() + " gmVO id=" + gmVO.getGrpId());
								groupMemberList.add(gmVO);
							}
						}
					}
					isSearched = true;
				}
				// 검색 안한 데이터
				if (!isSearched) {
					groupMemberList.addAll(groupMemberListOrigin);
				}
				
				columnsTitle = new String[]{"그룹 ID", "역할그룹명", "사용자명", "최초 등록자 ID", "최초 등록 일시", "최종 등록자 ID", "최종 등록 일시"};
				cw.writeNext(columnsTitle);
				columns = new String[]{"getGrpId", "getGrpNm", "getUserNm", "getFstRegId", "getFstRegDtm", "getLstChgId", "getLstChgDtm"};
				
				if(groupMemberList != null && groupMemberList.size() > 0){
					for (GroupMemberVO groupMember : groupMemberList) {
						String[] data = new String[columns.length];
						for (int i = 0; i < columns.length; i++) {
							String methodName = columns[i];
							Method m = GroupMemberVO.class.getMethod(methodName);
							if(m.invoke(groupMember) != null){
								if (columns[i].equals("getFstRegDtm") || columns[i].equals("getLstChgDtm")) {
									SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
									Date date = sdf.parse(String.valueOf(m.invoke(groupMember)));
									SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
									String sDate = sdf2.format(date);
									data[i] = sDate;
								} else {
									data[i] = String.valueOf(m.invoke(groupMember));	
								}
							}
						}
						cw.writeNext(data);
					}
				}
			}
			
			cw.flush();
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		} finally {
			if(cw != null) {
				try {
					cw.close();
				} catch (IOException e) {
					LOGGER.error(e.getMessage(), e);
				}
			}
		}
	}



}
