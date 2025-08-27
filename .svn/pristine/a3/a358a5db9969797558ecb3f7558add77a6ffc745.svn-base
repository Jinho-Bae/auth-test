package woori.itgmenu.service.impl;

import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.itgmenu.service.MenuAuthHstVO;
import woori.itgmenu.service.MenuAuthVO;
import woori.itgmenu.service.MenuVO;

@Repository
public class MenuMapper {

	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;		

	//메뉴 목록 추출
	public List<HashMap<String, Object>> selectMenuListNew(MenuVO menuVO) throws Exception{
		return sqlSessionBdsauth.selectList("MenuMapperNew.selectMenuList", menuVO);
	}
	
	//메뉴 목록 추출 Hierarchical
	public List<HashMap<String, Object>> selectMenuListHierarchyNew(MenuVO menuVO) throws Exception{
		return sqlSessionBdsauth.selectList("MenuMapperNew.selectMenuListHierarchy", menuVO);
	}
	
	//메뉴권한목록 in userId,grpId (ITG_MENU_AUTH에 USER_ID 또는 GRP_ID로 맵핑된 메뉴들 목록 추출) OUTERJOIN (맵핑된 권한이 없어도, 메뉴자체를 모두 추출)
	public List<HashMap<String, Object>> selectMenuAuthListWithUserIdGrpIdOuterJoinNew(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.selectList("MenuMapperNew.selectMenuAuthListWithUserIdGrpIdOuterJoin", menuAuthVO);
	}		
	
	//메뉴 상세
	public HashMap<String, Object> selectMenuOneNew(MenuVO menuVO) throws Exception {
		return sqlSessionBdsauth.selectOne("MenuMapperNew.selectMenuOne", menuVO);
	}

	//메뉴 등록
	public int insertMenuNew(MenuVO menuVO) throws Exception {
		return sqlSessionBdsauth.insert("MenuMapperNew.insertMenu", menuVO);
	}

	//메뉴 수정
	public int updateMenuNew(MenuVO menuVO) throws Exception {
		return sqlSessionBdsauth.update("MenuMapperNew.updateMenu", menuVO);
	}

	//메뉴 활성/비활성
	public int useYnUpdate(MenuVO menuVO) throws Exception {
		return sqlSessionBdsauth.update("MenuMapperNew.useYnUpdate", menuVO);
	}
	
	//자식메뉴 갯수 리턴
	public int selectMenuCntNew(MenuVO menuVO) throws Exception {
		return sqlSessionBdsauth.selectOne("MenuMapperNew.selectMenuCnt", menuVO);
	}	
	
	//메뉴권한 Merge
	public int mergeAdmYn(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.update("MenuMapperNew.mergeAdmYn", menuAuthVO);
	}	
	
	//메뉴권한 Merge
	public int mergeMenuAuthNew(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.update("MenuMapperNew.mergeMenuAuth", menuAuthVO);
	}
	
	//MenuAuth데이터 PK로 조회한 카운트
	public int selectMenuAuthCntNew(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.selectOne("MenuMapperNew.selectMenuAuthCnt", menuAuthVO);
	}
	
	//메뉴권한 목록 추출 by appCd && (userId 또는 grpId)
	public List<HashMap<String, Object>> selectMenuAuthListNew(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.selectList("MenuMapperNew.selectMenuAuthList", menuAuthVO);
	}		
	
	//메뉴권한 목록 추출 - 관리자 APP만
	public List<HashMap<String, Object>> selectMgrMenuAuthListNew(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.selectList("MenuMapperNew.selectMgrMenuAuthList", menuAuthVO);
	}			
	
	//관리자관리에서 특정APP의 ADM_YN 체크시 해당 APP의 자식들 권한 모두 부여
	public int insertChildMenuAuth(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.insert("MenuMapperNew.insertChildMenuAuth", menuAuthVO);
	}		
	
	//관리자관리에서 특정APP의 ADM_YN 체크 해제시 해당 APP의 자식들 권한 모두 삭제
	public int deleteChildMenuAuth(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.delete("MenuMapperNew.deleteChildMenuAuth", menuAuthVO);
	}
	
	//관리자관리에서 특정APP의 ADM_YN 체크시 디펄트로 통합권한관리자 및 사용자관리,역할그룹관리 권한 부여
	public int insertItgAuthmgrForSm(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.insert("MenuMapperNew.insertItgAuthmgrForSm", menuAuthVO);
	}		
	
	//관리자관리에서 특정APP의 ADM_YN 체크 해제시 디펄트로 부여한 통합권한관리자 및 사용자관리,역할그룹관리 권한 삭제
	public int deleteItgAuthmgrForSm(MenuAuthVO menuAuthVO) throws Exception {
		return sqlSessionBdsauth.delete("MenuMapperNew.deleteItgAuthmgrForSm", menuAuthVO);
	}	
			
}
