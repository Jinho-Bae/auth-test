/**
 * @Since 2017-07-05 오후 9:35:20 Copyright © Saltlux, Inc. All Rights Reserved.
 */
package woori.userslog.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.userslog.service.DayAccessCounts;
import woori.userslog.service.DayAccessRequestDTO;
import woori.userslog.service.DayAccessData;
import woori.userslog.service.UsersLogServiceVO;
import woori.userslog.service.DTO.IntervalRequestDTO;
import woori.userslog.service.DTO.IntervalResponseDTO;

@Repository
public class UsersLogMapper{
	
	@Autowired
	@Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSession;
	
	public DayAccessCounts selectDayAccessCounts(DayAccessRequestDTO dayAccessRequestDTO) {
		return sqlSession.selectOne("UsersLogMapper.selectDayAccessCounts", dayAccessRequestDTO);
	}
	
	public List<DayAccessData> selectDayAccessData(DayAccessRequestDTO dayAccessRequestDTO) {
		return sqlSession.selectList("UsersLogMapper.selectDayAccessData", dayAccessRequestDTO);
	}
	
	public List<IntervalResponseDTO> selectIntervalCounts(IntervalRequestDTO intervalRequestDTO) {
		return sqlSession.selectList("UsersLogMapper.selectIntervalCounts", intervalRequestDTO);
	}
	
    public int insertUsersLog(UsersLogServiceVO logVO) {
        return sqlSession.insert("UsersLogMapper.insertUsersLog", logVO);
    }
    
    public int insertUsersLogNew(UsersLogServiceVO logVO) {
        return sqlSession.insert("UsersLogMapper.insertUsersLogNew", logVO);
    }

}