package woori.itgusersync.service.impl;

import javax.annotation.Resource;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import woori.com.util.StringUtil;
import woori.itgusersync.service.UserSyncService;

@Service("userSyncService")
@Transactional(rollbackFor = {Exception.class})
public class UserSyncServiceImpl implements UserSyncService {

	private static Logger logger = LoggerFactory.getLogger(UserSyncServiceImpl.class);
	
	@Resource(name="userSyncMapper")
	private UserSyncMapper userSyncMapper;	
	
	@Override
	public String userSync() {
		JSONObject obj = new JSONObject();
		try {
			int fromUserTotalCnt = userSyncMapper.selectFromUserTotalCnt();
			obj.put("fromUserTotalCnt", fromUserTotalCnt);
			logger.info("\t\t\t#fromUserTotalCnt = " + fromUserTotalCnt);
			
			int toUserTotalCnt = userSyncMapper.selectToUserTotalCnt();
			obj.put("toUserTotalCnt", toUserTotalCnt);
			logger.info("\t\t\t#toUserTotalCnt = " + toUserTotalCnt);
			
			//신규로 들어올 사람들 카운트
			//int newUserTotalCnt = userSyncMapper.selectNewUserTotalCnt();
			//logger.info("\t\t\t#newUserTotalCnt = " + newUserTotalCnt);
			//신규로 들어올 사람들에 대해 기본권한 부여 (★아래 mergeToUser하기 전에 권한먼저 부여해야 한다. mergeToUser를 하게 되면 newUser들 조건에서 사라진다.)
			//userSyncMapper.insertDefaultAuthForNewUser();		
			
			int mergeCnt = userSyncMapper.mergeToUser();
			logger.info("\t\t\t#mergeCnt = " + mergeCnt);
			
			//아래 delete로 삭제하는 경우엔, ITG_MENU_AUTH데이터가 자동으로 삭제가 되니,
			//삭제전 시점에 해당유저의 ITG_MENU_AUTH 데이터를 ITG_MENU_AUTH_HST select/insert 처리를 해야한다.
			int hstCnt = userSyncMapper.insertMenuAuthHstBeforeDelete();
			logger.info("\t\t\t#hstCnt = " + hstCnt);
			
			int deleteCnt = userSyncMapper.deleteToUser();
			//logger.info("#deleteCnt = " + deleteCnt);	DECLARE 선언후 여러개의 DELETE쿼리를 날려서 리턴값이 -1로 떨어진다. 무의미해서 주석처리함.
			
			int toUserTotalCntAfterMerge = userSyncMapper.selectToUserTotalCnt();
			obj.put("toUserTotalCntAfterMerge", toUserTotalCntAfterMerge);
			logger.info("\t\t\t#toUserTotalCntAfterMerge = " + toUserTotalCntAfterMerge);
			
			obj.put("RESULT", "OK");
		} catch (Exception e) {
			obj.put("RESULT", "ERROR");
			obj.put("MESSAGE", e.toString());
			logger.error("#userSyncService.userSync() Exception : ", e);
		}
		return StringUtil.filterXSS(obj.toString());
	}

}
