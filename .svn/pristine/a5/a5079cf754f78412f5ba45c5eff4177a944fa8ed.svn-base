package woori.com.interceptor;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import woori.itgusersync.service.UserSyncService;

@Component
public class Scheduler {

	private static final Logger LOGGER = LoggerFactory.getLogger(Scheduler.class);

	/** UserSyncService */
	@Resource(name = "userSyncService")
	private UserSyncService userSyncService;	
	
	//매일 오전 6시30분 수행
	//@Scheduled(cron = "0 30 6 * * *")	잠시 수행안하는걸로...
	public void userSync() {
		LOGGER.info("#Scheduler.userSync START");
		try {
			userSyncService.userSync();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			LOGGER.debug(e.getMessage());
		}
		LOGGER.info("#Scheduler.userSync END");
	}	
	
//	/** MessageService */
//	@Resource(name = "messageService")
//	private MessageService messageService;
//
//	private MessageCommWiBeeTalkClientService messageClient = null;
//
//	@PostConstruct
//	public void init() throws IOException {
//		Properties prop = PropertiesUtil.getProperties();
//		String batchIp = prop.getProperty("batchJobIp"); // 배치 실행 서버 IP
//		String wibeeIp = prop.getProperty("wibeeIp"); // 위비톡 IP
//		String wibeePort = prop.getProperty("wibeePort"); // 위비톡 PORT
//		String wibeeId = prop.getProperty("wibeeId"); // 위비톡 ID
//		String wibeePwd = prop.getProperty("wibeePwd"); // 위비톡 PWD
//		InetAddress inetAddress;
//		String localIp = "";
//		try {
//			inetAddress = InetAddress.getLocalHost();
//			localIp = inetAddress.getHostAddress();
//		} catch(Exception e) {
//			LOGGER.error("Exception Occured", e);
//		}
//		// 위비톡 실행
//		if (batchIp.equals(localIp)) {
//			this.messageClient = MessageCommWiBeeTalkClientService.getInstance().initialize(wibeeIp, Integer.parseInt(wibeePort), wibeeId, wibeePwd, "TANDEM V1.0", this);
//		}
//	}
//
//	private void _connWibeeTalk() {
//		this.messageClient.startQueue();
//
//		try {
//			this.messageClient.connect();
//		} catch (IOException ex) {
//			this.messageClient.close();
//
//			LOGGER.error("IOException Occured", ex);
//			throw new RuntimeException(ex);
//		}
//	}
//
//	// MMS 전송 후 결과
//	public void resultSendingMms(String result, String sn) {
//		
//		MessageServiceVO msgVO = new MessageServiceVO();
//		msgVO.setSnNo(sn);
//		if (result.equals("0000")) { // 전송 성공
//			// 위비톡 정상 발송 후 발송 여부 UPDATE sendYn(N:미발송,Y:정상발송,E:발송오류,S:발송요청)
//			msgVO.setSendYn("Y");
//		} else {
//			// 위비톡 정상 발송 후 발송 여부 UPDATE sendYn(N:미발송,Y:정상발송,E:발송오류,S:발송요청)
//			msgVO.setSendYn("E");
//			LOGGER.error("wibee error msg : " + result);
//		}
//		try {
//			messageService.updateWiBee(msgVO);
//		} catch(Exception e) {
//			LOGGER.error("Exception Occured", e);
//		}
//	}
//
//	/**
//	 * 초 분 시 일 월 요일 (1분에 1회) : Alive Check 보내기 요청
//	 *
//	 */
//	@Scheduled(cron = "30 * * * * *")
//	public void sendingAliveCheck() {
//		this.messageClient.sendReqAliveCheck();
//	}
//
//	/**
//	 * 초 분 시 일 월 요일 (1분에 1회 실행) : 접속 체크
//	 *
//	 */
//	@Scheduled(cron = "0 * * * * *")
//	public void checkWibeeTalkConn() {
//		if (this.messageClient.isQueueDone() || false == this.messageClient.isBind()) {
//			// 재접속
//			_connWibeeTalk();
//		}
//		
//	}
//A
//	/**
//	 * 초 분 시 일 월 요일 1분 마다 실행
//	 *
//	 */
//	@Scheduled(cron = "0 0/1 * * * *")
//	public void cronWiBee() {
//
//		Properties prop = PropertiesUtil.getProperties();
//		String batchIp = prop.getProperty("batchJobIp"); // 배치 실행 서버 IP
//		String wibeeCompCd = prop.getProperty("wibeeCompCd"); // 위비톡 계역사 코드
//		String wibeePlaceCd = prop.getProperty("wibeePlaceCd"); // 위비톡 부서 코드
//		String wibeeBizId1 = prop.getProperty("wibeeBizId1"); // 위비톡 비즈1 코드
//		String wibeeBizId2 = prop.getProperty("wibeeBizId2"); // 위비톡 비즈2 코드
//		String wibeecallback = prop.getProperty("wibeecallback"); // 위비톡 콜백 번호
//		String wibeeUserId = prop.getProperty("wibeeUserId"); // 위비톡 발송자 ID
//		String wibeeTemplateCd1 = prop.getProperty("wibeeTemplateCd1"); // 위비톡 템플릿 1
//		String wibeeTemplateCd2 = prop.getProperty("wibeeTemplateCd2"); // 위비톡 템플릿 2
//
//		InetAddress inetAddress;
//		String localIp = "";
//		String sendYn = "S"; // 전송 요청 상태로 변경
//		
//		try {
//			inetAddress = InetAddress.getLocalHost();
//			localIp = inetAddress.getHostAddress();
//			// 위비톡 실행
//			if (batchIp.equals(localIp)) {
//				List<MessageServiceVO> messageList = messageService.selectWiBeeList(); // 전송
//				//message가 있는 경우
//				if(null != messageList && 0 < messageList.size()) {
//					for(MessageServiceVO msgVO : messageList) {
//						String sn = msgVO.getSnNo();
//						String templateCd = msgVO.getTemplateCd();
//						String subject = "";
//						String contents = "";
//						if(wibeeTemplateCd1.equals(templateCd)) {
//							//subject = "[빅데이터 서비스]";
//							//contents = "[빅데이터 서비스]\n" + msgVO.getSendMsg() + " 의 상태를 확인하시기 바랍니다.";
//							subject = prop.getProperty("wibeeMsgSrv1");
//							contents = prop.getProperty("wibeeMsgSrv1") + "\n" + msgVO.getSendMsg() + prop.getProperty("wibeeMsgSrv2");
//						} else if(wibeeTemplateCd2.equals(templateCd)) {
//							//subject = "[빅데이터 ETL]";
//							//contents = "[빅데이터 ETL]\nTASK_ID(" + msgVO.getSendMsg() + ") 를 확인하시기 바랍니다.";
//							subject = prop.getProperty("wibeeMsgEtl1");
//							contents = prop.getProperty("wibeeMsgEtl1") + "\nTASK_ID(" + msgVO.getSendMsg() + ")" + prop.getProperty("wibeeMsgEtl2");
//						}
//						
//						String sendNo = msgVO.getSendNo();
//						//위비톡 발송 처리
//						//String testmsg = "[빅데이터 서비스]\nimpala의 상태를 확인하시기 바랍니다";
//						//this.messageClient.sendMms("BDA20200117143844001", "20201122", "010001", "B1H44", "IUB", "IGB", "01094166131", "15995000", "2001I001", "[빅데이터 서비스]", testmsg);
//						//testmsg = "[빅데이터 ETL]\nTASK_ID(adw_abcd_12345678901234) 를 확인하시기 바랍니다.";
//						//this.messageClient.sendMms("BDA20200117144145001", "20201122", "010001", "B1H44", "IUB", "IGB", "01094166131", "15995000", "2001I002", "[빅데이터 ETL]", testmsg);
//
//						this.messageClient.sendMms(sn, wibeeUserId, wibeeCompCd, wibeePlaceCd, wibeeBizId1, wibeeBizId2, sendNo, wibeecallback, templateCd, subject, contents);
//						//this.messageClient.sendMms(sn, wibeeUserId, wibeeCompCd, wibeePlaceCd, wibeeBizId1, wibeeBizId2, sendNo, wibeecallback, templateCd, "[빅데이터 서비스]", "테스트 진행중입니다.");
//						
//						msgVO.setSendYn(sendYn);
//						messageService.updateWiBee(msgVO);
//					}
//				}
//			}
//		} catch (Exception e) {
//			LOGGER.error("Exception Occured", e);
//		}
//	}


	

}
