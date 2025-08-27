package woori.itgauth.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import woori.com.util.PropertiesUtil;

public class AuthAPITest {
	
    private static final String APP_CD = "wpbdalertuser";
    private static final String PERIOD = "12";
    
	public String AuthAPIWithSpring() {
        // 통합 권한 URL property
        Properties prop = PropertiesUtil.getProperties();
        String authmgrUrl = prop.getProperty("authmgr.url");
        // 위 property 사용하지 않을 경우, 아래 URL로 지정
        // authmgrUrl = http://10.232.151.62:8180           (개발)
        // authmgrUrl = https://biginsight.woorifg.com:8180 (운영)
          
        // 0. 변수 선언
        RestTemplate restTemplate = new RestTemplate();
          
        String url = authmgrUrl + "/api/menu-auth";
        String params = "app=" + APP_CD + "&period=" + PERIOD;
        String responseString = "";
        JSONParser parser = new JSONParser();
        JSONObject jsonObj;
        MultiValueMap<String, String> map;
        ResponseEntity<String> responseEntity;
          
        // 1-1. GET 요청 (사번 조회 / 신규, 부서 이동, 장기 미접속)
        responseString = restTemplate.getForObject(url, String.class);
  
        try {
            // 1-2. 조회한 사번 string을 JSON 객체로 파싱
            jsonObj = (JSONObject) parser.parse(responseString);
              
            // 2. POST 요청 (신규 권한 INSERT)
            String newEmployees = (String) jsonObj.get("newEmployees");             // 신규 인원 사번 string
 
            map = new LinkedMultiValueMap<String, String>();
            map.add("ids", newEmployees);
            map.add("app", APP_CD);
            responseString = restTemplate.postForObject(url, map, String.class);     // 신규 인원에 대해 권한 INSERT 요청 (method = POST)
  
            // 3. DELETE 요청
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<MultiValueMap<String, String>> entity;
  
            // 3-1. DELETE 요청 (부서 이동 인원 권한 DELETE)
            String deptMovedEmployees = (String) jsonObj.get("deptMovedEmployees"); // 부서 이동 인원 사번
            map = new LinkedMultiValueMap<String, String>();
            map.add("ids", deptMovedEmployees);
            map.add("app", APP_CD);
            entity = new HttpEntity<MultiValueMap<String,String>>(map, headers);
 
            responseEntity = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);
            responseString = responseEntity.getBody();
  
            // 3-2. DELETE 요청 (장기 미접속 인원 권한 DELETE)
            String notLoggedinEmployees = (String) jsonObj.get("notLoggedinEmployees");
            map = new LinkedMultiValueMap<String, String>();
            map.add("ids", notLoggedinEmployees);
            map.add("app", APP_CD);
            entity = new HttpEntity<MultiValueMap<String,String>>(map, headers);
            
            responseEntity = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);
            responseString = responseEntity.getBody();
              
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return responseString;
	}
	private static final String GET = "GET";
	private static final String POST = "POST";
	private static final String DELETE = "DELETE";
	
	public String AuthAPIWithoutSpring() {

		// 통합 권한 URL property
		Properties prop = PropertiesUtil.getProperties();
		String authmgrUrl = prop.getProperty("authmgr.url") + "/api/menu-auth";
		// properties를 활용하지 않는 환경이면, 아래와 같이 URL을 활용
//		final String authmgrUrl = "http://10.232.151.62:8180";
//		final String authmgrUrl = "https://biginsight.woorifg.com:8180";
		
		// 0. 변수 선언
		String params = "app=" + APP_CD + "&period=" + PERIOD;
		String tempParams = "";
		String resultCode = "";
		JSONObject jsonObj = null;
		
		// 1-1. GET 요청 (사번 조회 / 신규, 부서 이동, 장기 미접속)
		jsonObj = httpUrlConnection(GET, authmgrUrl, params);
		
		// 1-2. 요청 결과
		resultCode = (String) jsonObj.get("code");										// SUC1(completely success), FAIL(nothing succeeded)
		String newEmployees = (String) jsonObj.get("newEmployees");             		// 신규 인원 사번
		String deptMovedEmployees = (String) jsonObj.get("deptMovedEmployees"); 		// 부서 이동 인원 사번
		String notLoggedinEmployees = (String) jsonObj.get("notLoggedinEmployees");		// 장기 미접속 인원 사번
		
		// 2-1. POST 요청 (신규 권한 INSERT)
		tempParams = params + "&ids=" + newEmployees;
		jsonObj = httpUrlConnection(POST, authmgrUrl, tempParams);
		
		// 2-2. 요청 결과
		resultCode = (String) jsonObj.get("code");										// SUC1(completely success), FAIL(nothing succeeded)
		
		// 3-1. DELETE 요청 (부서 이동 인원 권한 DELETE)
		tempParams = "";
		tempParams = params + "&ids=" + deptMovedEmployees;
		jsonObj = httpUrlConnection(DELETE, authmgrUrl, tempParams);
		
		// 3-2. 요청 결과
		resultCode = (String) jsonObj.get("code");										// SUC1(completely success), SUC2(partially success), FAIL(nothing succeeded)
		
		// 4-1. DELETE 요청 (부서 이동 인원 권한 DELETE)
		tempParams = "";
		tempParams = params + "&ids=" + notLoggedinEmployees;
		jsonObj = httpUrlConnection(DELETE, authmgrUrl, tempParams);
		
		// 4-2. 요청 결과
		resultCode = (String) jsonObj.get("code");										// SUC1(completely success), SUC2(partially success), FAIL(nothing succeeded)
		return jsonObj.toString();

	}
	public JSONObject httpUrlConnection(String httpMethod, String stringUrl, String params) {
		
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
			
			jsonObj = (JSONObject) parser.parse(responseString);
		} catch (ParseException e) {
			
		} finally {
			try {
				if (br != null) br.close();
			} catch (Exception e) {
				
			}
			br = null;
			try {
				if (conn != null) conn.disconnect();
			} catch (Exception e) {
				
			}
			conn = null;
			
			return jsonObj;
		}
	}
}
