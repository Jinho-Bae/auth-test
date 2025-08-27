package woori.itgmenu.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class MenuVO {

	private int pageSize;
	private int firstPageNo;	//첫번째 페이지번호
	private int prevPageNo;		//이전 페이지번호
	private int startPageNo;	//시작페이지
	private int pageNo;			//현재페이지번호
	private int endPageNo;		//끝 페이지
	private int nextPageNo;		//다음 페이지번호
	private int finalPageNo;	//마지막 페이지번호
	private int totalCnt;		//리스트 전체수		
	
/*
"APP_CD" 			VARCHAR2(32 BYTE) NOT NULL ENABLE, 
"MENU_CD" 			VARCHAR2(32 BYTE) NOT NULL ENABLE, 
"MENU_DEPTH" 		NUMBER(1,0) DEFAULT 0 NOT NULL ENABLE, 
"MENU_URL" 			VARCHAR2(1028 BYTE), 
"MENU_NM" 			VARCHAR2(2000 BYTE), 
"BSC_AUTH_LV" 		NUMBER(1,0) DEFAULT 0 NOT NULL ENABLE, 
"FST_CRE_ID" 		VARCHAR2(10 BYTE) NOT NULL ENABLE, 
"FST_CRE_DTM" 		VARCHAR2(14 BYTE) DEFAULT TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') NOT NULL ENABLE, 
"LST_CHG_ID" 		VARCHAR2(10 BYTE) NOT NULL ENABLE, 
"LST_CHG_DTM" 		VARCHAR2(14 BYTE) DEFAULT TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') NOT NULL ENABLE, 
CONSTRAINT "ITG_MENU_PK" 			PRIMARY KEY ("APP_CD", "MENU_CD")	
 */
	private String appCd;			//어플리케이션 코드
	private String menuCd;			//메뉴 코드
	private String menuCdPrefix;	//메뉴 코드 앞에서부터 substring한것 (특정메뉴의 하위 자식들을 가져올때, like '111_111_%'이런식으로...)
	private int menuDepth = -1;		//메뉴 Depth(0~5)
	private String menuUrl;			//메뉴 URL
	private String menuNm;			//메뉴명
	private String bscAuthLv;		//기본 권한 Level
	private String fstCreId;		//최초등록ID
	private String fstCreDtm;		//최초등록일시
	private String lstChgId;		//최종변경ID
	private String lstChgDtm;		//최종변경일시	
	private String useYn;			//사용여부
	
	private String menuType;		//관리자화면인지 사용자화면인지 구분값 (ADM 또는 USR)
	private String viewYn;			//VIEW메뉴여부
	private String editYn;			//EDIT메뉴여부
	
	private String searchWord;		//검색어
	private String authToUserYn;	//기존 사용자 권한 부여 여부
	
	//sql foreach에서 사용할 arrayList (selectMenuListHierarchy에서 사용한다)
	List<MenuVO> menuList = new ArrayList<MenuVO>();
	//메뉴 코드 문자열을 담은 배열
	private String[] menuCdList;
	
	public String[] getMenuCdList() {
		if (menuCdList != null) {
			String[] tempArr = new String[menuCdList.length];
			System.arraycopy(menuCdList, 0, tempArr, 0, menuCdList.length);
			return tempArr;
		} else {
			return null;
		}
	}
	public void setMenuCdList(String[] menuCdList) {
		if (menuCdList != null) {
			this.menuCdList = new String[menuCdList.length];
			System.arraycopy(menuCdList, 0, this.menuCdList, 0, menuCdList.length);
		} else {
			this.menuCdList = null;
		}
	}
	public int getPageSize() {
		return pageSize;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
	public int getFirstPageNo() {
		return firstPageNo;
	}
	public void setFirstPageNo(int firstPageNo) {
		this.firstPageNo = firstPageNo;
	}
	public int getPrevPageNo() {
		return prevPageNo;
	}
	public void setPrevPageNo(int prevPageNo) {
		this.prevPageNo = prevPageNo;
	}
	public int getStartPageNo() {
		return startPageNo;
	}
	public void setStartPageNo(int startPageNo) {
		this.startPageNo = startPageNo;
	}
	public int getPageNo() {
		return pageNo;
	}
	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}
	public int getEndPageNo() {
		return endPageNo;
	}
	public void setEndPageNo(int endPageNo) {
		this.endPageNo = endPageNo;
	}
	public int getNextPageNo() {
		return nextPageNo;
	}
	public void setNextPageNo(int nextPageNo) {
		this.nextPageNo = nextPageNo;
	}
	public int getFinalPageNo() {
		return finalPageNo;
	}
	public void setFinalPageNo(int finalPageNo) {
		this.finalPageNo = finalPageNo;
	}
	public int getTotalCnt() {
		return totalCnt;
	}
	public void setTotalCnt(int totalCnt) {
		this.totalCnt = totalCnt;
	}
	public String getAppCd() {
		return appCd;
	}
	public void setAppCd(String appCd) {
		this.appCd = appCd;
	}
	public String getMenuCd() {
		return menuCd;
	}
	public void setMenuCd(String menuCd) {
		this.menuCd = menuCd;
	}
	public String getMenuCdPrefix() {
		return menuCdPrefix;
	}
	public void setMenuCdPrefix(String menuCdPrefix) {
		this.menuCdPrefix = menuCdPrefix;
	}
	public int getMenuDepth() {
		return menuDepth;
	}
	public void setMenuDepth(int menuDepth) {
		this.menuDepth = menuDepth;
	}
	public String getMenuUrl() {
		return menuUrl;
	}
	public void setMenuUrl(String menuUrl) {
		this.menuUrl = menuUrl;
	}
	public String getMenuNm() {
		return menuNm;
	}
	public void setMenuNm(String menuNm) {
		this.menuNm = menuNm;
	}
	public String getBscAuthLv() {
		return bscAuthLv;
	}
	public void setBscAuthLv(String bscAuthLv) {
		this.bscAuthLv = bscAuthLv;
	}
	public String getFstCreId() {
		return fstCreId;
	}
	public void setFstCreId(String fstCreId) {
		this.fstCreId = fstCreId;
	}
	public String getFstCreDtm() {
		return fstCreDtm;
	}
	public void setFstCreDtm(String fstCreDtm) {
		this.fstCreDtm = fstCreDtm;
	}
	public String getLstChgId() {
		return lstChgId;
	}
	public void setLstChgId(String lstChgId) {
		this.lstChgId = lstChgId;
	}
	public String getLstChgDtm() {
		return lstChgDtm;
	}
	public void setLstChgDtm(String lstChgDtm) {
		this.lstChgDtm = lstChgDtm;
	}
	public String getUseYn() {
		return useYn;
	}
	public void setUseYn(String useYn) {
		this.useYn = useYn;
	}	
	public String getSearchWord() {
		return searchWord;
	}
	public void setSearchWord(String searchWord) {
		this.searchWord = searchWord;
	}
	public List<MenuVO> getMenuList() {
		return menuList;
	}
	public void setMenuList(List<MenuVO> menuList) {
		this.menuList = menuList;
	}	
	public String getMenuType() {
		return menuType;
	}
	public void setMenuType(String menuType) {
		this.menuType = menuType;
	}	
	public String getViewYn() {
		return viewYn;
	}
	public void setViewYn(String viewYn) {
		this.viewYn = viewYn;
	}
	public String getEditYn() {
		return editYn;
	}
	public void setEditYn(String editYn) {
		this.editYn = editYn;
	}
	public String getAuthToUserYn() {
		return authToUserYn;
	}
	public void setAuthToUserYn(String authToUserYn) {
		this.authToUserYn = authToUserYn;
	}
	@Override
	public String toString() {
		return "MenuVO [pageSize=" + pageSize + ", firstPageNo=" + firstPageNo + ", prevPageNo=" + prevPageNo
				+ ", startPageNo=" + startPageNo + ", pageNo=" + pageNo + ", endPageNo=" + endPageNo + ", nextPageNo="
				+ nextPageNo + ", finalPageNo=" + finalPageNo + ", totalCnt=" + totalCnt + ", appCd=" + appCd
				+ ", menuCd=" + menuCd + ", menuCdPrefix=" + menuCdPrefix + ", menuDepth=" + menuDepth + ", menuUrl="
				+ menuUrl + ", menuNm=" + menuNm + ", bscAuthLv=" + bscAuthLv + ", fstCreId=" + fstCreId
				+ ", fstCreDtm=" + fstCreDtm + ", lstChgId=" + lstChgId + ", lstChgDtm=" + lstChgDtm + ", useYn="
				+ useYn + ", menuType=" + menuType + ", viewYn=" + viewYn + ", editYn=" + editYn + ", searchWord="
				+ searchWord + ", authToUserYn=" + authToUserYn + ", menuList=" + menuList + ", menuCdList="
				+ Arrays.toString(menuCdList) + "]";
	}
	
}
