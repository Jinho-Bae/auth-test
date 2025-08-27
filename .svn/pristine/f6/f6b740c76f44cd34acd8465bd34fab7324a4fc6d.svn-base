package woori.itggroup.service.impl;

import java.security.acl.Group;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import woori.itggroup.service.GroupMemberVO;
import woori.itggroup.service.GroupService;
import woori.itggroup.service.GroupVO;
import woori.itguser.service.UserVO;


@Service("groupService")
@Transactional(rollbackFor = {Exception.class})
public class GroupServiceImpl implements GroupService {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(GroupServiceImpl.class);
	
	@Resource(name="groupMapper")
	private GroupMapper groupMapper;

	@Override
	public int selectGroupCnt(GroupVO groupVO) throws Exception {
		return groupMapper.selectGroupCnt(groupVO);
	}	
	
	@Override
	public List<GroupVO> selectGroupList() throws Exception {
		List<GroupVO> list = groupMapper.selectGroupList();
		return modifyDateFormat(list);
	}
	
	@Override
	public List<GroupVO> selectGroupListAll(GroupVO groupVO) throws Exception {
		List<GroupVO> list = groupMapper.selectGroupListAll(groupVO);
		return modifyDateFormat(list);
	}	

	@Override
	public List<GroupVO> selectGroupList(GroupVO groupVO) throws Exception {
		List<GroupVO> list = groupMapper.selectGroupList(groupVO);
		
		return modifyDateFormat(list);
	}
	
	@Override
	public List<GroupMemberVO> selectGroupMemberList(UserVO userVO) throws Exception {
		return groupMapper.selectGroupMemberList(userVO);
	}

	// grpId에 해당하는 userList를 가져오는 곳인데, 이 service level에서 update에서 일어나는 걸 한꺼번에 담으면 어떨까?
	@Override
	public List<UserVO> selectGroupUserList(int grpId) throws Exception {
		return groupMapper.selectGroupUserList(grpId);
	}

	@Override
	public int selectUserListCnt(UserVO userVO) throws Exception {
		return groupMapper.selectUserListCnt(userVO);
	}	
	
	@Override
	public List<HashMap<String, Object>> selectUserList(UserVO userVO) throws Exception {
		return groupMapper.selectUserList(userVO);
	}
	// date format 변경 (yyyy-MM-dd HH:mm:ss) 위치가 여기에 맞는지? (Util package로 뺴야할 수도)
	@Override
	public List<GroupVO> modifyDateFormat(List<GroupVO> gvList) throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
				
		for (GroupVO gv : gvList) {
			if (gv.getFstRegDtm() == null || gv.getLstChgDtm() == null) {
				continue;
			}
			LOGGER.debug("FST_REG_DTM before parsing : " + gv.getFstRegDtm());
			LOGGER.debug("LST_CHG_DTM before parsing : " + gv.getLstChgDtm());
			Date date1 = sdf.parse(gv.getFstRegDtm());
			Date date2 = sdf.parse(gv.getLstChgDtm());
			String regDate = sdf2.format(date1);
			String chgDate = sdf2.format(date2);
			LOGGER.debug("FST_REG_DTM after parsing : " + regDate);
			LOGGER.debug("LST_CHG_DTM after parsing : " + chgDate);
			gv.setFstRegDtm(regDate);
			gv.setLstChgDtm(chgDate);
		}
		return gvList;
	}

	@Override
	public int selectGroupOne(GroupVO groupVO) throws Exception {
		return groupMapper.selectGroupOne(groupVO);
	}

	@Override
	public int insertGroup(GroupVO groupVO) throws Exception {
		// insert할 grpId DB에서 가져오기
		 groupVO.setGrpId(groupMapper.getMaxGrpId());
		return groupMapper.insertGroup(groupVO);
	}

	@Override
	public int insertGroupMember(GroupMemberVO groupMemberVO) throws Exception {
		return groupMapper.insertGroupMember(groupMemberVO);
	}

	@Override
	public int insertAllGroupMember(GroupMemberVO groupMemberVO) throws Exception {
		return groupMapper.insertAllGroupMember(groupMemberVO);
	}

	@Override
	public void updateGroup(String[] userIdArr, int grpId, String ssoId) throws Exception {
		// 삭제
		GroupVO groupVO = new GroupVO();
		groupVO.setGrpId(grpId);
		groupMapper.deleteGroupMember(groupVO);
		// 생성
		if (userIdArr != null) {
			List<GroupMemberVO> groupMemberList = new ArrayList<GroupMemberVO>();
			GroupMemberVO tmpGroupMemberVO = null;
			for (int i = 0; i < userIdArr.length; i++) {
				tmpGroupMemberVO = new GroupMemberVO();
				tmpGroupMemberVO.setUserId(userIdArr[i]);
				tmpGroupMemberVO.setGrpId(grpId);
				tmpGroupMemberVO.setFstRegId(ssoId);
				groupMemberList.add(tmpGroupMemberVO);
			}
			GroupMemberVO groupMemberVO = new GroupMemberVO();
			groupMemberVO.setGroupMemberList(groupMemberList);
			// group update
			groupVO.setLstChgId(ssoId);
			groupMapper.updateGroup(groupVO);
			groupMapper.insertAllGroupMember(groupMemberVO);
		}
	}

	@Override
	public int deleteGroup(GroupVO groupVO) throws Exception {
		return groupMapper.deleteGroup(groupVO);
	}

	@Override
	public GroupVO selectGroupName(int grpId) throws Exception {
		GroupVO groupVO = new GroupVO();
		groupVO.setGrpId(grpId);
		return groupMapper.selectGroupName(groupVO);
	}

	@Override
	public int updateGroup(int grpId, String ssoId, String grpNm) throws Exception {
		GroupVO groupVO = new GroupVO();
		groupVO.setGrpId(grpId);
		groupVO.setLstChgId(ssoId);
		groupVO.setGrpNm(grpNm);
		return groupMapper.updateGroup(groupVO);
	}

}
