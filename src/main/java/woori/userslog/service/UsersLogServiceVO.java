/**
 * @Since 2017-06-23 오후 4:46:36 Copyright © Saltlux, Inc. All Rights Reserved.
 */
package woori.userslog.service;

import java.io.Serializable;

public class UsersLogServiceVO implements Serializable {

	String userId = "";	// user_id(행번)
	String menuId = "";	// user_name(유저명)
	
	public String getUserId() {
		return userId;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public String getMenuId() {
		return menuId;
	}
	
	public void setMenuId(String menuId) {
		this.menuId = menuId;
	}
	
	
	
	//전상현 추가
	String accessDtm = "";	//접근일시 (YYYYMMDDHH24MISS) 
	String appCd = "";		//App코드
	String menuCd = "";		//Menu코드
	String userIp = "";		//유저IP
	String reqUrl = "";		//요청URL

	public String getAccessDtm() {
		return accessDtm;
	}

	public void setAccessDtm(String accessDtm) {
		this.accessDtm = accessDtm;
	}

	public String getAppCd() {
		return appCd;
	}

	public void setAppCd(String appCd) {
		this.appCd = appCd;
	}

	public String getMenuCd() {
		return menuCd;
	}

	public void setMenuCd(String menuCd) {
		this.menuCd = menuCd;
	}

	public String getUserIp() {
		return userIp;
	}

	public void setUserIp(String userIp) {
		this.userIp = userIp;
	}

	public String getReqUrl() {
		return reqUrl;
	}

	public void setReqUrl(String reqUrl) {
		this.reqUrl = reqUrl;
	}
	
	
	
	
}