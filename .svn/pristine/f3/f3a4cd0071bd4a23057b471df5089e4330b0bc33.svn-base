package woori.itguser.service.impl;

import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.itguser.service.UserVO;

@Repository
public class UserMapper {

	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;	
	
	//관리자 cnt 추출
	public int selectMgrTotalCnt(UserVO userVO) throws Exception{
		return sqlSessionBdsauth.selectOne("UserMapperNew.selectMgrTotalCnt", userVO);
	}
	
	//관리자 목록 추출
	public List<HashMap<String, Object>> selectMgrList(UserVO userVO) throws Exception{
		return sqlSessionBdsauth.selectList("UserMapperNew.selectMgrList", userVO);
	}
	
	//관리자 CSV추출
	public List<HashMap<String, Object>> selectMgrCsv() throws Exception{
		return sqlSessionBdsauth.selectList("UserMapperNew.selectMgrCsv");
	}	
	
	//유저 cnt 추출
	public int selectUserTotalCntNew(UserVO userVO) throws Exception{
		return sqlSessionBdsauth.selectOne("UserMapperNew.selectUserTotalCnt", userVO);
	}
	
	//유저 목록 추출
	public List<HashMap<String, Object>> selectUserListNew(UserVO userVO) throws Exception{
		return sqlSessionBdsauth.selectList("UserMapperNew.selectUserList", userVO);
	}
	
	//유저 CSV추출
	public List<HashMap<String, Object>> selectUserCsv(UserVO userVO) throws Exception{
		return sqlSessionBdsauth.selectList("UserMapperNew.selectUserCsv", userVO);
	}		
	
	//유저 보유권한 수정
	public int updateUserNew(UserVO userVO) throws Exception {
		return sqlSessionBdsauth.update("UserMapperNew.updateUser", userVO);
	}
	
	//유저 한명 추출
	public HashMap<String, Object> selectUserNew(UserVO userVO) throws Exception{
		List<HashMap<String, Object>> userList =  sqlSessionBdsauth.selectList("UserMapperNew.selectUser", userVO);
		if (userList!=null && userList.size()==1) {
			return userList.get(0);
		} else {
			return null;
		}
	}	
	
	//SM인 appCd들을 ","로 구분하려 하나의 문자열로 리턴 (자신이 관리하고 있는 appCd만 출력하는 로직에 사용)
	public String selectAppSumNew(UserVO userVO) throws Exception {
		List<HashMap<String, Object>> appCdList =  sqlSessionBdsauth.selectList("UserMapperNew.selectAppSum", userVO);
		if (appCdList!=null && appCdList.size()==1 && appCdList.get(0)!=null && appCdList.get(0).get("APP_SUM")!=null) {
			return (String)appCdList.get(0).get("APP_SUM");	
		} else {
			return "";
		}
	}			
	
}
