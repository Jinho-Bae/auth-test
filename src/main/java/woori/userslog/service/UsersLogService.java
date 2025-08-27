/**
 * @Since 2017-07-06 오전 10:19:08 Copyright © Saltlux, Inc. All Rights Reserved.
 */
package woori.userslog.service;

import com.fasterxml.jackson.core.JsonProcessingException;

import woori.userslog.service.DTO.IntervalRequestDTO;

/**
 * 로그 기록 관련 서비스.
 * 
 * @author saltlux
 */
public interface UsersLogService {
	
	/**
	 * 사용자 접근[접속] 로그 조회
	 * @throws JsonProcessingException 
	 */
	String findDayAccessLog(DayAccessRequestDTO dayAccessDto) throws JsonProcessingException;
	
	String findIntervalLog(IntervalRequestDTO intervalRequestDTO) throws JsonProcessingException;
	/**
	 * 로그 기록
	 * 
	 * @param parameters
	 * @throws Exception
	 */
	int insertUsersLog(UsersLogServiceVO logVO);
	
	int insertUsersLogNew(UsersLogServiceVO logVO);

}