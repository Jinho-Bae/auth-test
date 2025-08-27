package woori.itgaudit.repository;

import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.itgaudit.dto.AuditCondition;
import woori.itgaudit.dto.AuditResponse;

@Repository
public class AuditMapper {

	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;

	public List<AuditResponse> selectAuthMartSubMenu(AuditCondition auditCondition) {
		return sqlSessionBdsauth.selectList("AuditMapper.selectAuthMartSubMenu", auditCondition);
	}

	public List<AuditResponse> selectAuthMartTopMenu(AuditCondition auditCondition) {
		return sqlSessionBdsauth.selectList("AuditMapper.selectAuthMartTopMenu", auditCondition);
	}

	public int selectAuthMartSubMenuCount(AuditCondition auditCondition) {
		return sqlSessionBdsauth.selectOne("AuditMapper.selectAuthMartSubMenuCount", auditCondition);
	}
	
	public int selectAuthMartTopMenuCount(AuditCondition auditCondition) {
		return sqlSessionBdsauth.selectOne("AuditMapper.selectAuthMartTopMenuCount", auditCondition);
	}
	
}
