<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%><%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.util.Properties" %>
<%@ page import="woori.com.util.CommonUtil" %>
<%@ page import="woori.com.util.PropertiesUtil" %>
<%
	Properties prop = PropertiesUtil.getProperties();
	String bigmainUrl 	= prop.getProperty("bigmain.url");
	String authmgrUrl 	= prop.getProperty("authmgr.url");
	String etlmgrUrl 	= prop.getProperty("etlmgr.url");
	String aimgrUrl 	= prop.getProperty("aimgr.url");
	String alertmgrUrl 	= prop.getProperty("alertmgr.url");
	String anlmgrUrl 	= prop.getProperty("anlmgr.url");

	String findata = "";	
	if(session.getAttribute("FINDATA") instanceof String) {
		findata = (String)session.getAttribute("FINDATA");
	}
	
	String encId = "";	
	if(session.getAttribute("encId") instanceof String) {
		encId = (String)session.getAttribute("encId");
	}

	if(findata != null){
		findata = findata.replaceAll("<", "&lt;");
		findata = findata.replaceAll(">", "&gt;");
		findata = findata.replaceAll("&", "&amp;");
		findata = findata.replaceAll("\"", "&quot;");
		findata = findata.replaceAll("%", "");
	}
%>
<script>
	function getLocation(hrefStr) {
		var match = hrefStr.match(/^(https?\:)\/\/(([^:\/?#]*)(?:\:([0-9]+))?)([\/]{0,1}[^?#]*)(\?[^#]*|)(#.*|)$/);
		return match && {
			href : hrefStr,
			protocol : match[1],
			host : match[2],
			hostname : match[3],
			port : match[4],
			pathname : match[5],
			search : match[6],
			hash : match[7]
		}
	}

	$(document).ready(function() {
		//선택한 링크로 이동
		$(document).on("click", "#itgTopMenu a", function(){
			try {
				var frm = $('#itgTopMenuFrm');
				var url = $(this).attr("href");
				frm.attr('action', url);
				frm.submit();				
			} catch(e) {
				console.log(e);
			} finally {
				return false;	//anchor 기본 이벤트 차단
			}
		});		
		/*
		$(document).on("click", "#itgTopMenu a", function(){
			try {
				var frm = $('#itgTopMenuFrm');
				var href = $(this).attr("href")
				var loc = getLocation($(this).attr("href"));
				var checkUrl = loc.protocol + '//' + loc.host + '/error/error.jsp';
				$.ajax({
					url : checkUrl
					, type : "get"
					, cache : false
					, dataType: "jsonp"
					, crossDomain: true
					, asynchronous: false
					, jsonpCallback: "deadCode"
					, timeout: 2000
					, complete : function (xhr){
						//console.log("xhr.status="+xhr.status);
						if (xhr.status == "200" || xhr.status == "403" || xhr.status == "404" || xhr.status == "500")  {
							frm.attr('action', href);
							frm.submit();
						} else {
							alert("요청하신 페이지를 표시할 수 없습니다")
						}
					}
				});
			} catch(e) {
				console.log(e);
			} finally {
				return false;	//anchor 기본 이벤트 차단
			}
			
		});
		*/
	});
</script>

<header>
	<div class="top_menu" id="itgTopMenu">
		<a href="<%=bigmainUrl%>" class="wrd_logo" title="Big Insight"><img src="/img/wrb_logo.png" title="Big Insight" width="250" height="72"></a>
		<div class="wrd_header">
			<ul class="sub_menu clearfix">
			
<c:set var="gnb1Flag" value="N" />			
<c:set var="gnb2Flag" value="N" />
<c:set var="gnb3Flag" value="N" />
<c:set var="gnb4Flag" value="N" />
<c:set var="gnb5Flag" value="N" />
<c:set var="gnb6Flag" value="N" />
<c:forEach var="mgrMenuAuth" items="${mgrMenuAuthListArray}" varStatus="status">
	<c:if test="${mgrMenuAuth.APP_CD eq 'ope_hadoop_mng' and mgrMenuAuth.MENU_DEPTH eq '0' and mgrMenuAuth.AUTH_LV ge '1'}">
		<c:set var="gnb1Flag" value="Y" />	
	</c:if>
	<c:if test="${mgrMenuAuth.APP_CD eq 'wpbdanl' and mgrMenuAuth.MENU_DEPTH eq '0' and mgrMenuAuth.AUTH_LV ge '1'}">
		<c:set var="gnb2Flag" value="Y" />			
	</c:if>
	<c:if test="${mgrMenuAuth.APP_CD eq 'ilm_potal' and mgrMenuAuth.MENU_DEPTH eq '0' and mgrMenuAuth.AUTH_LV ge '1'}">
		<c:set var="gnb3Flag" value="Y" />			
	</c:if>	
	<c:if test="${mgrMenuAuth.APP_CD eq 'wpbdalertmgr' and mgrMenuAuth.MENU_DEPTH eq '0' and mgrMenuAuth.AUTH_LV ge '1'}">
		<c:set var="gnb4Flag" value="Y" />			
	</c:if>
	<c:if test="${mgrMenuAuth.APP_CD eq 'ai_mgr' and mgrMenuAuth.MENU_DEPTH eq '0' and mgrMenuAuth.AUTH_LV ge '1'}">
		<c:set var="gnb5Flag" value="Y" />			
	</c:if>			
	<c:if test="${mgrMenuAuth.APP_CD eq 'itg_authmgr' and mgrMenuAuth.MENU_DEPTH eq '0' and mgrMenuAuth.AUTH_LV ge '1'}">
		<c:set var="gnb6Flag" value="Y" />			
	</c:if>
</c:forEach>
			<c:if test="${gnb1Flag eq 'Y'}">
				<li><a href="<%=etlmgrUrl%>/loginExec.do?page=hadoopPrd">운영 하둡 관리</a></li>
			</c:if>
			<c:if test="${gnb2Flag eq 'Y'}">
				<li><a href="<%=anlmgrUrl%>/bridge.do">분석 하둡 관리</a></li>
			</c:if>
			<c:if test="${gnb3Flag eq 'Y'}">			  
				<li><a href="<%=etlmgrUrl%>/loginExec.do?page=ilm">ILM 포털</a></li>
			</c:if>
			<c:if test="${gnb4Flag eq 'Y'}">				
				<li><a href="<%=alertmgrUrl%>/bridge.do">Issue Alert 관리</a></li>
			</c:if>
			<c:if test="${gnb5Flag eq 'Y'}">				
				<li><a href="<%=aimgrUrl%>/bridge.do">AI허브 관리</a></li>
			</c:if>
			<c:if test="${gnb6Flag eq 'Y'}">				
				<li class="on"><a href="/user/userList.do">통합 권한 관리</a></li>
			</c:if>	
		
			</ul>
		</div>
	</div>
</header>

<form id="itgTopMenuFrm" name="frmHome" action="https://biginsight.woorifg.com" method="post">
	<input type="hidden" name="FINDATA" value="<%=findata%>">
	<input type="hidden" name="encId" value="<%=encId%>">
</form>
