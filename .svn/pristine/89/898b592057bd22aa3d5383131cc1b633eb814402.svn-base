package woori.itgauth.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import woori.com.util.PropertiesUtil;

public class AuthControllerTest {
	
	private static Logger logger = LoggerFactory.getLogger(AuthController.class);

	private static final String APP_CD = "wpbdalertuser";
	private static final String PERIOD = "12";
	// 조회한 데이터
	@SuppressWarnings({ "unused", "rawtypes", "unchecked" })
	@RequestMapping(value="/test-menu-auth-api", produces = "application/json;charset=utf-8")
	@ResponseBody
	public String testMenuAuthAPI(@RequestParam(required=false) String code) {
		
		// 통합 권한 URL property
		Properties prop = PropertiesUtil.getProperties();
		String authmgrUrl = "http://10.232.151.62:8180";
		// authmgrUrl = http://10.232.151.62:8180
		// authmgrUrl = https://biginsight.woorifg.com:8180
		
		// 0. 변수 선언
		RestTemplate restTemplate = new RestTemplate();
		
		String url = authmgrUrl + "/api/menu-auth";
		String params = "app=" + APP_CD + "&period=" + PERIOD;
		String responseString = "";
		JSONParser parser = new JSONParser();
		JSONObject jsonObj;
		MultiValueMap<String, String> map;
		ResponseEntity<String> responseEntity;
		
		// 1. GET 요청 (사번 조회 / 신규, 부서 이동, 장기 미접속)
		responseString = restTemplate.getForObject(url + "?" + params, String.class);
		logger.debug("responseString : " + responseString);
		
		// code 00 > 부여, 회수 X
		if (code.equals("00")) {
			return responseString;
		}
		try {
			String frontCode = code.substring(0, 1);
			String backCode = code.substring(1, 2);
			
			jsonObj = (JSONObject) parser.parse(responseString);
			
			// test data
			
			StringBuilder sb = new StringBuilder();
			int tempInt = 10000000;
			for (int i = 0; i < 10; i++) {
				if (i < 9) {
					sb.append(tempInt+i).append(",");
				} else {
					sb.append(tempInt+i);
				}
			}
			
			if (frontCode.equals("1")) {
				// 2. POST 요청 (신규 권한 INSERT)
				String newEmployees = (String) jsonObj.get("newEmployees");
				logger.debug("newEmployees" + newEmployees);
				
				map = new LinkedMultiValueMap<String, String>();
				map.add("ids", sb.toString());
				map.add("app", APP_CD);
				
//				url += "&ids=" + newEmployees;
//				url += "&ids=" + sb.toString();
				
				responseString = restTemplate.postForObject(url, map, String.class);
				logger.debug(responseString);
			}
			HttpHeaders headers = new HttpHeaders();
			HttpEntity<MultiValueMap<String, String>> entity;
			if (backCode.equals("1")) {
				// 3-1. DELETE 요청 (부서 이동 인원 권한 DELETE)
				String deptMovedEmployees = (String) jsonObj.get("deptMovedEmployees");
				logger.debug("deptMovedEmployees" + deptMovedEmployees);
				

				map = new LinkedMultiValueMap<String, String>();
				map.add("ids", deptMovedEmployees);
				map.add("app", APP_CD);
				
				entity = new HttpEntity<MultiValueMap<String,String>>(map, headers);
				
				responseEntity = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);
				logger.debug(responseEntity.getBody());
				responseString = responseEntity.getBody();
			} else if (backCode.equals("2")) {
				// 3-2. DELETE 요청 (장기 미접속 인원 권한 DELETE)
				String notLoggedinEmployees = (String) jsonObj.get("notLoggedinEmployees");
				logger.debug("notLoggedinEmployees" + notLoggedinEmployees);
				
//				url += "&ids=" + notLoggedinEmployees;
//				url += "&ids=" + sb.toString();
				map = new LinkedMultiValueMap<String, String>();
				map.add("ids", sb.toString());
				map.add("app", APP_CD);
				map.add("des", "한글 테스트");
				map.add("method", "delete");
				
				entity = new HttpEntity<MultiValueMap<String,String>>(map, headers);
				
				logger.debug("url : " + url);
				logger.debug("sb.toString() : " + sb.toString());
				responseEntity = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
				logger.debug(responseEntity.getBody());
				responseString = responseEntity.getBody();
			}
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
//			try {
//				URL url;
//				url = new URL("");
//				HttpURLConnection con = (HttpURLConnection) url.openConnection();
//				con.setRequestMethod("GET");
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		return responseString;
	}
	
	private static final String GET = "GET";
	private static final String POST = "POST";
	private static final String DELETE = "DELETE";
	
