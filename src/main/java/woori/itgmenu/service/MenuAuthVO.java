package woori.itgmenu.service;

import java.util.ArrayList;
import java.util.List;

public class MenuAuthVO {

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
	"APP_CD" VARCHAR2(32 BYTE) NOT NULL ENABLE, 
	"MENU_CD" VARCHAR2(32 BYTE) NOT NULL ENABLE, 
	"USER_ID" VARCHAR2(30 BYTE) DEFAULT 'grp' NOT NULL ENABLE, 
	"GRP_ID" NUMBER(22,0) DEFAULT 0 NOT NULL ENABLE, 
	"AUTH_TGT" VARCHAR2(32 BYTE) NOT NULL ENABLE, 
	"AUTH_LV" NUMBER(1,0) NOT NULL ENABLE, 
	"EXT_AUTH" VARCHAR2(200 BYTE), 
	"FST_CRE_ID" VARCHAR2(10 BYTE) NOT NULL ENABLE, 
	"FST_CRE_DTM" VARCHAR2(14 BYTE) DEFAULT TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') NOT NULL ENABLE, 
	"LST_CHG_ID" VARCHAR2(10 BYTE) NOT NULL ENABLE, 
	"LST_CHG_DTM" VARCHAR2(14 BYTE) DEFAULT TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') NOT NULL ENABLE,  	
 */
	
	private String appCd;		//어플리케이션 코드
	private String menuCd;		//메뉴 코드
	private int menuDepth = -1;
	private String userId;		//유저 ID
	private int grpId;			//그룹 ID
	private String authTgt;		//권한 대상
	private String authLv;		//권한 레벨
	private String extAuth;		//확장 권한
	private String fstCreId;	//최초등록ID
	private String fstCreDtm;	//최초등록일시
	private String lstChgId;	//최종변경ID
	private String lstChgDtm;	//최종변경일시
	
	//sql foreach에서 사용할 arrayList
	List<MenuAuthVO> menuAuthList = new ArrayList<MenuAuthVO>();	
	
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
	public int getMenuDepth() {
		return menuDepth;
	}
	public void setMenuDepth(int menuDepth) {
		this.menuDepth = menuDepth;
	}	
	public void setMenuCd(String menuCd) {
		this.menuCd = menuCd;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public int getGrpId() {
		return grpId;
	}
	public void setGrpId(int grpId) {
		this.grpId = grpId;
	}
	public String getAuthTgt() {
		return authTgt;
	}
	public void setAuthTgt(String authTgt) {
		this.authTgt = authTgt;
	}
	public String getAuthLv() {
		return authLv;
	}
	public void setAuthLv(String authLv) {
		this.authLv = authLv;
	}
	public String getExtAuth() {
		return extAuth;
	}
	public void setExtAuth(String extAuth) {
		this.extAuth = extAuth;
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
	public List<MenuAuthVO> getMenuAuthList() {
		return menuAuthList;
	}
	public void setMenuAuthList(List<MenuAuthVO> menuAuthList) {
		this.menuAuthList = menuAuthList;
	}

	



	//아래부터 추가된 필드
	private String admYn;		//관리자여부(DEPTH가 0일때만 존재)
	private String viewGrayYn;	//DEPTH 0의 VIEW_AUTH_YN가 Y일때, 자식메뉴들의 VIEW_AUTH_YN중 하나이상이 N일때 Y로 저장됨)
	private String editGrayYn;	//DEPTH 0의 EDIT_AUTH_YN가 Y일때, 자식메뉴들의 EDIT_AUTH_YN중 하나이상이 N일때 Y로 저장됨)
	private String viewAuthYn;	//VIEW권한여부
	private String editAuthYn;	//EDIT권한여부
	private String srNo;		//SR 번호	
	private String srDes;		//수정 내용
	
	public String getAdmYn() {
		return admYn;
	}
	public void setAdmYn(String admYn) {
		this.admYn = admYn;
	}
	public String getViewGrayYn() {
		if (this.viewGrayYn == null || "".equals(this.viewGrayYn)) {
			return "N";
		} else {
			return viewGrayYn;	
		}
	}
	public void setViewGrayYn(String viewGrayYn) {
		this.viewGrayYn = viewGrayYn;
	}
	public String getEditGrayYn() {
		if (this.editGrayYn == null || "".equals(this.editGrayYn)) {
			return "N";
		} else {
			return editGrayYn;	
		}		
	}
	public void setEditGrayYn(String editGrayYn) {
		this.editGrayYn = editGrayYn;
	}
	public String getViewAuthYn() {
		if (this.viewAuthYn == null || "".equals(this.viewAuthYn)) {
			return "N";
		} else {
			return viewAuthYn;	
		}			
	}
	public void setViewAuthYn(String viewAuthYn) {
		this.viewAuthYn = viewAuthYn;
	}
	public String getEditAuthYn() {
		if (this.editAuthYn == null || "".equals(this.editAuthYn)) {
			return "N";
		} else {
			return editAuthYn;	
		}		
	}
	public void setEditAuthYn(String editAuthYn) {
		this.editAuthYn = editAuthYn;
	}
	public String getSrNo() {
		return srNo;
	}
	public void setSrNo(String srNo) {
		this.srNo = srNo;
	}
	public String getSrDes() {
		return srDes;
	}
	public void setSrDes(String srDes) {
		this.srDes = srDes;
	}	

	//20201008 추가
	private String userType;
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("MenuAuthVO [appCd=").append(appCd).append(", menuCd=").append(menuCd).append(", userId=")
				.append(userId).append(", fstCreId=").append(fstCreId).append(", fstCreDtm=").append(fstCreDtm)
				.append(", lstChgId=").append(lstChgId).append(", lstChgDtm=").append(lstChgDtm).append(", admYn=")
				.append(admYn).append(", viewGrayYn=").append(viewGrayYn).append(", editGrayYn=").append(editGrayYn)
				.append(", viewAuthYn=").append(viewAuthYn).append(", editAuthYn=").append(editAuthYn).append(", srNo=")
				.append(srNo).append(", srDes=").append(srDes).append("]");
		return builder.toString();
	}
	
}
