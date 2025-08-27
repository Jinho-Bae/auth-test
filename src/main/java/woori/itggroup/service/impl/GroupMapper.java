package woori.itggroup.service.impl;

import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.itggroup.service.GroupMemberVO;
import woori.itggroup.service.GroupVO;
import woori.itguser.service.UserVO;

@Repository
public class GroupMapper {
	
	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;
	
	public int selectGroupCnt(GroupVO groupVO) throws Exception {
		return sqlSessionBdsauth.selectOne("GroupMapper.selectGroupCnt", groupVO);
	}	
	
	List<GroupVO> selectGroupList() throws Exception {
		List<GroupVO> result = sqlSessionBdsauth.selectList("GroupMapper.selectGroupList");
		return result;
	}
	
	List<GroupVO> selectGroupList(GroupVO groupVO) throws Exception {
		List<GroupVO> result = sqlSessionBdsauth.selectList("GroupMapper.selectGroupList", groupVO);
		return result;
	}
	
	List<GroupVO> selectGroupListAll(GroupVO groupVO) throws Exception {
		List<GroupVO> result = sqlSessionBdsauth.selectList("GroupMapper.selectGroupListAll", groupVO);
		return result;
	}	
	
	List<GroupMemberVO> selectGroupMemberList(UserVO userVO) throws Exception {
		List<GroupMemberVO> result = sqlSessionBdsauth.selectList("GroupMapper.selectGroupMemberList", userVO);
		return result;
	}
	
	List<UserVO> selectGroupUserList(int grpId) throws Exception {
		List<UserVO> result = sqlSessionBdsauth.selectList("GroupMapper.selectGroupUserList", grpId);
		return result;
	}
	
	public int selectUserListCnt(UserVO userVO) throws Exception {
		return sqlSessionBdsauth.selectOne("GroupMapper.selectUserListCnt", userVO);
	}
	
	List<HashMap<String, Object>> selectUserList(UserVO userVO) throws Exception {
		List<HashMap<String, Object>> result = sqlSessionBdsauth.selectList("GroupMapper.selectUserList", userVO);
		return result;
	}
	
	int selectGroupOne(GroupVO groupVO) throws Exception {
		int result = sqlSessionBdsauth.selectOne("GroupMapper.selectGroupOne", groupVO);
		return result;
	}
	
	GroupVO selectGroupName(GroupVO groupVO) throws Exception {
		return sqlSessionBdsauth.selectOne("GroupMapper.selectGroupName", groupVO);
	}
	
	int insertGroup(GroupVO groupVO) throws Exception {
		return sqlSessionBdsauth.insert("GroupMapper.insertGroup", groupVO);
	}
	
	int insertGroupMember(GroupMemberVO groupMemberVO) throws Exception {
		return sqlSessionBdsauth.insert("GroupMapper.insertGroupMember", groupMemberVO);
	}

	int insertAllGroupMember(GroupMemberVO groupMemberVO) throws Exception {
		return sqlSessionBdsauth.insert("GroupMapper.insertAllGroupMember", groupMemberVO);
	}
	
	int deleteGroupMember(GroupVO groupVO) throws Exception {
		return sqlSessionBdsauth.delete("GroupMapper.deleteGroupMember", groupVO);
	}
	
	int deleteGroup(GroupVO groupVO) throws Exception {
		return sqlSessionBdsauth.delete("GroupMapper.deleteGroup", groupVO);
	}
	
	int updateGroup(GroupVO groupVO) throws Exception {
		return sqlSessionBdsauth.update("GroupMapper.updateGroup", groupVO);
	}
	
	int getMaxGrpId() throws Exception {
		return sqlSessionBdsauth.selectOne("GroupMapper.getMaxGrpId");
	}
	
}