	// 조회한 데이터
	@SuppressWarnings({ "unused", "rawtypes", "unchecked" })
	@RequestMapping(method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE}, value="/test-menu-auth-api-2", produces = "application/json;charset=utf-8")
	@ResponseBody
	public String testMenuAuthAPI2(@RequestParam(required=false) String method
									,@RequestParam(required=false) String ids
									,@RequestParam(required=false) String app
									,@RequestParam(required=false) String menu
									,@RequestParam(required=false) String period) {
		
		// 통합 권한 URL property
		Properties prop = PropertiesUtil.getProperties();
//		String authmgrUrl = prop.getProperty("authmgr.url") + "/api/menu-auth";
		String authmgrUrl = "http://10.232.151.62:8180" + "/api/menu-auth";
//		final String authmgrUrl = "http://10.232.151.62:8180";
//		final String authmgrUrl = "https://biginsight.woorifg.com:8180";
		
		// 0. 변수 선언
		String params = "app=" + app + "&period=" + period;
		String tempParams = "";
		String resultCode = "";
		JSONObject jsonObj = null;
		logger.debug("params : " + params);
//		// 1-1. GET 요청 (사번 조회 / 신규, 부서 이동, 장기 미접속)
//		jsonObj = httpUrlConnection(GET, authmgrUrl, params);
//		logger.debug("responseString : " + jsonObj.toString());
//		
//		// 1-2. 요청 결과
//		resultCode = (String) jsonObj.get("code");										// SUC1(completely success), FAIL(nothing succeeded)
//		String newEmployees = (String) jsonObj.get("newEmployees");             		// 신규 인원 사번
//		String deptMovedEmployees = (String) jsonObj.get("deptMovedEmployees"); 		// 부서 이동 인원 사번
//		String notLoggedinEmployees = (String) jsonObj.get("notLoggedinEmployees");		// 장기 미접속 인원 사번
		
		// test data
		
//		StringBuilder sb = new StringBuilder();
//		int tempInt = 10005000;
//		for (int i = 0; i < 100; i++) {
//			if (i < 99) {
//				sb.append(tempInt+i).append(",");
//			} else {
//				sb.append(tempInt+i);
//			}
//		}
		
		// 2-1. POST 요청 (신규 권한 INSERT)
		if (method.equalsIgnoreCase(POST)) {
			tempParams = params + "&ids=" + ids;
			jsonObj = httpUrlConnection(POST, authmgrUrl, tempParams);
			if (jsonObj != null) {
				logger.debug("responseString : " + jsonObj.toString());
				// 2-2. 요청 결과
				resultCode = (String) jsonObj.get("code");
			}
		}
		
		
//		// 3-1. DELETE 요청 (부서 이동 인원 권한 DELETE)
//		tempParams = "";
//		tempParams = params + "&ids=" + sb.toString();
//		jsonObj = httpUrlConnection(DELETE, authmgrUrl, tempParams);
//		logger.debug("responseString : " + jsonObj.toString());
//		
//		// 3-2. 요청 결과
//		resultCode = (String) jsonObj.get("code");
		
		// 4-1. DELETE 요청 (부서 이동 인원 권한 DELETE)
		if (method.equalsIgnoreCase(DELETE)) {
			tempParams = "";
			tempParams = params + "&ids=" + ids + "&method=delete";
			jsonObj = httpUrlConnection(POST, authmgrUrl, tempParams);
			if (jsonObj != null) {
				logger.debug("responseString : " + jsonObj.toString());
			}
		}
		
//		// 4-2. 요청 결과
//		resultCode = (String) jsonObj.get("code");
		
		return jsonObj.toString();
		
	}
	
	@SuppressWarnings("finally")
	public JSONObject httpUrlConnection(String httpMethod, String stringUrl, String params) {
		logger.debug("httpMethod : " + httpMethod + " stringUrl : " + stringUrl + " params : " + params);
		
		HttpURLConnection conn = null;
		
		URL url = null;
		String responseString = "";
		String jsonData = "";
		JSONParser parser = new JSONParser();
		JSONObject jsonObj = null;
		BufferedReader br = null;
		StringBuffer sb = null;
		
		try {
			if (httpMethod.equalsIgnoreCase(GET)) {
				url = new URL(stringUrl + params);
			} else {
				url = new URL(stringUrl);
			}
			
			conn = (HttpURLConnection) url.openConnection();
			
			conn.setRequestMethod(httpMethod);		// GET, POST, DELETE
			conn.setConnectTimeout(5000);
			conn.setReadTimeout(5000);
			conn.setDoOutput(true);
			
			if (httpMethod.equalsIgnoreCase(POST) || httpMethod.equalsIgnoreCase(DELETE)) {
				conn.getOutputStream().write(params.getBytes("UTF-8"));
				conn.getOutputStream().flush();
			}
			
			br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
			sb = new StringBuffer();
			while ((jsonData = br.readLine()) != null) {
				sb.append(jsonData);
			}
			responseString = sb.toString();
			logger.debug("GET responseString : " + responseString);
			
			jsonObj = (JSONObject) parser.parse(responseString);
		} catch (ParseException e) {
			logger.error("ParseException occuered ! ", e);
		} finally {
			try {
				if (br != null) br.close();
			} catch (Exception e) {
				logger.warn("br.close()", e);
			}
			br = null;
			try {
				if (conn != null) conn.disconnect();
			} catch (Exception e) {
				logger.warn("conn.disconnect()", e);
			}
			conn = null;
			
			return jsonObj;
		}
	}
	

}
