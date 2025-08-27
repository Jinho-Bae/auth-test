<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c"      uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt"    uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="form"   uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="ko" xml:lang="ko">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=Edge, chrome=1" />
 	<link rel="stylesheet" type="text/css" href="/css/common.css">
	<link rel="stylesheet" type="text/css" href="/css/bootstrap.min.css">
	<link rel="stylesheet" type="text/css" href="/css/bootstrap-select.css">
	<link rel="stylesheet" type="text/css" href="/css/style.css">

	<script type="text/javascript" src="/js/jquery-3.3.1.min.js"></script>
	<script type="text/javascript" src="/js/bootstrap.bundle.min.js"></script>
	<script type="text/javascript" src="/js/bootstrap-select.min.js"></script>
	<script type="text/javascript" src="/js/app.js"></script>
	<script type="text/javascript" src="/js/jquery.form.js" ></script>
	
	<script type="text/javascript">
	
		$(document).ready(function() {
			
			var cd = $("#errCd").val();
			
			if(cd == "DIFF"){
				alert("아이디 혹은 비밀번호를 잘못 입력하셨습니다.");
			}else if(cd == "END"){
				alert("세션이 종료되었습니다.\n다시 로그인 해주시기 바랍니다.");
			}
			
		});
	
		function formChk(){
			
		   	var returnVal = true;
		   	
		   	var loginId = $("input[name=loginId]");
		   	var loginPw = $("input[name=loginPw]");
		   	
		   	if (returnVal) {
			   	loginId.val(function(i) {
					valStr = $(this).val();
					
					if(valStr == '' || valStr == null) {
						alert('행번은 필수입력입니다.');
						returnVal = false;
						//$(this).val('');
						$(this).focus();
					} else {
						/*
						var idChk = /^[0-9]{1,8}$/; 
						
						if (idChk.test(valStr) == false)  {
							alert('행번은 숫자만 입력해주세요.(최대 8자리까지 입력 가능)');
							returnVal = false;
							//$(this).val('');
							$(this).focus();
						}
						*/
					}
					return valStr;
			   	});
		   	}
				
		   	if (returnVal) {
			   	loginPw.val(function(i) {
			   		valStr = $(this).val();
					
					if(valStr == '' || valStr == null) {
						alert('비밀번호는 필수입력입니다.');
						returnVal = false;
						//$(this).val('');
						$(this).focus();
					} else {
						var pwChk = /^(?=.*[a-zA-Z])((?=.*\d)|(?=.*\W)).{8,12}$/; 
						
						if (pwChk.test(valStr) == false)  {
							alert('비밀번호는 영문+숫자+특수기호만 입력 가능합니다.\n(8~12자까지 입력 가능)');
							returnVal = false;
							//$(this).val('');
							$(this).focus();
						}  
						
					}
					return valStr;
			   	});
		   	}
		   	
		   	if(returnVal){
		   		$("#loginId").val(valStr1);
		   		$("#loginPw").val(valStr2);
		   		document.loginFrm.submit();
		   	}else{
		   		$("#loginId").focus();
		   	}
		   	
		   	return returnVal;
		}
				
	
	</script>
	
	<title>Big Insight</title>

</head>
<header>
	<div class="top_menu">
		<a href="#" class="wrd_logo2" title="Big Insight" style="cursor:default;">Big Insight Manager</a>
		<div class="wrd_header2">
		</div>
	</div>
</header>
<body>
	<div class="loginArea">
		<div class="loginBox">
			<form name="loginFrm" method="post" target="_self" action="/index2.jsp" onSubmit="formChk(); return false;">
			<input type="hidden" name="REQ_GBN" value="bigInsight" />
			<input type="hidden" id="errCd" name="errCd" value=""/>
			<div class="loginBoxTop"><img src="/img/login_top.png" alt="login_top.png"></div>
			<ul>
				<li>
					<label>행번</label>
					<input type="text" id="loginId" name="loginId" placeholder="행번을 입력해주세요." maxlength="8" onkeypress="if(event.keyCode==13) {formChk(); return false;}" value="20201060" />
				</li>
				<li>
					<label>비밀번호</label>
					<input type="password" id="loginPw" name="loginPw" placeholder="비밀번호를 입력해주세요." autocomplete="off" onkeypress="if(event.keyCode==13) {formChk(); return false;}" value="welcome1!" />
				</li>
				<li>
					<input type="submit" id="start" name="start" class="login_btn" sytle="cursor:hand;" value="LOGIN"/>
				</li>
			</ul>
			</form>
		</div>
	</div>
</body>
</html>