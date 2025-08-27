<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%><%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%@ include file="/WEB-INF/jsp/itg_head.jsp" %>
	<script type="text/javascript">
		function isExistSpecialChar(str) {
			var regExp = /[\{\}\[\]\/?.,;:|\)*~`!^\-+<>@\#$%&\\\=\(\'\"]/gi;
			return (regExp.test(str));
		}
	
		//각 depth별 메뉴가 10개를 초과할 경우, scroll_overset 클래스를 부여해야 한다.
		function scrollOverset() {
			var menuDivArr = $(".app_list").eq(0).find("div.wrd_data_tbl");
			var trLen = 0;
			$.each(menuDivArr, function(index) {
				//console.log("#" + $(this).attr("id") + " : " + $(this).find("tbody.dataList tr").length);
				trLen = $(this).find("tbody.dataList tr").length;
				if (trLen > 10) {
					$(this).find("div.wrd_data_tbl_iiner").addClass("scroll_overset");
				} else {
					$(this).find("div.wrd_data_tbl_iiner").removeClass("scroll_overset");
				}
			});			
		}

		$(document).ready(function() {
			scrollOverset();

			//CSV 다운로드
			$("#csvDownload").click(function(){
				try {
					let frmJsonData = $("#menuSearchFrm").serializeObject();
					let sUrl = "<c:url value='/menu/downloadMenuCsv.do'/>";
				    gfn_csvDownload(sUrl, frmJsonData);
				    return;
				} catch(e) {
					console.log(e);
				} finally {
					return false;	//anchor 기본 이벤트 차단
				}
			});

			//메뉴 신규등록
			$("#menuWrite").click(function(){
				try {
					$(".mask2").fadeIn();
					openPop('layer','addMenuLayer');
				} catch(e) {
					console.log(e);
				} finally {
					return false;	//anchor 기본 이벤트 차단
				}
			});

			//자식메뉴 출력
			$(document).on("click", ".showChildrenMenu", function(){
				try {
					//해당 메뉴depth의 tr들 active remove
					$(this).closest("tbody.dataList").find("tr").removeClass("active");
					//선택한 메뉴의 tr active add
					$(this).closest("tr").addClass("active");

					var appCd = $(this).closest("tr").attr("appCd");
					var menuCd = $(this).closest("tr").attr("menuCd");
					var menuCdPrefix = "";

					var menuDivId = $(this).closest("div.wrd_data_tbl").attr("id");
					var targetMenuDepth = 0;
					var targetDivId = "";
					switch (menuDivId) {
						case 'appGubun' :
							targetMenuDepth = 1;	
							targetDivId = 'menu1depth';
							break;
						case 'menu1depth' :
							targetMenuDepth = 2;	
							targetDivId = 'menu2depth';
							break;
						case 'menu2depth' :
							targetMenuDepth = 3;	
							targetDivId = 'menu3depth';
							break;
						case 'menu3depth' :
							targetMenuDepth = 4;	
							targetDivId = 'menu4depth';
							break;
						case 'menu4depth' :
							targetMenuDepth = 5;	
							targetDivId = 'menu5depth';
							break;
						case 'menu5depth' :
							return false;
							break;
							
					}

					//기존 자식메뉴 출력된거 클리어 (자식뿐 아니라 손주, 증손주,... 모두 클리어)
					for (i=5 ; i>targetMenuDepth-1 ; i--) {
						$("#menu" + i + "depth tbody").eq(1).empty();
					}

					//menuAllTbl에서 자식메뉴를 추출하여 append한다.
					var dataTrObj = $("#menuAllTbl tr");
					$.each(dataTrObj, function(index) {
						//①App구분 : 선택한appCd + targetMenuDepth로 조회
						if (targetMenuDepth == 1) {
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth"))) {
								$("#" + targetDivId + " tbody").eq(1).append($(this).clone());	//clone()안해주면, 한번 빼먹은 tr은 없는걸로 인식한다.
							}
						}

						//②1depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 2) {
							menuCdPrefix = menuCd.substr(0,4);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append($(this).clone());	//clone()안해주면, 한번 빼먹은 tr은 없는걸로 인식한다.
							}
						}

						//③2depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 3) {
							menuCdPrefix = menuCd.substr(0,8);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append($(this).clone());	//clone()안해주면, 한번 빼먹은 tr은 없는걸로 인식한다.
							}
						}

						//④3depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 4) {
							menuCdPrefix = menuCd.substr(0,12);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append($(this).clone());	//clone()안해주면, 한번 빼먹은 tr은 없는걸로 인식한다.
							}
						}

						//⑤4depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 5) {
							menuCdPrefix = menuCd.substr(0,16);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append($(this).clone());	//clone()안해주면, 한번 빼먹은 tr은 없는걸로 인식한다.
							}
						}
					});
				} catch(e) {
					console.log(e);
				} finally {
					scrollOverset();
					return false;	//anchor 기본 이벤트 차단
				}
			});

			//검색한메뉴 클릭시 하단에 메뉴출력
			$(document).on("click", ".searchMenuShow", function(){
				try {
					//활성화된 TR 초기화후 클릭한 메뉴 TR 활성화
					$(this).closest("tbody").find("tr").removeClass("active");
					$(this).closest("tr").addClass("active");

					var appCd = $(this).closest("tr").attr("appCd");
					var menuCd = $(this).closest("tr").attr("menuCd");
					var menuDepth = $(this).closest("tr").attr("menuDepth");
					var menuCdPrefix = "";

					//appCd, menuCd로 조회해와서 뿌려줘야 함.
					console.log("#appCd = " + appCd);
					console.log("#menuCd = " + menuCd);
					console.log("#menuDepth = " + menuDepth);

					//①app구분 초기화 및 active
					$("#appGubun tbody.dataList tr").removeClass("active");
					$("#appGubun tbody.dataList tr[appCd='"+appCd+"']").addClass("active")

					//기존 자식메뉴 출력된거 클리어 (자식뿐 아니라 손주, 증손주,... 모두 클리어)
					for (i=1 ; i<6 ; i++) {
						$("#menu" + i + "depth tbody").eq(1).empty();
					}

					//menuAllTbl에서 자식메뉴를 추출하여 append한다.
					var dataTrObj = $("#menuAllTbl tr");
					$.each(dataTrObj, function(index) {

						//②menu1depth show 및 active
						if ($(this).attr("menuDepth") == 1) {
							menuCdPrefix = menuCd.substr(0,4);
							if (appCd == $(this).attr("appCd")) {
								if ($(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
									$("#menu1depth tbody").eq(1).append($(this).clone().addClass("active"));
								} else {
									$("#menu1depth tbody").eq(1).append($(this).clone());
								}
							}
						}

						//③menu2depth show 및 active
						if ($(this).attr("menuDepth") == 2) {
							menuCdPrefix = menuCd.substr(0,8);
							if (appCd == $(this).attr("appCd")) {
								if ($(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
									$("#menu2depth tbody").eq(1).append($(this).clone().addClass("active"));
								} else {
									$("#menu2depth tbody").eq(1).append($(this).clone());
								}
							}
						}

						//④menu3depth show 및 active
						if ($(this).attr("menuDepth") == 3) {
							menuCdPrefix = menuCd.substr(0,12);
							if (appCd == $(this).attr("appCd")) {
								if ($(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
									$("#menu3depth tbody").eq(1).append($(this).clone().addClass("active"));
								} else {
									$("#menu3depth tbody").eq(1).append($(this).clone());
								}
							}
						}

						//⑤menu4depth show 및 active
						if ($(this).attr("menuDepth") == 4) {
							menuCdPrefix = menuCd.substr(0,16);
							if (appCd == $(this).attr("appCd")) {
								if ($(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
									$("#menu4depth tbody").eq(1).append($(this).clone().addClass("active"));
								} else {
									$("#menu4depth tbody").eq(1).append($(this).clone());
								}
							}
						}

						//⑥menu4depth show 및 active
						if ($(this).attr("menuDepth") == 5) {
							menuCdPrefix = menuCd.substr(0,20);
							if (appCd == $(this).attr("appCd")) {
								if ($(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
									$("#menu5depth tbody").eq(1).append($(this).clone().addClass("active"));
								} else {
									$("#menu5depth tbody").eq(1).append($(this).clone());
								}
							}
						}
					});
				} catch(e) {
					console.log(e);
				} finally {
					scrollOverset();
					return false;	//anchor 기본 이벤트 차단
				}
			});

			// 기존 사용자에게 권한 부여 체크박스에 mouseover tooltip
			$(".authTooltip").hover(function(){
				$(this).next().css("visibility", "visible")
			}, function(){
				$(this).next().css("visibility", "hidden");
			});
			
		});

		//검색
		function menuSearch() {
			try {
				var trimSearchWord = $.trim($("#searchWord").val())
				if (trimSearchWord=='') {
					alert('메뉴명을 입력하세요.');
					return false;
				} else if (isExistSpecialChar(trimSearchWord)) {
					alert('검색어에 특수문자를 사용할수 없습니다.');
					return false;
				}
				$("#searchWord").val(trimSearchWord);
				$("#menuSearchFrm").prop("action", "/menu/menuList.do");
				$("#menuSearchFrm").submit();
			} catch (e) {
				console.log(e);
				return false;
			}
			//shwMsgBox();
			return true;
		}
	</script>
</head>

<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>


<div class="wrd_content">


	<form id="menuSearchFrm" name="menuSearchFrm" action="/menu/menuList.do" method="POST">
	<div class="wrd_search AIHUB_Admin_Search">
		<div class="wrd_search_detail1 AIHUB_Admin_Search_inner he72">
			<div class="AIHUB_input_box">
				<input class="AIHUB_input_txt" type="text" placeholder="메뉴명으로 검색합니다." id="searchWord" name="searchWord" value="${menuVO.searchWord}" />
			</div>
			<div class="AIHUB_btn_box">
				<button type="submit" class="searchBtn" onclick="menuSearch();return false;">검색</button>
			</div>
		</div>
	</div>
	</form>


    <div class="wrd_data pb10 app_depth_set">
		<div class="wrd_data_top">
			<h3 class="line_height38">
				메뉴관리
<c:choose>
	<c:when test="${!empty fn:trim(menuVO.searchWord)}">
				<span class="h3_title_sub"><span>"${menuVO.searchWord}"</span>검색 결과</span> <span id="totCnt" class="ml5"><b>${fn:length(searchMenuList)}</b> 건</span>
	</c:when>
	<c:otherwise>
				<span class="h3_title_sub"><span>검색조건 없음</span></span>
	</c:otherwise>
</c:choose>	
			</h3>
			<div class="wrd_data_top_right">
				<a href="#" class="normalBtn bg_blue2 wd130" id="menuWrite">신규등록</a>
				<a href="#" class="icoBtn wd130 bor_green ico_download" id="csvDownload"><span class="green">다운로드</span></a>
			</div>
		</div>


<c:if test="${!empty fn:trim(menuVO.searchWord)}">
        <div class="wrd_data_tbl">
            <div class="wrd_data_tbl_iiner wdt_ck">
                <table id="metaTblListHeader" class="bor_BNo">
                    <colgroup>
                        <col width="25%"><col width="25%"><col width="*">
                    </colgroup>
                    <thead>
                    <tr>
                        <th>단계</th>
                        <th>메뉴코드</th>
                        <th>메뉴명</th>
                    </tr>
                    </thead>
                </table>
            </div>

            <div class="wrd_data_tbl_iiner scroll line5">
                <table id="metaTblListTable" class="bor_TNo">
                    <colgroup>
                        <col width="25%"><col width="25%"><col width="*">
                    </colgroup>
                    <tbody class="dataList blue_ver depth_tbody02" id="dataList">
	<c:choose>
		<c:when test="${fn:length(searchMenuList) == 0}">
						<tr><td colspan="5" align="center">검색 결과가 존재하지 않습니다.</td></tr>
		</c:when>
		<c:otherwise>
			<c:forEach var="searchMenuList" items="${searchMenuList}" varStatus="status">
						<tr appCd="${searchMenuList.APP_CD}" menuCd="${searchMenuList.MENU_CD}" menuDepth="${searchMenuList.MENU_DEPTH}">
							<td class="tac">${searchMenuList.MENU_DEPTH + 1}</td>
							<td class="tac searchMenuShow pointer">${searchMenuList.MENU_CD}</td>
							<td class="tac">${searchMenuList.MENU_NM}</td>
						</tr>
			</c:forEach>
		</c:otherwise>
	</c:choose>
                    </tbody>
                </table>
            </div>
        </div>
</c:if>



<table id="menuAllTbl" style="display:none;">
<c:forEach var="menuList" items="${menuList}" varStatus="status">
	<tr appCd="${menuList.APP_CD}" menuCd="${menuList.MENU_CD}" menuDepth="${menuList.MENU_DEPTH}" useYn="${menuList.USE_YN}" menuType="${menuList.MENU_TYPE}" viewYn="${menuList.VIEW_YN}" editYn="${menuList.EDIT_YN}" <c:if test="${menuList.USE_YN eq 'N'}"> class="on"</c:if>>
		<td class="showChildrenMenu pointer">
			<span<c:if test="${menuList.CHILD_CNT > 0}"> class="subM"</c:if>>${menuList.MENU_NM}</span>
			<c:if test="${menuList.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
		</td>
		<td class="tac" style="padding:0;"><span class="menuModify pointer" title="수정"></span></td>
		<td>
			<div class="in_block txt14 select_box_min w100per tac">
				<div class="ckl"><input disabled="disabled" name="viewYn" type="checkbox" value="Y" id="viewChk${menuList.MENU_NM}${menuList.MENU_CD}"<c:if test="${menuList.VIEW_YN eq 'Y'}"> checked</c:if>><label for="viewChk${menuList.MENU_NM}${menuList.MENU_CD}"></label></div>
				<div class="ckl tac">/</div>
				<div class="ckl"><input disabled="disabled" name="editYn" type="checkbox" value="Y" id="editChk${menuList.MENU_NM}${menuList.MENU_CD}"<c:if test="${menuList.EDIT_YN eq 'Y'}"> checked</c:if>><label for="editChk${menuList.MENU_NM}${menuList.MENU_CD}"></label></div>
			</div>
		</td>
	</tr>
</c:forEach>
</table>



		<div class="wrd_data wrd_depth_set pd0">
<c:choose>
	<c:when test="${!empty fn:trim(menuVO.searchWord) && fn:length(menuList) == 0 }">		
			<div class="wrd_data_tbl wrd_data noData">
				<div class="noData">
					<p>검색된 메뉴가 없습니다!</p>
				</div>
			</div>	
	</c:when>
	<c:otherwise>
			<div class="wrd_depth_box depth_scroll mb20">


				<div class="wrd_depth">

					<div class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set" id="appGubun">
						<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
							<p class="mappingBack bg_deepblue_step1"></p>
							<p class="mappingBack box2"></p>
							<table class="bor_TNo bor_BNo">
								<colgroup>
									<col width="*"><col width="30%">
								</colgroup>
								<thead>
								<tr>
									<th colspan="2" class="bg_deepblue_step1 white">1단계</th>
								</tr>
								<tr>
									<th>메뉴명</th>
									<th>
										<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
											<tr>
												<td>view  / edit</td>
											</tr>
										</table>
									</th>
								</tr>
								</thead>
							</table>
						</div>
						<div class="wrd_data_tbl_iiner scroll line14" style="overflow-y:scroll !important">
							<table class="bor_TNo">
								<colgroup>
									<col width="56%"><col width="*"><col width="30%">
								</colgroup>
								<tbody class="dataList blue_ver depth_tbody01">
		<c:set var="isInactive" value="0" />
		<c:forEach var="menuList" items="${menuList}" varStatus="status">
			<c:if test="${menuList.MENU_DEPTH eq 0}">
				<c:if test="${isInactive eq '0' and menuList.MENU_TYPE eq 'USR' and menuList.USE_YN eq 'Y'}">
					<c:set var="isInactive" value="1" />
									<tr>
										<td colspan="3" class="tac">- - - - - - - - - - 사용자 - - - - - - - - - -</td>
									</tr>					
				</c:if>
				<c:if test="${isInactive eq '1' and menuList.MENU_TYPE eq 'ADM' and menuList.USE_YN eq 'Y'}">
					<c:set var="isInactive" value="2" />
									<tr>
										<td colspan="3" class="tac">- - - - - - - - - - 관리자 - - - - - - - - - -</td>
									</tr>					
				</c:if>
				<c:if test="${isInactive eq '2' and menuList.USE_YN eq 'N'}">
					<c:set var="isInactive" value="3" />
									<tr>
										<td colspan="3" class="tac">- - - - - - - - - - 비활성 메뉴 - - - - - - - - - -</td>
									</tr>					
				</c:if>				
			
									<tr appCd="${menuList.APP_CD}" menuCd="${menuList.MENU_CD}" menuDepth="${menuList.MENU_DEPTH}" useYn="${menuList.USE_YN}" menuType="${menuList.MENU_TYPE}" viewYn="${menuList.VIEW_YN}" editYn="${menuList.EDIT_YN}" <c:if test="${menuList.USE_YN eq 'N'}"> class="on"</c:if>>
										<td class="showChildrenMenu pointer">
											<span<c:if test="${menuList.CHILD_CNT > 0}"> class="subM"</c:if>>${menuList.MENU_NM}</span>
											<c:if test="${menuList.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
										</td>
										<td class="tac" style="padding:0;"><span class="menuModify pointer" title="수정"></span></td>
										<td>
											<div class="in_block txt14 select_box_min w100per tac">
												<div class="ckl"><input disabled="disabled" name="viewYn" type="checkbox" value="Y" id="viewChk${menuList.MENU_NM}${menuList.MENU_CD}"<c:if test="${menuList.VIEW_YN eq 'Y'}"> checked</c:if>><label for="viewChk${menuList.MENU_NM}${menuList.MENU_CD}"></label></div>
												<div class="ckl tac">/</div>
												<div class="ckl"><input disabled="disabled" name="editYn" type="checkbox" value="Y" id="editChk${menuList.MENU_NM}${menuList.MENU_CD}"<c:if test="${menuList.EDIT_YN eq 'Y'}"> checked</c:if>><label for="editChk${menuList.MENU_NM}${menuList.MENU_CD}"></label></div>
											</div>
										</td>
									</tr>
			</c:if>
		</c:forEach>
								</tbody>
							</table>
						</div>
					</div>
					<div class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set" id="menu1depth">
						<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
							<p class="mappingBack bg_deepblue_step2"></p>
							<p class="mappingBack box2"></p>
							<table class="bor_TNo bor_BNo">
								<colgroup>
									<col width="*"><col width="30%">
								</colgroup>
								<thead>
								<tr>
									<th colspan="2" class="bg_deepblue_step2 white">2단계</th>
								</tr>
								<tr>
									<th>메뉴명</th>
									<th>
										<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
											<tr>
												<td>view  / edit</td>
											</tr>
										</table>
									</th>
								</tr>
								</thead>
							</table>
						</div>
						<div class="wrd_data_tbl_iiner scroll line14" style="overflow-y:scroll !important">
							<table class="bor_TNo">
								<colgroup>
									<col width="56%"><col width="*"><col width="30%">
								</colgroup>
								<tbody class="dataList blue_ver depth_tbody01">
								</tbody>
							</table>
						</div>
					</div>
					<div class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set" id="menu2depth" style="">
						<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
							<p class="mappingBack bg_deepblue_step3"></p>
							<p class="mappingBack box2"></p>
							<table class="bor_TNo bor_BNo">
								<colgroup>
									<col width="*"><col width="30%">
								</colgroup>
								<thead>
								<tr>
									<th colspan="2" class="bg_deepblue_step3 white">3단계</th>
								</tr>
								<tr>
									<th>메뉴명</th>
									<th>
										<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
											<tr>
												<td>view  / edit</td>
											</tr>
										</table>
									</th>
								</tr>
								</thead>
							</table>
						</div>
						<div class="wrd_data_tbl_iiner scroll line14" style="overflow-y:scroll !important">
							<table class="bor_TNo">
								<colgroup>
									<col width="56%"><col width="*"><col width="30%">
								</colgroup>
								<tbody class="dataList blue_ver depth_tbody01">
								</tbody>
							</table>
						</div>
					</div>
					<div class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set" id="menu3depth" style="">
						<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
							<p class="mappingBack bg_deepblue_step4"></p>
							<p class="mappingBack box2"></p>
							<table class="bor_TNo bor_BNo">
								<colgroup>
									<col width="*"><col width="30%">
								</colgroup>
								<thead>
								<tr>
									<th colspan="2" class="bg_deepblue_step4 white">4단계</th>
								</tr>
								<tr>
									<th>메뉴명</th>
									<th>
										<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
											<tr>
												<td>view  / edit</td>
											</tr>
										</table>
									</th>
								</tr>
								</thead>
							</table>
						</div>
						<div class="wrd_data_tbl_iiner scroll line14" style="overflow-y:scroll !important">
							<table class="bor_TNo">
								<colgroup>
									<col width="56%"><col width="*"><col width="30%">
								</colgroup>
								<tbody class="dataList blue_ver depth_tbody01">
								</tbody>
							</table>
						</div>
					</div>
					<div class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set" id="menu4depth" style="">
						<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
							<p class="mappingBack bg_deepblue_step5"></p>
							<p class="mappingBack box2"></p>
							<table class="bor_TNo bor_BNo">
								<colgroup>
									<col width="*"><col width="30%">
								</colgroup>
								<thead>
								<tr>
									<th colspan="2" class="bg_deepblue_step5 white">5단계</th>
								</tr>
								<tr>
									<th>메뉴명</th>
									<th>
										<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
											<tr>
												<td>view  / edit</td>
											</tr>
										</table>
									</th>
								</tr>
								</thead>
							</table>
						</div>
						<div class="wrd_data_tbl_iiner scroll line14" style="overflow-y:scroll !important">
							<table class="bor_TNo">
								<colgroup>
									<col width="56%"><col width="*"><col width="30%">
								</colgroup>
								<tbody class="dataList blue_ver depth_tbody01">
								</tbody>
							</table>
						</div>
					</div>
					
					<div class="clearfix"></div>
				</div>
			</div>
	</c:otherwise>
</c:choose>					
		</div>
	</div>


</div>

















<script>
	//셀렉트 onchange 이전값 저장용
	var menuSelectSystemPrevious = $("#menuSelectSystem").val();
	var menuSelectDepth1Previous = $("#menuSelectDepth1").val();
	var menuSelectDepth2Previous = $("#menuSelectDepth2").val();
	var menuSelectDepth3Previous = $("#menuSelectDepth3").val();
	var menuSelectDepth4Previous = $("#menuSelectDepth4").val();
	var menuSelectDepth5Previous = $("#menuSelectDepth5").val();
	function reloadSelectVal() {
		menuSelectSystemPrevious = $("#menuSelectSystem").val();
		menuSelectDepth1Previous = $("#menuSelectDepth1").val();
		menuSelectDepth2Previous = $("#menuSelectDepth2").val();
		menuSelectDepth3Previous = $("#menuSelectDepth3").val();
		menuSelectDepth4Previous = $("#menuSelectDepth4").val();
		menuSelectDepth5Previous = $("#menuSelectDepth5").val();
	}

	//각 depth별 직접입력 TOGGLE
	$(document).ready(function() {
		//resetHtml = $("#addMenuFrmInnerDiv").html();

		//메뉴 단계 선택
		$("#addMenuMenuDepth").change(function(){
			var menuDepth = $(this).val();
			$.ajax({
				type:"post",
				url:"/menu/selectMenuListJson.do",
				header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
				dataType:"json",
				traditional:true,
				data:{ 
					"menuDepth":'0',	//0레벨의 메뉴(APP_CD)는 일단 디펄트로 가져와야 한다.
					"useYn":'Y'			//사용안하는 메뉴는 보여주지 않는다.
				},
				beforeSend : function() {
					//form reset()
					$("#addMenuFrm")[0].reset();
					//reset되버린 메뉴depth 원복
					$("#addMenuMenuDepth").val(menuDepth);
					//각 addMenuDepthTr의 하위 app_cd 및 menu_cd 출력부분 문자열 삭제
					$(".addMenuDepthTr span.fontNomal").text("");
					//shwMsgBox();
				},
				success : function(data, status, xhr) {
					var optionHtml = '';
					//메뉴단계를 1단계로 선택시엔 직접입력만 option에 넣어주고, 직접입력영역을 show한다.
					if (menuDepth == 0) {
						optionHtml = '<option value="direct_input" selected>직접입력</option>';
						//직접입력영역 Show
						$("#menuSelectSystem").closest("td").find(".directInputDiv").eq(0).css('display','block');
					} else {
						optionHtml = '<option value="direct_input">직접입력</option>';
						$.each(data.menuList, function(index, value) {
							optionHtml += '<option value="'+value.APP_CD+'">'+value.MENU_NM+'</option>';
						});
					}
					$("#menuSelectSystem").empty();
					$("#menuSelectSystem").append(optionHtml);
				},
				error : function(xhr, status, error) {
					if (xhr.status == 991) {
						location.href = '/common/login.jsp';
					}
				},
				complete : function() {
					//tr 디스플레이 초기화
					console.log("check #1");
					$("#addMenuFrm tr.addMenuDepthTr").css('display','none');
					//선택한 depth만큼 TR 활성화
					$("#addMenuFrm tr.addMenuDepthTr").each(function(index) {
						if (index < Number(menuDepth)+1) {
							$(this).css('display','table-row');
							//첫번째 select(APP선택Select)만 활성화시키고, 밑에꺼는 순차적으로 부모선택해야지만 자식들 펼쳐지게...
							if (index == 0) {
								$(this).find("select[name='menuSelect']").eq(0).prop("disabled","").removeClass("disable");
							}
						}
					});

					//select들의 value들 다시 재로딩
					reloadSelectVal();

					//hdnMsgBox();$(".mask2").fadeIn();
				}
			});


		});

		$("#addMenuFrm select[name='menuSelect']").change(function(){
			if ($(this).val() != '') {
				var menuDepth = $("#addMenuMenuDepth").val();
				var selectId = $(this).prop("id");

				var selectDepth = 0;
				switch (selectId) {
					case 'menuSelectSystem' :
						selectDepth = 0;	break;
					case 'menuSelectDepth1' :
						selectDepth = 1;	break;
					case 'menuSelectDepth2' :
						selectDepth = 2;	break;
					case 'menuSelectDepth3' :
						selectDepth = 3;	break;
					case 'menuSelectDepth4' :
						selectDepth = 4;	break;
					case 'menuSelectDepth5' :
						selectDepth = 5;	break;
				}

				//case1 직접입력
				if ($("#"+selectId).val() == 'direct_input') {
					//선택한 메뉴depth와 직접입력하려는 메뉴depth가 동일해야 한다.
					if (menuDepth == selectDepth) {
						//직접입력영역 Show
						$("#"+selectId).closest("td").find(".directInputDiv").eq(0).css('display','block');
						//이전 선택한 메뉴의 텍스트들 삭제
						$("#"+selectId).closest("td").find("span.fontNomal").text("");
					} else {
						alert('직접입력은 선택한 메뉴depth에서만 입력하실수 있습니다!');
						//★★★이전 선택값으로 환원
						$("#"+selectId).val(eval(selectId + 'Previous')).prop("selected", true);
					}
				//case2 메뉴선택 ( => 하위 자식메뉴들 json으로 땡겨서 와야함)
				} else {
					if (selectDepth > -1 && selectDepth < 5) {
						var paramMenuDepth	= Number(selectDepth) + 1;
						var paramAppcd		= $("#menuSelectSystem").val();
						var paramMenuCdPrefix = '';
						if (Number(selectDepth) > 0 && selectDepth < 5) { 
							paramMenuCdPrefix = $("#"+selectId).val().replace(/_000/gi, '') + '_';
						}
						var paramData = { 
							"menuDepth"		: paramMenuDepth,
							"appCd"			: paramAppcd,
							"menuCdPrefix"	: paramMenuCdPrefix
						}
						$.ajax({
							type:"post",
							url:"/menu/selectMenuListJson.do",
							header:{"Content-Type":"application/json;charset=UTF-8"}, 
							dataType:"json",
							traditional:true,
							data:paramData,
							beforeSend : function() {
								//shwMsgBox();
							},
							success : function(data, status, xhr) {
								var optionHtml = '<option value="">::메뉴선택::</option><option value="direct_input">직접입력</option>';
								$.each(data.menuList, function(index, value) {
									optionHtml += '<option value="'+value.MENU_CD+'">'+value.MENU_NM+'</option>';
								});
								$("#menuSelectDepth" + (selectDepth+1)).empty();
								$("#menuSelectDepth" + (selectDepth+1)).append(optionHtml);
								$("#menuSelectDepth" + (selectDepth+1)).prop("disabled","").removeClass("disable");
								//select들의 value들 다시 재로딩 (※밑에서도 해주는데, 비동기식이라, disabled가 적용된것을 인지하지 못하고 실행해버려, 여기서도 처리한다.)
								reloadSelectVal();
							},
							error : function(xhr, status, error) {
								if (xhr.status == 991) {
									location.href = '/common/login.jsp';
								}
							},
							complete : function() {
								//hdnMsgBox();$(".mask2").fadeIn();
							}
						});
					}

					//직접입력영역 Hide
					$("#"+selectId).closest("td").find(".directInputDiv").eq(0).css('display','none');
					//app_cd 또는 menu_cd 문자열 출력
					$("#"+selectId).closest("td").find("span.fontNomal").eq(0).text($(this).val());
				}

				//select들의 value들 다시 재로딩
				reloadSelectVal();
			}
		});
	});
	// 셀렉트 선택시 특정 value에 div보이기 끝



	//메뉴입력 취소버튼 누를시에 form전체 리셋
	function addMenuFrmReset() {
		if (confirm('작성하신 내용이 모두 리셋됩니다. 창을 닫으시겠습니까?')) {
			$("#addMenuFrm")[0].reset();	//※[0]을 해줘야, js자체 메소드인 reset()을 사용할수 있음
			//.addMenuDepthTr display none처리
			$(".addMenuDepthTr").css("display","none");
			//각 addMenuDepthTr의 하위 select들 disabled처리
			$(".addMenuDepthTr select").prop("disabled","disabled").addClass("disable");
			//각 addMenuDepthTr의 하위 app_cd 및 menu_cd 출력부분 문자열 삭제
			$(".addMenuDepthTr span.fontNomal").text("");
			//레이어 닫기
			closePop('layer','addMenuLayer');
		}
	}
	//직접입력 유효성 검사
	function validateDirectInput(directInputTd) {
		try {
			if (directInputTd == null) {
				return false;
			} else {
				var menuDepth = $("#addMenuMenuDepth").val();
				var menuUrl = directInputTd.find("input[name='menuUrl']").eq(0).val();
				if ($.trim(menuUrl) == '') {
					if (menuDepth == 0) {
						alert('App경로를 입력하세요');
					} else {
						alert('경로를 입력하세요');
					}
					directInputTd.find("input[name='menuUrl']").eq(0).focus();
					return false;
				}

				var menuNm = directInputTd.find("input[name='menuNm']").eq(0).val();
				if ($.trim(menuNm) == '') {
					if (menuDepth == 0) {
						alert('App명을 입력하세요');
					} else {
						alert('메뉴명을 입력하세요');
					}
					directInputTd.find("input[name='menuNm']").eq(0).focus();
					return false;
				}

				var menuCd = directInputTd.find("input[name='menuCd']").eq(0).val();
				if ($.trim(menuCd) == '') {
					if (menuDepth == 0) {
						alert('App코드를 입력하세요');
					} else {
						alert('메뉴코드를 입력하세요');
					}
					directInputTd.find("input[name='menuCd']").eq(0).focus();
					return false;
				} else {
					var reg = /^\d{3}_\d{3}_\d{3}_\d{3}_\d{3}$/;
					//appCd 유효성 검사 (특별한 검사 규칙은 없으나, 메뉴번호와 혼동하여, OOO_OOO_OOO_OOO_OOO 형식으로 입력하는것을 방지)
					if (menuDepth == 0) {
						if (reg.test($.trim(menuCd)) == true) {
							alert('1단계는 시스템을 구분할수 있는 코드로 입력해주세요.\n(ex. itg_authmgr, wpbdalertmgr, app_rvw)');
							directInputTd.find("input[name='menuCd']").eq(0).focus();
							return false;
						}
					}
					//menuCd 유효성 검사
					if (menuDepth != 0) {
						//1차 유효성검사 (숫자형인지 체크)
						if (reg.test($.trim(menuCd)) == false) {
							alert('OOO_OOO_OOO_OOO_OOO 형식의 메뉴코드를 입력하세요');
							directInputTd.find("input[name='menuCd']").eq(0).focus();
							return false;
						}

						//2차 유효성검사 (해당 depth를 넘어서는 메뉴코드가 모두 000인지 체크)
						switch (Number(menuDepth)) {
							case 1 :
								reg = /^\d{3}_000_000_000_000$/;
								break;
							case 2 :
								reg = /^\d{3}_\d{3}_000_000_000$/;
								break;
							case 3 :
								reg = /^\d{3}_\d{3}_\d{3}_000_000$/;
								break;
							case 4 :
								reg = /^\d{3}_\d{3}_\d{3}_\d{3}_000$/;
								break;
							case 5 :
								reg = /^\d{3}_\d{3}_\d{3}_\d{3}_\d{3}$/;
								break;
							default :
								return false;
						}

						if (reg.test($.trim(menuCd)) == false) {
							alert(menuDepth + '단계를 넘어선 메뉴코드는 000으로 입력해주세요.');
							directInputTd.find("input[name='menuCd']").eq(0).focus();
							return false;							
						}

						//3차 유효성검사 (부모의 메뉴코드 앞자리가 동일한지 체크)
						if (Number(menuDepth) > 1) {
							var parentMenuCd = $("#menuSelectDepth" + (Number(menuDepth)-1)).val();
							var parentMenuCdPrefix = parentMenuCd.replace(/_000/gi, '');
							if ($.trim(menuCd).indexOf(parentMenuCdPrefix) == 0) {
								//alert('정상');
							} else {
								alert('상위단계의 메뉴코드 앞자리가 동일해야 합니다.');
								directInputTd.find("input[name='menuCd']").eq(0).focus();
								return false;
							}
						}

						//4차 유효성검사 (자신의 depth의 메뉴코드는 000이 아니어야 한다.)
						var menuCdArr = $.trim(menuCd).split("_");
						//alert(menuCdArr[Number(menuDepth)-1]);
						if (menuCdArr[Number(menuDepth)-1] == '000') {
							alert('입력하시려는 단계의 메뉴코드는 001이상이어야 합니다.');
							directInputTd.find("input[name='menuCd']").eq(0).focus();
							return false;							
						}

					}
				}

				var bscAuthLv = directInputTd.find("select[name='bscAuthLv']").eq(0).val();
				if (bscAuthLv == '') {
					alert('기본Lv을 선택하세요');
					directInputTd.find("select[name='bscAuthLv']").eq(0).focus();
					return false;
				}

				return true;
			}
		} catch(e) {
			console.log(e);
			return false;
		}
	}

	//메뉴등록
	function insertMenu() {
		//혹시 모를 직접입력이 여러개인지 체크 및 직접입력이 맨 마지막의 depth인지 체크 (★직접입력은 맨 마지막 depth 한개만 입력해야만 한다★)
		var directInputCnt = 0;
		var directInputTd = null;
		$.each($("#addMenuFrm select[name='menuSelect']"), function(index) {
			if ($(this).val() == 'direct_input') {
				directInputCnt++;
				directInputTd = $(this).closest("td");
			}
		});
		if (directInputCnt != 1) {
			alert('맨마지막 depth의 메뉴는 직접입력하셔야 합니다.');
		} else {
			if (validateDirectInput(directInputTd) == true) {
				if (directInputTd.find("input[name='viewYn']").eq(0).prop("checked")==false && directInputTd.find("input[name='editYn']").eq(0).prop("checked")==false) {
					alert('view 또는 edit 최소 1개는 체크되어야 합니다.');
					return false;
				}
				if (confirm('App코드 또는 메뉴코드는 차후 수정이 불가합니다. 이대로 저장하시겠습니까?')) {
					var appCd		= '';
					var menuCd		= '';
					var menuDepth	= $("#addMenuMenuDepth").val();
					var menuUrl		= '';
					var menuNm		= '';
					var menuType	= $("#addMenuMenuType").val();
					var viewYn		= '';
					var editYn		= '';
					var authToUserYn	= '';
					//app 구분일때
					if (menuDepth == 0) {
						appCd		= $.trim(directInputTd.find("input[name='menuCd']").eq(0).val());
						menuCd		= '000_000_000_000_000';
					//1depth ~ 5depth 일때
					} else {
						appCd		= $("#menuSelectSystem").val();
						menuCd		= $.trim(directInputTd.find("input[name='menuCd']").eq(0).val());
					}
					menuUrl		= $.trim(directInputTd.find("input[name='menuUrl']").eq(0).val());
					menuNm		= $.trim(directInputTd.find("input[name='menuNm']").eq(0).val());
					viewYn		= $.trim(directInputTd.find("input:checkbox[name='viewYn']:checked").eq(0).val());
					if (viewYn=='') { viewYn = 'N'; }
					editYn		= $.trim(directInputTd.find("input:checkbox[name='editYn']:checked").eq(0).val());
					if (editYn=='') { editYn = 'N'; }
					authToUserYn	= $.trim(directInputTd.find("input:checkbox[name='authToUserYn']:checked").eq(0).val());
					if (authToUserYn=='') { authToUserYn = 'N'; }

					//ajax로 메뉴정보 저장...
					$.ajax({
						type:"post",
						url:"/menu/insertMenuJson.do",
						header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
						dataType:"json",
						traditional:true,
						data:{ 
							"appCd"			: appCd,
							"menuCd"		: menuCd,
							"menuDepth"		: menuDepth,
							"menuUrl"		: menuUrl,
							"menuNm"		: menuNm,
							"menuType"		: menuType,
							"viewYn"		: viewYn,
							"editYn"		: editYn,
							"authToUserYn"	: authToUserYn
						},
						beforeSend : function() {
							//shwMsgBox();
						},
						success : function(data, status, xhr) {
							if (data.RESULT == 'DUPL') {
								alert('중복되는 APP 및 메뉴코드가 이미 저장되어 있습니다!');
							} else if (data.RESULT == 'OK') {
								alert('메뉴가 정상적으로 추가되었습니다.');
								$("#menuSearchFrm").submit();
							} else {
								alert('메뉴 추가를 실패하였습니다.');
							}
						},
						error : function(xhr, status, error) {
							if (xhr.status == 991) {
								location.href = '/common/login.jsp';
							}
						},
						complete : function() {
							//hdnMsgBox();$(".mask2").fadeIn();
						}
					});
				}
			}
		}

	}
</script>
<form name="addMenuFrm" id="addMenuFrm" action="" method="post">
	<div class="wrd_popup" id="addMenuLayer">
		<div class="wrd_popup_top">
			<h4>메뉴입력</h4>
			<a href="#" title="닫기" onclick="addMenuFrmReset(); return false;">닫기</a>
		</div>
		<div class="wrd_popup_con">
			<div class="wrd_data">
				<div class="wrd_data_tbl">
					<div class="wrd_data_tbl_iiner" id="addMenuFrmInnerDiv">
						<table>
							<colgroup>
								<col width="16%">
								<col width="">
								<col width="16%">
								<col width="">
							</colgroup>
							<tbody class="view_tbl select_gp01">
							<tr>
								<th class="tal">메뉴 단계</th>
								<td colspan="3">
									<select id="addMenuMenuDepth" name="menuDepth" class="w50per">
										<option value="">::메뉴단계선택::</option>
										<option value="0">1단계</option>
										<option value="1">2단계</option>
										<option value="2">3단계</option>
										<option value="3">4단계</option>
										<option value="4">5단계</option>
									</select>
								</td>
							</tr>
							<tr>
								<th class="tal">메뉴 구분 <span class="red">*</span></th>
								<td colspan="3">
									<select id="addMenuMenuType" name="menuType" class="w50per">
										<option value="USR" selected>사용자화면</option>
										<option value="ADM">관리자화면</option>
									</select>
								</td>
							</tr>							
							<tr class="addMenuDepthTr none">
								<th class="tal">1단계</th>
								<td colspan="3">
									<select disabled="disabled" id="menuSelectSystem" name="menuSelect" class="w50per mt4 mb5 disable">
										<option value="">::메뉴선택::</option>
										<option value="direct_input">직접입력</option>
									</select>
									<div class="directInputDiv none">
										<div class="t_inner01">
											<label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"> view</label>&nbsp; / &nbsp;
											<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"> edit</label>
										</div>									
										메뉴 URI<br/><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="" /><br>
										메뉴명<br/><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="" maxlength="20" /><br>
										메뉴코드<br/><input type="text" name="menuCd" class="infoArea w50per mb5" placeholder="메뉴코드 입력(itg_authmgr)" value="" maxlength="19" />
									</div>
									<span class="fontNomal red ml5"></span>
								</td>
							</tr>
							<tr class="addMenuDepthTr none">
								<th class="tal">2단계</th>
								<td colspan="3">
									<select disabled="disabled" id="menuSelectDepth1" name="menuSelect" class="w50per mt4 mb5 disable">
										<option value="">::메뉴선택::</option>
										<option value="direct_input">직접입력</option>
									</select>
									<div class="directInputDiv none">
										<div class="t_inner01">
											<label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"> view</label>&nbsp; / &nbsp;
											<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"> edit</label>
										</div>										
										<label class="pop_ck_st01 authTooltip"><input type="checkbox" name="authToUserYn" value="Y" checked> 기존 사용자에게 권한 부여</label>
										<span class="authTooltiptext" style="visibility: hidden; background-color : #245fa5; color: #fff; text-align: center; padding: 5px 0; border-radius: 6px;">해당 시스템 1단계 메뉴의 권한을 가진 사용자에게 권한 부여</span><br/><br/>
										메뉴 URI<br/><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="" /><br>
										메뉴명<br/><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="" maxlength="20" /><br>
										메뉴코드<br/><input type="text" name="menuCd" class="infoArea w50per mb5" placeholder="메뉴코드 입력(OOO_OOO_OOO_OOO_OOO)" value="" maxlength="19" />
									</div>
									<span class="fontNomal red ml5"></span>
								</td>
							</tr>
							<tr class="addMenuDepthTr none">
								<th class="tal">3단계</th>
								<td colspan="3">
									<select disabled="disabled" id="menuSelectDepth2" name="menuSelect" class="w50per mt4 mb5 disable">
										<option value="">::메뉴선택::</option>
										<option value="direct_input">직접입력</option>
									</select>
									<div class="directInputDiv none">
										<div class="t_inner01">
											<label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"> view</label>&nbsp; / &nbsp;
											<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"> edit</label>
										</div>									
										<label class="pop_ck_st01 authTooltip"><input type="checkbox" name="authToUserYn" value="Y" checked> 기존 사용자에게 권한 부여</label>
										<span class="authTooltiptext" style="visibility: hidden; background-color : #245fa5; color: #fff; text-align: center; padding: 5px 0; border-radius: 6px;">해당 시스템 1단계 메뉴의 권한을 가진 사용자에게 권한 부여</span><br/><br/>
										메뉴 URI<br/><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="" /><br>
										메뉴명<br/><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="" maxlength="20" /><br>
										메뉴코드<br/><input type="text" name="menuCd" class="infoArea w50per mb5" placeholder="메뉴코드 입력(OOO_OOO_OOO_OOO_OOO)" value="" maxlength="19" />
									</div>
									<span class="fontNomal red ml5"></span>
								</td>
							</tr>
							<tr class="addMenuDepthTr none">
								<th class="tal">4단계</th>
								<td colspan="3">
									<select disabled="disabled" id="menuSelectDepth3" name="menuSelect" class="w50per mt4 mb5 disable">
										<option value="">::메뉴선택::</option>
										<option value="direct_input">직접입력</option>
									</select>
									<div class="directInputDiv none">
										<div class="t_inner01">
											<label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"> view</label>&nbsp; / &nbsp;
											<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"> edit</label>
										</div>									
										<label class="pop_ck_st01 authTooltip"><input type="checkbox" name="authToUserYn" value="Y" checked> 기존 사용자에게 권한 부여</label>
										<span class="authTooltiptext" style="visibility: hidden; background-color : #245fa5; color: #fff; text-align: center; padding: 5px 0; border-radius: 6px;">해당 시스템 1단계 메뉴의 권한을 가진 사용자에게 권한 부여</span><br/><br/>
										메뉴 URI<br/><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="" /><br>
										메뉴명<br/><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="" maxlength="20" /><br>
										메뉴코드<br/><input type="text" name="menuCd" class="infoArea w50per mb5" placeholder="메뉴코드 입력(OOO_OOO_OOO_OOO_OOO)" value="" maxlength="19" />
									</div>
									<span class="fontNomal red ml5"></span>
								</td>
							</tr>
							<tr class="addMenuDepthTr none">
								<th class="tal">5단계</th>
								<td colspan="3">
									<select disabled="disabled" id="menuSelectDepth4" name="menuSelect" class="w50per mt4 mb5 disable">
										<option value="">::메뉴선택::</option>
										<option value="direct_input">직접입력</option>
									</select>
									<div class="directInputDiv none">
										<div class="t_inner01">
											<label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"> view</label>&nbsp; / &nbsp;
											<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"> edit</label>
										</div>									
										<label class="pop_ck_st01 authTooltip"><input type="checkbox" name="authToUserYn" value="Y" checked> 기존 사용자에게 권한 부여</label>
										<span class="authTooltiptext" style="visibility: hidden; background-color : #245fa5; color: #fff; text-align: center; padding: 5px 0; border-radius: 6px;">해당 시스템 1단계 메뉴의 권한을 가진 사용자에게 권한 부여</span><br/><br/>
										메뉴 URI<br/><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="" /><br>
										메뉴명<br/><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="" maxlength="20" /><br>
										메뉴코드<br/><input type="text" name="menuCd" class="infoArea w50per mb5" placeholder="메뉴코드 입력(OOO_OOO_OOO_OOO_OOO)" value="" maxlength="19" />
									</div>
									<span class="fontNomal red ml5"></span>
								</td>
							</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>
		<div class="tac mt20">
			<a href="#" onclick="addMenuFrmReset(); return false;" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">취소</span></a>
			<a href="#" onclick="insertMenu(); return false;" class="icoBtn wd115 bg_blue2 ico_write"><span class="white">등록</span></a>
		</div>
	</div>
</form>















<script>
	$(document).ready(function() {
		//메뉴수정
		$(document).on("click", ".menuModify", function(){
			try {
				var appCd		= $(this).closest("tr").attr("appCd");
				var menuCd		= $(this).closest("tr").attr("menuCd");
				var menuDepth	= $(this).closest("tr").attr("menuDepth");
				var useYn		= $(this).closest("tr").attr("useYn");
				var menuType	= $(this).closest("tr").attr("menuType");
				var viewYn		= $(this).closest("tr").attr("viewYn");
				var editYn		= $(this).closest("tr").attr("editYn");

				$.ajax({
					type:"post",
					url:"/menu/selectMenuListHierarchyJson.do",
					header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
					dataType:"json",
					traditional:true,
					data:{ 
						"appCd"		:	appCd,
						"menuCd"	:	menuCd,
						"menuDepth"	:	menuDepth,
						"useYn"		:	useYn,
						"menuType"	:	menuType,
						"viewYn"	:	viewYn,
						"editYn"	:	editYn
					},
					beforeSend : function() {
						//form reset()
						$("#modifyMenuFrm")[0].reset();
						//reset되버린 메뉴depth 원복
						$("#modifyMenuMenuDepth").val(menuDepth);
						//reset되버린 appCd 원복
						$("#modifyMenuAppCd").val(appCd);
						//reset되버린 menuCd 원복
						$("#modifyMenuMenuCd").val(menuCd);
						//각 modifyMenuDepthTr의 하위 app_cd 및 menu_cd 출력부분 문자열 삭제
						$(".modifyMenuDepthTr span.fontNomal").text("");
						//shwMsgBox();
					},
					success : function(data, status, xhr) {
						var targetTbody = $("#modifyMenuFrmInnerDiv tbody").eq(0);

						console.log(data.menuListHierarchy);
						//step0 : tbody 초기화
						targetTbody.empty();

						//step1 : 메뉴 단계 TR 생성 및 depth밸류 SET
						targetTbody.append('<tr><th class="tal">메뉴 단계</th><td colspan="3"><select name="" disabled="disabled" class="w50per disable"><option value="">'+(Number(data.menuDepth)+1)+'단계</option></select></td></tr>');

						//step2 : 메뉴 구분 SET
						var menuTypeTr = '';
						menuTypeTr += '<tr><th class="tal">메뉴 구분 <span class="red">*</span></th><td colspan="3"><select name="menuType" class="w50per">';
						if (data.menuType == 'USR') {
							menuTypeTr += '<option value="USR" selected>사용자화면</option><option value="ADM">관리자화면</option>';
						} else if (data.menuType == 'ADM') {
							menuTypeTr += '<option value="USR">사용자화면</option><option value="ADM" selected>관리자화면</option>';
						}
						menuTypeTr += '</select></td></tr>';
						targetTbody.append(menuTypeTr);

						//step3 : appCd ~ 5depth TR 생성
						$.each(data.menuListHierarchy, function(index, value) {
							//선택 option만 출력
							if (value.MENU_DEPTH != data.menuDepth) {
								targetTbody.append('<tr><th class="tal">'+(Number(value.MENU_DEPTH)+1)+'단계</th><td colspan="3"><select name="" disabled="disabled" class="w50per disable"><option value="">'+value.MENU_NM+'</option></select><span class="fontNomal red ml5">'+value.MENU_CD+'</span></td></tr>');
							//직접입력 TR 출력
							} else {
								//app일때
								if (value.MENU_DEPTH == 0) {
									//targetTbody.append('<tr><th class="tal">1단계</th><td colspan="3"><div><div class="t_inner01" ' + (data.useYn == 'N' ? ' style="visibility:hidden;"' : '') + '><label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"'+(value.VIEW_YN == 'Y' ? ' checked':'')+(value.VIEW_YN == 'N' ? ' disabled':'')+ '> view</label>&nbsp; / &nbsp;<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"'+(value.EDIT_YN == 'Y' ? ' checked':'')+(value.EDIT_YN == 'N' ? ' disabled':'')+'> edit</label></div><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="'+(nvl(value.MENU_URL,''))+'" /><br><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="'+value.MENU_NM+'" maxlength="20" /><br><input type="text" name="menuCd" class="infoArea w50per mb5 disable" disabled="disabled" value="'+value.APP_CD+'" maxlength="19" /></div></td></tr>');
									//수정화면에서 YN과 상관없이 disabled을 설정하면 안된다. 일단 다 풀어두고, 유효성검사에서만 체크한다
									targetTbody.append('<tr><th class="tal">1단계</th><td colspan="3"><div><div class="t_inner01" ' + (data.useYn == 'N' ? ' style="visibility:hidden;"' : '') + '><label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"'+(value.VIEW_YN == 'Y' ? ' checked':'')+ '> view</label>&nbsp; / &nbsp;<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"'+(value.EDIT_YN == 'Y' ? ' checked':'')+'> edit</label></div><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="'+(nvl(value.MENU_URL,''))+'" /><br><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="'+value.MENU_NM+'" maxlength="20" /><br><input type="text" name="menuCd" class="infoArea w50per mb5 disable" disabled="disabled" value="'+value.APP_CD+'" maxlength="19" /></div></td></tr>');
								//1depth ~ 5depth 일때
								} else {
									//targetTbody.append('<tr><th class="tal">'+(Number(value.MENU_DEPTH)+1)+'단계</th><td colspan="3"><div><div class="t_inner01" ' + (data.useYn == 'N' ? ' style="visibility:hidden;"' : '') + '><label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"'+(value.VIEW_YN == 'Y' ? ' checked':'')+(value.VIEW_YN == 'N' ? ' disabled':'')+'> view</label>&nbsp; / &nbsp;<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"'+(value.EDIT_YN == 'Y' ? ' checked':'')+(value.EDIT_YN == 'N' ? ' disabled':'')+'> edit</label></div><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="'+(nvl(value.MENU_URL,''))+'" /><br><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="'+value.MENU_NM+'" maxlength="20" /><br><input type="text" name="menuCd" class="infoArea w50per mb5 disable" disabled="disabled" value="'+value.MENU_CD+'" maxlength="19" /></div></td></tr>');
									//수정화면에서 YN과 상관없이 disabled을 설정하면 안된다. 일단 다 풀어두고, 유효성검사에서만 체크한다
									targetTbody.append('<tr><th class="tal">'+(Number(value.MENU_DEPTH)+1)+'단계</th><td colspan="3"><div><div class="t_inner01" ' + (data.useYn == 'N' ? ' style="visibility:hidden;"' : '') + '><label class="pop_ck_st01"><input type="checkbox" name="viewYn" value="Y"'+(value.VIEW_YN == 'Y' ? ' checked':'')+'> view</label>&nbsp; / &nbsp;<label class="pop_ck_st01"><input type="checkbox" name="editYn" value="Y"'+(value.EDIT_YN == 'Y' ? ' checked':'')+'> edit</label></div><input type="text" name="menuUrl" class="infoArea w100per mb5" placeholder="메뉴경로 입력(/board/list.do)" value="'+(nvl(value.MENU_URL,''))+'" /><br><input type="text" name="menuNm" class="infoArea w100per mb5" placeholder="메뉴명 입력(20자)" value="'+value.MENU_NM+'" maxlength="20" /><br><input type="text" name="menuCd" class="infoArea w50per mb5 disable" disabled="disabled" value="'+value.MENU_CD+'" maxlength="19" /></div></td></tr>');
								}
							}
						});

						//step4 : 메뉴 사용여부에 따라 활성/비활성 버튼 노출
						if (data.useYn == 'Y') {
							//비활성버튼 노출
							$(".ynActiveBtn").hide();
							//통합권한관리와 통합권한관리>관리자관리,메뉴관리는 비활성버튼 자체를 아예 안보여준다. 20200914 전상현
							if ( (appCd=='itg_authmgr' && (menuCd=='000_000_000_000_000'||menuCd=='001_000_000_000_000'||menuCd=='004_000_000_000_000')) == false ) {
								$("#useYnInactive").show();
							}
						} else {
							//활성버튼 노출
							$(".ynActiveBtn").hide();
							$("#useYnActive").show();
						}
					},
					error : function(xhr, status, error) {
						if (xhr.status == 991) {
							location.href = '/common/login.jsp';
						}
					},
					complete : function() {
						//hdnMsgBox();
					}
				});
				$(".mask2").fadeIn();
				openPop('layer','modifyMenuLayer');
			} catch(e) {
				console.log(e);
			} finally {
				return false;	//anchor 기본 이벤트 차단
			}
		});
	});

	//메뉴입력 취소버튼 누를시에 form전체 리셋
	function modifyMenuFrmReset() {
		if (confirm('작성하신 내용이 모두 리셋됩니다. 창을 닫으시겠습니까?')) {
			$("#modifyMenuFrm")[0].reset();	//※[0]을 해줘야, js자체 메소드인 reset()을 사용할수 있음
			$(".ynActiveBtn").hide();		//활성,비활성버튼 모두 hide
			//레이어 닫기
			closePop('layer','modifyMenuLayer');
		}
	}

	//메뉴수정 Action
	function updateMenu() {
		if ($("#modifyMenuFrm input[name='viewYn']").eq(0).prop("checked")==false && $("#modifyMenuFrm input[name='editYn']").eq(0).prop("checked")==false) {
			alert('view 또는 edit 최소 1개는 체크되어야 합니다.');
			return false;
		}
		if (confirm('수정하신 메뉴를 저장하시겠습니까?')) {
			var appCd		= $("#modifyMenuAppCd").val();
			var menuCd		= $("#modifyMenuMenuCd").val();
			var menuDepth	= $("#modifyMenuMenuDepth").val();
			var menuUrl		= $.trim($("#modifyMenuFrmInnerDiv input[name='menuUrl']").eq(0).val());
			var menuNm		= $.trim($("#modifyMenuFrmInnerDiv input[name='menuNm']").eq(0).val());
			var menuType	= $("#modifyMenuFrmInnerDiv select[name='menuType']").eq(0).val();
			var viewYn		= $.trim($("#modifyMenuFrmInnerDiv input:checkbox[name='viewYn']:checked").eq(0).val());
			if (viewYn=='') { viewYn = 'N'; }
			var editYn		= $.trim($("#modifyMenuFrmInnerDiv input:checkbox[name='editYn']:checked").eq(0).val());
			if (editYn=='') { editYn = 'N'; }

			//ajax로 메뉴정보 저장...
			$.ajax({
				type:"post",
				url:"/menu/updateMenuJson.do",
				header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
				dataType:"json",
				traditional:true,
				data:{ 
					"appCd"			: appCd,
					"menuCd"		: menuCd,
					"menuDepth"		: menuDepth,
					"menuUrl"		: menuUrl,
					"menuNm"		: menuNm,
					"menuType"		: menuType,
					"viewYn"		: viewYn,
					"editYn"		: editYn
				},
				beforeSend : function() {
					//shwMsgBox();
				},
				success : function(data, status, xhr) {
					if (data.RESULT == 'ERROR') {
						alert('메뉴 수정 에러!');
					} else {
						alert('메뉴가 정상적으로 수정되었습니다.');
						$("#menuSearchFrm").submit();
					}
				},
				error : function(xhr, status, error) {
					if (xhr.status == 991) {
						location.href = '/common/login.jsp';
					}
				},
				complete : function() {
					//hdnMsgBox();$(".mask2").fadeIn();
				}
			});

			//레이어 닫기
			closePop('layer','modifyMenuLayer');
		}
	}

	//메뉴 활성/비활성
	function useYnUpdate(useYn) {
		var ynNm = '';
		if (useYn == 'Y') {
			ynNm = '활성';
		} else if (useYn == 'N') {
			ynNm = '비활성';
		}
		if (confirm('하위메뉴 및 메뉴별 권한정보들도 모두 '+ynNm+' 처리됩니다.\n선택하신 메뉴를 '+ynNm+'처리 하시겠습니까?')) {
			var appCd = $("#modifyMenuAppCd").val();
			var menuCd = $("#modifyMenuMenuCd").val();
			var menuDepth = $("#modifyMenuMenuDepth").val();
			var menuCdPrefix = '';
			if (menuDepth == 0) {
				menuCdPrefix = '000_000_000_000_000';
			} else {
				if (menuDepth == 1) {
					menuCdPrefix = menuCd.substr(0,4);
				}
				if (menuDepth == 2) {
					menuCdPrefix = menuCd.substr(0,8);
				}
				if (menuDepth == 3) {
					menuCdPrefix = menuCd.substr(0,12);
				}
				if (menuDepth == 4) {
					menuCdPrefix = menuCd.substr(0,16);
				}
				if (menuDepth == 5) {
					menuCdPrefix = menuCd;
				}
			}

			$.ajax({
				type:"post",
				url:"/menu/useYnUpdateJson.do",
				header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
				dataType:"json",
				traditional:true,
				data:{ 
					"appCd"				: appCd,
					"menuCdPrefix"		: menuCdPrefix,
					"useYn"				: useYn
				},
				beforeSend : function() {
					//shwMsgBox();
				},
				success : function(data, status, xhr) {
					if (data.RESULT == 'ERROR') {
						alert('메뉴 '+ynNm+' 에러!');
					} else {
						alert('메뉴가 정상적으로 '+ynNm+' 처리되었습니다.');
						$("#menuSearchFrm").submit();
					}
				},
				error : function(xhr, status, error) {
					if (xhr.status == 991) {
						location.href = '/common/login.jsp';
					}
				},
				complete : function() {
					//hdnMsgBox();$(".mask2").fadeIn();
				}
			});
			//레이어 닫기
			closePop('layer','modifyMenuLayer');
		}
	}
</script>
<form name="modifyMenuFrm" id="modifyMenuFrm" action="" method="post">
	<input type="hidden" id="modifyMenuMenuDepth" value="" />
	<input type="hidden" id="modifyMenuAppCd" value="" />
	<input type="hidden" id="modifyMenuMenuCd" value="" />
	<div class="wrd_popup" id="modifyMenuLayer">
		<div class="wrd_popup_top">
			<h4>메뉴수정</h4>
			<a href="#" title="닫기" onclick="modifyMenuFrmReset(); return false;">닫기</a>
		</div>
		<div class="wrd_popup_con">
			<div class="wrd_data">
				<div class="wrd_data_tbl">
					<div class="wrd_data_tbl_iiner" id="modifyMenuFrmInnerDiv">
						<table>
							<colgroup>
								<col width="16%">
								<col width="">
								<col width="16%">
								<col width="">
							</colgroup>
							<tbody class="view_tbl">
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>
		<div class="tac mt20">
			<a href="#" onclick="modifyMenuFrmReset(); return false;" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">취소</span></a>
			<a href="#" onclick="updateMenu(); return false;" class="icoBtn wd115 bg_blue2 ico_write"><span class="white">저장</span></a>
			<a id="useYnInactive" style="display:none;" href="#" onclick="useYnUpdate('N'); return false;" class="ynActiveBtn normalBtn wd115 bg_blue2 ml50"><span class="white">비활성</span></a>
			<a id="useYnActive" style="display:none;" href="#" onclick="useYnUpdate('Y'); return false;" class="ynActiveBtn normalBtn wd115 bg_blue2 ml50"><span class="white">활성</span></a>
		</div>
	</div>
</form>

<c:import url="../itg_bottom.jsp"/>
</body>
</html>