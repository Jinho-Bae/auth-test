package woori.itgaudit.repository;

import java.util.Collection;
import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.itgaudit.dto.AuthRecordCondition;
import woori.itgaudit.dto.AuthRecordResponse;

@Repository
public class AuthRecordMapper {

	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;
	
	public List<AuthRecordResponse> selectAuthRecord(AuthRecordCondition authRecordCondition) {
		
		return sqlSessionBdsauth.selectList("AuthRecordMapper.selectAuthRecord", authRecordCondition);
	}

	public int selectAuthRecordCount(AuthRecordCondition authRecordCondition) {
		
		return sqlSessionBdsauth.selectOne("AuthRecordMapper.selectAuthRecordCount", authRecordCondition);
	}

	public List<AuthRecordResponse> selectAuthRecordExcelList(AuthRecordCondition authRecordCondition) {
		
		return sqlSessionBdsauth.selectList("AuthRecordMapper.selectAuthRecordExcelList", authRecordCondition);
	}
	
}
