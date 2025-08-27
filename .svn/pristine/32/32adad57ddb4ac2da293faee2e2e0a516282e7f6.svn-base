/**
 * @Since 2017-07-06 오전 10:20:14 Copyright © Saltlux, Inc. All Rights Reserved.
 */
package woori.userslog.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import woori.userslog.service.DayAccessCounts;
import woori.userslog.service.DayAccessRequestDTO;
import woori.userslog.service.DayAccessData;
import woori.userslog.service.DayAccessResponseDTO;
import woori.userslog.service.UsersLogService;
import woori.userslog.service.UsersLogServiceVO;
import woori.userslog.service.DTO.IntervalRequestDTO;
import woori.userslog.service.DTO.IntervalResponseDTO;


@Service("usersLogService")
public class UsersLogServiceImpl implements UsersLogService
{
	private static final Logger logger = LoggerFactory.getLogger(UsersLogServiceImpl.class);

	@Autowired
	@Resource(name="usersLogMapper")
	private UsersLogMapper usersLogMapper;

	@Override
	public String findDayAccessLog(DayAccessRequestDTO dayAccessRequestDto) throws JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		
		DayAccessCounts dayAccessCounts = usersLogMapper.selectDayAccessCounts(dayAccessRequestDto);
		List<DayAccessData> dayAccessData = usersLogMapper.selectDayAccessData(dayAccessRequestDto);
		DayAccessResponseDTO dayAccessResponseDTO = new DayAccessResponseDTO(dayAccessCounts, dayAccessData);
		// DayAccessVO -> JSON String
		return objectMapper.writeValueAsString(dayAccessResponseDTO);
	}
	
	@Override
	public String findIntervalLog(IntervalRequestDTO intervalRequestDTO) throws JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		
		List<IntervalResponseDTO> intervalRequestDTOList = usersLogMapper.selectIntervalCounts(intervalRequestDTO);
		return objectMapper.writeValueAsString(intervalRequestDTOList);
	}
	
	@Override
	public int insertUsersLog(UsersLogServiceVO logVO) {
		int result = 0;
		try{
			result = usersLogMapper.insertUsersLog(logVO);
			
		} catch (Exception e){
			result = -1;
			logger.error(e.getMessage(), e);
		}

		return result;
	}

	@Override
	public int insertUsersLogNew(UsersLogServiceVO logVO) {
		int result = 0;
		try{
			result = usersLogMapper.insertUsersLogNew(logVO);
			
		} catch (Exception e){
			result = -1;
			logger.error(e.getMessage(), e);
		}

		return result;
	}
	
}