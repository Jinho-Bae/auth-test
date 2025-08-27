package woori.itguser.service;

public class UserVO {

	//페이징
	private int pageSize;
	private int firstPageNo;	//첫번째 페이지번호
	private int prevPageNo;		//이전 페이지번호
	private int startPageNo;	//시작페이지
	private int pageNo;			//현재페이지번호
	private int endPageNo;		//끝 페이지
	private int nextPageNo;		//다음 페이지번호
	private int finalPageNo;	//마지막 페이지번호
	private int totalCnt;		//리스트 전체수	
	
	//order by
	private String colNm;
	private String sorting;	
	
	private String userId;			//사용자 사번
	private String userNm;			//사용자 성명
	private String userComDis;		//사용자 회사구분
	private String userDeptCd;		//사용자 부서코드
	private String userDeptNm;		//사용자 부서명
	private String userType;		//사용자 타입(SS > SM > MM > UR)[슈퍼관리자 > 시스템관리자 > 메뉴관리자 > 유저]
	private String userLevelNm;		//사용자 직급명
	private String fstSynId;		//최초동기화ID(First Synchronization ID)
	private String fstSynDtm;		//최초동기화일시(First Synchronization Datetime)
	private String lstSynId;		//최종동기화ID(Last Synchronization ID)
	private String lstSynDtm;		//최종동기화일시(Last Synchronization Datetime)
	private String fstRegId;		//최초등록ID(First Register ID)
	private String fstRegDtm;		//최초등록일시(First Register Datetime)
	private String lstChgId;		//최종변경ID(Last Change ID)
	private String lstChgDtm;		//최종변경일시(Last Change Datetime)	
	
	private String searchComNm;		//검색항목
	private String searchWord;		//검색어
	private String searchUserId;	//사용자ID 단독으로 조회시 사용
	private String searchGrpId;		//그룹ID 단독으로 조회시 사용
	private String searchAppCd;		//특정 App를 선택하여 조회시 사용
//	private String searchAdmYn;		//관리자만 조회시 사용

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
	public String getColNm() {
		return colNm;
	}
	public void setColNm(String colNm) {
		this.colNm = colNm;
	}
	public String getSorting() {
		return sorting;
	}
	public void setSorting(String sorting) {
		this.sorting = sorting;
	}	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserNm() {
		return userNm;
	}
	public void setUserNm(String userNm) {
		this.userNm = userNm;
	}
	public String getUserComDis() {
		return userComDis;
	}
	public void setUserComDis(String userComDis) {
		this.userComDis = userComDis;
	}
	public String getUserDeptCd() {
		return userDeptCd;
	}
	public void setUserDeptCd(String userDeptCd) {
		this.userDeptCd = userDeptCd;
	}
	public String getUserDeptNm() {
		return userDeptNm;
	}
	public void setUserDeptNm(String userDeptNm) {
		this.userDeptNm = userDeptNm;
	}
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	public String getUserLevelNm() {
		return userLevelNm;
	}
	public void setUserLevelNm(String userLevelNm) {
		this.userLevelNm = userLevelNm;
	}		
	public String getFstSynId() {
		return fstSynId;
	}
	public void setFstSynId(String fstSynId) {
		this.fstSynId = fstSynId;
	}
	public String getFstSynDtm() {
		return fstSynDtm;
	}
	public void setFstSynDtm(String fstSynDtm) {
		this.fstSynDtm = fstSynDtm;
	}
	public String getLstSynId() {
		return lstSynId;
	}
	public void setLstSynId(String lstSynId) {
		this.lstSynId = lstSynId;
	}
	public String getLstSynDtm() {
		return lstSynDtm;
	}
	public void setLstSynDtm(String lstSynDtm) {
		this.lstSynDtm = lstSynDtm;
	}
	public String getFstRegId() {
		return fstRegId;
	}
	public void setFstRegId(String fstRegId) {
		this.fstRegId = fstRegId;
	}
	public String getFstRegDtm() {
		return fstRegDtm;
	}
	public void setFstRegDtm(String fstRegDtm) {
		this.fstRegDtm = fstRegDtm;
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
	public String getSearchComNm() {
		return searchComNm;
	}
	public void setSearchComNm(String searchComNm) {
		this.searchComNm = searchComNm;
	}	
	public String getSearchWord() {
		return searchWord;
	}
	public void setSearchWord(String searchWord) {
		this.searchWord = searchWord;
	}
	public String getSearchUserId() {
		return searchUserId;
	}
	public void setSearchUserId(String searchUserId) {
		this.searchUserId = searchUserId;
	}
	public String getSearchGrpId() {
		return searchGrpId;
	}
	public void setSearchGrpId(String searchGrpId) {
		this.searchGrpId = searchGrpId;
	}
	public String getSearchAppCd() {
		return searchAppCd;
	}
	public void setSearchAppCd(String searchAppCd) {
		this.searchAppCd = searchAppCd;
	}	
//	public String getSearchAdmYn() {
//		return searchAdmYn;
//	}
//	public void setSearchAdmYn(String searchAdmYn) {
//		this.searchAdmYn = searchAdmYn;
//	}	
}
