package woori.itguser.service;

import java.util.HashMap;
import java.util.List;

public interface UserService {

	//관리자 토탈 카운트
	public int selectMgrTotalCnt(UserVO userVO) throws Exception;
	//관리자 리스트
	List<HashMap<String,Object>> selectMgrList(UserVO userVO) throws Exception;
	//관리자 CSV
	public List<HashMap<String, Object>> selectMgrCsv() throws Exception;
	
	//사용자 토탈 카운트
	public int selectUserTotalCntNew(UserVO userVO) throws Exception;
	//사용자 리스트
	List<HashMap<String,Object>> selectUserListNew(UserVO userVO) throws Exception;
	//사용자 CSV
	public List<HashMap<String, Object>> selectUserCsv(UserVO userVO) throws Exception;
	//상세
	public HashMap<String, Object> selectUserNew(UserVO userVO) throws Exception;
	//등록
	int insertUserNew(UserVO userVO) throws Exception;
	//수정
	int updateUserNew(UserVO userVO) throws Exception;
	//삭제
	int deleteUserNew(UserVO userVO) throws Exception;
	//병합
	int mergeUserNew(UserVO userVO) throws Exception;
	
	public String selectAppSumNew(UserVO userVO) throws Exception;
	
}
