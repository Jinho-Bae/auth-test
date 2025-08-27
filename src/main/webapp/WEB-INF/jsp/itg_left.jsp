<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%><%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
	String currentUri = request.getAttribute("javax.servlet.forward.request_uri").toString();
	String sessionUserType = session.getAttribute("userType") == null ? "" : (session.getAttribute("userType") instanceof String ? (String)session.getAttribute("userType") : "");
%>

	<script type="text/javascript">
	$(window).ready(function(){
		//left메뉴이동
		var path = window.location.pathname.split(';')[0];
		
		if ( path == "/audit/auth-mart" || path == "/audit/auth-record")
		{
			$('#left05').addClass('on');
			
		}
	});
	</script>

<div class="left_menu">
    <ul>
    
<c:forEach var="mgrMenuAuth" items="${mgrMenuAuthListArray}" varStatus="status">
<% if ("SS".equals(sessionUserType)) { %>
	<c:if test="${mgrMenuAuth.APP_CD eq 'itg_authmgr' and mgrMenuAuth.MENU_DEPTH eq '1' and mgrMenuAuth.MENU_CD eq '001_000_000_000_000' and mgrMenuAuth.AUTH_LV ge '1'}">
		<li class="aihub<% if (currentUri.indexOf("/user/mgrList.do") > -1) { %> on<% } %>"><a href="/user/mgrList.do">관리자관리</a></li>	
	</c:if>
<% } %>	
	<c:if test="${mgrMenuAuth.APP_CD eq 'itg_authmgr' and mgrMenuAuth.MENU_DEPTH eq '1' and mgrMenuAuth.MENU_CD eq '002_000_000_000_000' and mgrMenuAuth.AUTH_LV ge '1'}">
		<li<% if (currentUri.indexOf("/user/userList.do") > -1) { %> class="on"<% } %> id="left01"><a href="/user/userList.do">사용자관리</a></li>
	</c:if>
<% if ("SS".equals(sessionUserType)) { %>	
	<c:if test="${mgrMenuAuth.APP_CD eq 'itg_authmgr' and mgrMenuAuth.MENU_DEPTH eq '1' and mgrMenuAuth.MENU_CD eq '004_000_000_000_000' and mgrMenuAuth.AUTH_LV ge '1'}">
		<li<% if (currentUri.indexOf("/menu/menuList.do") > -1) { %> class="on"<% } %> id="left03"><a href="/menu/menuList.do">메뉴관리</a></li>
	</c:if>
<% } %>		
	<c:if test="${mgrMenuAuth.APP_CD eq 'itg_authmgr' and mgrMenuAuth.MENU_DEPTH eq '1' and mgrMenuAuth.MENU_CD eq '005_000_000_000_000' and mgrMenuAuth.AUTH_LV ge '1'}">
		<li<% if (currentUri.indexOf("/auth/authMulti.do") > -1) { %> class="on"<% } %> id="left01"><a href="/auth/authMulti.do">권한일괄부여</a></li>
	</c:if>
	<c:if test="${mgrMenuAuth.APP_CD eq 'itg_authmgr' and mgrMenuAuth.MENU_DEPTH eq '1' and mgrMenuAuth.MENU_CD eq '006_000_000_000_000' and mgrMenuAuth.AUTH_LV ge '1'}">
		<li<% if (currentUri.indexOf("/audit/auth-mart") > -1) { %> class="on"<% } %> id="left05"><a href="/audit/auth-mart">권한관리</a></li>
	</c:if>
</c:forEach>    
		<li<% if (currentUri.indexOf("/accessLog") > -1) { %> class="on"<% } %> id="left06"><a href="/accessLog">API 모니터링</a></li>
    </ul>
</div>
