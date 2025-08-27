package woori.itggroup.service;

import java.util.HashMap;
import java.util.List;

import woori.itguser.service.UserVO;

public interface GroupService {
	
	public int selectGroupCnt(GroupVO groupVO) throws Exception;
	List<GroupVO> selectGroupList() throws Exception;
	List<GroupVO> selectGroupList(GroupVO groupVO) throws Exception;
	List<GroupVO> selectGroupListAll(GroupVO groupVO) throws Exception;
	List<GroupMemberVO> selectGroupMemberList(UserVO userVO) throws Exception;
	List<UserVO> selectGroupUserList(int grpId) throws Exception;
	public int selectUserListCnt(UserVO userVO) throws Exception;
	List<HashMap<String, Object>> selectUserList(UserVO userVO) throws Exception;
	List<GroupVO> modifyDateFormat(List<GroupVO> gvList) throws Exception;
	int selectGroupOne(GroupVO groupVO) throws Exception;
	int insertGroup(GroupVO groupVO) throws Exception;
	int insertGroupMember(GroupMemberVO groupMemberVO) throws Exception;
	void updateGroup(String[] userIdArr, int grpId, String ssoId) throws Exception;
	int insertAllGroupMember(GroupMemberVO groupMemberVO) throws Exception;
	int deleteGroup(GroupVO groupVO) throws Exception;
	int updateGroup(int grpId, String ssoId, String grpNm) throws Exception;
	GroupVO selectGroupName(int grpId) throws Exception;
}
