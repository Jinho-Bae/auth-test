package woori.itguser.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.annotation.Resource;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import woori.itguser.service.UserService;
import woori.itguser.service.UserVO;

@Service("userService")
@Transactional(rollbackFor = {Exception.class})
public class UserServiceImpl implements UserService {

	private static final Logger LOGGER = LogManager.getLogger();
	
	@Resource(name="userMapper")
	private UserMapper userMapper;	

	@Override
	public int selectMgrTotalCnt(UserVO userVO) throws Exception {
		return userMapper.selectMgrTotalCnt(userVO);
	}

	@Override
	public List<HashMap<String, Object>> selectMgrList(UserVO userVO) throws Exception {
		return userMapper.selectMgrList(userVO);
	}
	
	@Override
	public List<HashMap<String, Object>> selectMgrCsv() throws Exception {
		return userMapper.selectMgrCsv();
	}

	public int selectUserTotalCntNew(UserVO userVO) throws Exception {
		return userMapper.selectUserTotalCntNew(userVO);
	}

	@Override
	public List<HashMap<String, Object>> selectUserListNew(UserVO userVO) throws Exception {
		return userMapper.selectUserListNew(userVO);
	}
	
	@Override
	public List<HashMap<String, Object>> selectUserCsv(UserVO userVO) throws Exception {
		return userMapper.selectUserCsv(userVO);
	}		

	@Override
	public HashMap<String, Object> selectUserNew(UserVO userVO) throws Exception {
		return userMapper.selectUserNew(userVO);
	}	
	
	@Override
	public int insertUserNew(UserVO userVO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateUserNew(UserVO userVO) throws Exception {
		return userMapper.updateUserNew(userVO);
	}

	@Override
	public int deleteUserNew(UserVO userVO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int mergeUserNew(UserVO userVO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String selectAppSumNew(UserVO userVO) throws Exception {
		return userMapper.selectAppSumNew(userVO);
	}

}
