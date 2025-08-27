package woori.itgusersync.service.impl;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserSyncMapper {

	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;
	
	public int selectFromUserTotalCnt() throws Exception {
		return sqlSessionBdsauth.selectOne("UserSyncMapper.selectFromUserTotalCnt");
	}

	
	public int selectToUserTotalCnt() throws Exception {
		return sqlSessionBdsauth.selectOne("UserSyncMapper.selectToUserTotalCnt");
	}

	
	public int mergeToUser() throws Exception {
		return sqlSessionBdsauth.update("UserSyncMapper.mergeToUser");
	}
	
	
	public int insertMenuAuthHstBeforeDelete() throws Exception {
		return sqlSessionBdsauth.update("UserSyncMapper.insertMenuAuthHstBeforeDelete");
	}	
	
	
	public int deleteToUser() throws Exception {
		return sqlSessionBdsauth.delete("UserSyncMapper.deleteToUser");
	}	
	
	
	
	
	
	public int selectNewUserTotalCnt() throws Exception {
		return sqlSessionBdsauth.selectOne("UserSyncMapper.selectNewUserTotalCnt");
	}	
	
	public int insertDefaultAuthForNewUser() throws Exception {
		return sqlSessionBdsauth.insert("UserSyncMapper.insertDefaultAuthForNewUser");
	}
	
}
