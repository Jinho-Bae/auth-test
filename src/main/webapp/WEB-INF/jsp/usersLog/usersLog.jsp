<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/itg_head.jsp" %>
	
<script src="/js/usersLog/userslog.js"></script>
	
	<link rel="stylesheet" type="text/css" href="/css/style_issuealert.css">
	<link rel="stylesheet" type="text/css" href="/css/common.css">
	<link rel="stylesheet" type="text/css" href="/css/bootstrap.min.css">
	<link rel="stylesheet" type="text/css" href="/css/bootstrap-select.css">
	<link rel="stylesheet" type="text/css" href="/css/style.css">
	<link rel="stylesheet" type="text/css" href="/css/daterangepicker.css">
	<link rel="stylesheet" type="text/css" href="/css/ti_common.css">
</head>
<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>
	
<div class="wrd_content">
	<div class="iss_widget_container" style="height:120px;" >
		<label for="date">Date (YYYYMMDD) : </label>
		<input type="text" id="date" value="20241104" placeholder="20250101" required pattern="\d{8}">
		<br><br>
		
		<label for="appCd">App Code : </label>
		<select id="appCd" required>
			<option value="app_rvw">앱 리뷰 모니터링</option>
			<option value="wpbdtotinfo" selected>Total Inform</option>
			<option value="rltm_mntg">실시간 모니터링</option>
			<option value="extr_ta">외부 텍스트 분석</option>
			<option value="ai_mdl_anls">AI 모델 분석</option>
			<option value="wpbdalertuser">Issue Alert 사용자</option>
			<option value="frg_fi_news">관심뉴스 수집/분석</option>
			<option value="wonmapsy">WON맵시(Mapsy)</option>
		</select>
	</div>
	
	<div class="iss_widget_container" style="height:120px;" >
		<div>
			<label for="interval">시간 간격 : </label>
			<select id="interval" required>
				<option value="1">1분</option>
				<option value="5">5분</option>
				<option value="30">30분</option>
				<option value="60">60분</option>
			</select>
		</div>
		<a href="javascript:void(0)" id="updateBtn" class="icoBtn wd120 bor_green float-right" style="margin-right: 20px;">
			<span class="green" style="padding: 0px">SEARCH</span>
		</a>
	</div>
	
	<div class="iss_widget_container" style="height:420px;" >
		<div class="iss_titBox">
			<span class="widgetTit" id="con_widget01tit">접속건수
			</span>
<!-- 			<button id="fetch">데이터 가져오기</button> -->
		</div>
		<div class="iss_box">
			<div class="iss_widgetBox iss_wd50" style="padding:0;">
				<div class="iss_widget totwidget" id="con_widget01">
					<table>
						<colgroup>
							<col width="33%">
							<col width="33%">
							<col width="33%">
						</colgroup>
						<tbody>
							<tr>
								<td class="iss_borR">
									<span class="tit">최근1일</span>
									<span class ="totconwidget01" id="con_widget01_1"></span>
									<span class="cnt">건</span>
									<span class="smTxt">이전대비<span class ="totconwidget02" id="con_widget01_2"></span></span>
								</td>
								<td class="iss_borR">
									<span class="tit">최근1개월</span>
									<span class ="totconwidget01" id="con_widget01_3"></span>
									<span class="cnt">건</span>
									<span class="smTxt">이전대비<span class ="totconwidget02" id="con_widget01_4"></span></span>
								</td>
								<td>
									<span class="tit">총누적</span>
									<span class = "totconwidget01" id="con_widget01_5"></span>
									<span class="cnt">건</span>
								</td>
							</tr>
						</tbody>	
					</table>  
				</div>
				<div class="iss_widget" id="con_widget02"></div>
			</div>
		</div>
	</div>
		
	<div class="iss_widget_container" style="height:420px;" >
		
		<div class="iss_titBox">
			<span class="widgetTit" id="con_widget01tit">활동 시간대 분포
				<a href="javascript:void(0)" id="updateIntervalBtn" class="icoBtn wd120 bor_green float-right"><span class="green" style="padding: 0px">SEARCH</span></a>
			</span>
		</div>
		<div class="iss_box">
			<div class="iss_widgetBox iss_wd50" style="padding:0;">
				<div class="iss_widget totwidget" id="con_widget03"></div>
			</div>
		</div>
	</div>
</div>
<c:import url="../itg_bottom.jsp"/>
</body>
</html>