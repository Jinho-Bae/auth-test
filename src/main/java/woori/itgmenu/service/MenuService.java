package woori.itgmenu.service;

import java.util.HashMap;
import java.util.List;

public interface MenuService {

	//메뉴목록
	List<HashMap<String,Object>> selectMenuListNew(MenuVO menuVO) throws Exception;
	//메뉴목록 Hierarchical
	List<HashMap<String,Object>> selectMenuListHierarchyNew(MenuVO menuVO) throws Exception;
	//메뉴권한목록 in userId,grpId (ITG_MENU_AUTH에 USER_ID 또는 GRP_ID로 맵핑된 메뉴들 목록 추출) OUTERJOIN (맵핑된 권한이 없어도, 메뉴자체를 모두 추출)
	List<HashMap<String,Object>> selectMenuAuthListWithUserIdGrpIdOuterJoinNew(MenuAuthVO menuAuthVO) throws Exception;
	//상세
	HashMap<String, Object> selectMenuNew(MenuVO menuVO) throws Exception;
	//등록
	int insertMenuNew(MenuVO menuVO) throws Exception;
	//수정
	int updateMenuNew(MenuVO menuVO) throws Exception;
	//메뉴 활성/비활성
	int useYnUpdate(MenuVO menuVO) throws Exception;
	//count
	int selectMenuCntNew(MenuVO menuVO) throws Exception;

	//관리자YN Merge
	public int mergeAdmYn(MenuAuthVO menuAuthVO) throws Exception;	
	
	//메뉴권한 Merge
	public int mergeMenuAuthNew(MenuAuthVO menuAuthVO) throws Exception;
	
	//MenuAuth데이터 PK로 조회한 카운트
	public int selectMenuAuthCntNew(MenuAuthVO menuAuthVO) throws Exception;

	//메뉴권한 목록 추출 by appCd && (userId 또는 grpId)
	List<HashMap<String,Object>> selectMenuAuthListNew(MenuAuthVO menuAuthVO) throws Exception;	
	
	//관리자APP만 메뉴 추출
	List<HashMap<String,Object>> selectMgrMenuAuthListNew(MenuAuthVO menuAuthVO) throws Exception;
	
	//관리자관리에서 특정APP의 ADM_YN 체크시 해당 APP의 자식들 권한 모두 부여
	public int insertChildMenuAuth(MenuAuthVO menuAuthVO) throws Exception;
	
	//관리자관리에서 특정APP의 ADM_YN 체크 해제시 해당 APP의 자식들 권한 모두 삭제
	public int deleteChildMenuAuth(MenuAuthVO menuAuthVO) throws Exception;	
	
	//관리자관리에서 특정APP의 ADM_YN 체크시 디펄트로 통합권한관리자 및 사용자관리,역할그룹관리 권한 부여
	public int insertItgAuthmgrForSm(MenuAuthVO menuAuthVO) throws Exception;	
	
	//관리자관리에서 특정APP의 ADM_YN 체크 해제시 디펄트로 부여한 통합권한관리자 및 사용자관리,역할그룹관리 권한 삭제
	public int deleteItgAuthmgrForSm(MenuAuthVO menuAuthVO) throws Exception;		
	
}
