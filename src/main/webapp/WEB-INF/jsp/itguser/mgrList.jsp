<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%><%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%@ include file="/WEB-INF/jsp/itg_head.jsp" %>

<style>
.mapped {
	text-decoration:underline;
	font-weight:bold;
}
</style>

	<script type="text/javascript">
		/*신규등록 - 사용안함*/
		function popUpModiCode4(){
			$(".mask2").fadeIn();
			// openPop('layer','popupShowScript');
			openPop('layer','aihubData_Write_re4');
		}

		//페이지 이동
		function fnPageMove(page){
			$("#pageNo").val(page);
			$("#userSearchFrm").prop("action", "/user/mgrList.do");
			$("#userSearchFrm").submit();
		}
		
		//각 depth별 메뉴가 6개를 초과할 경우, scroll_overset 클래스를 부여해야 한다.
		function scrollOverset() {
			var menuDivArr = $("#wrd_depth_box").find("div.wrd_data_tbl");
			var trLen = 0;
			$.each(menuDivArr, function(index) {
				//console.log("#" + $(this).attr("id") + " : " + $(this).find("tbody.dataList tr").length);
				trLen = $(this).find("tbody.dataList tr").length;
				if (trLen > 6) {
					$(this).find("div.wrd_data_tbl_iiner").addClass("scroll_overset");
				} else {
					$(this).find("div.wrd_data_tbl_iiner").removeClass("scroll_overset");
				}
			});			
		}

		$(document).ready(function() {
			//검색어 포커싱
			$("#searchWord").focus();
			//검색항목 변경시에도 검색어 포커싱
			$("#searchComNm").change(function(){
				$("#searchWord").focus();
			});
			
			scrollOverset();

			//사용자동기화
			$("#userSync").click(function(){
				if (confirm('사용자동기화를 수행하시겠습니까?')) {
					$.ajax({
						type:"post",
						url:"/user/userSyncJson.do",
						header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
						dataType:"json",
						beforeSend : function() {
							$(".mask2").fadeIn();
							shwMsgBox();
						},
						complete : function() {
							hdnMsgBox();
							$(".mask2").fadeOut();
						},
						success : function(data, status, xhr) {
							if (data.RESULT == 'OK') {
								alert("사용자동기화가 정상 수행되었습니다.");
								$("#userSearchFrm").submit();
							} else {
								alert("사용자동기화를 실패하였습니다.");
							}
						},
						error : function(xhr, status, error) {
							if (xhr.status == 991) {
								alert("세션이 종료되었습니다.\n다시 로그인 해주시기 바랍니다.");
								location.href = '/common/login.jsp';
							}
						}
					});
				}
			});
			
			//CSV 다운로드
			$("#csvDownload").click(function(){
				try {
					let frmJsonData = $("#userSearchFrm").serializeObject();
					let sUrl = "<c:url value='/user/downloadMgrCsv.do'/>";
				    gfn_csvDownload(sUrl, frmJsonData);
				    return;					
				} catch(e) {
					console.log(e);
				} finally {
					return false;	//anchor 기본 이벤트 차단
				}
			});

			//헤더정렬 클릭
			$(".sort_link").click(function(){
				var $link = $(this).children('.sort');
				$('.sort').each(function(){
					if( $link.attr('id') != $(this).attr('id') ){
						$(this).removeClass('asc').removeClass('desc');
					}
				});
	   			document.userSearchFrm.colNm.value = $link.attr('id');
	   			if($link.hasClass('desc')){
	   				$link.attr('class','sort asc');
	   				document.userSearchFrm.sorting.value = 'asc';
	   			}else{
	   				$link.attr('class','sort desc');
	   				document.userSearchFrm.sorting.value = 'desc';
	   			}
				$("#userSearchFrm").prop("action", "/user/mgrList.do");
				$("#userSearchFrm").submit();
	   		});

			//권한추가 :  및 appCdBtns안에 권한있는 하늘색 버튼들만 나열
			$(".addMenuAuth").click(function(){
				var userComDis	= $(this).closest("tr").attr("userComDis");
				var userDeptNm	= $(this).closest("tr").attr("userDeptNm");
				var userNm		= $(this).closest("tr").attr("userNm");
				var userId		= $(this).closest("tr").attr("userId");
				var grpId		= $(this).closest("tr").attr("grpId");

				//사용자목록 TR active클래스 초기화후 내가 선택한 추가버튼의 TR을 active
				$("#userListTbody").find("tr").removeClass("active");
				$(this).closest("tr").addClass("active");

				//선택하신 OO회원의 ~ 텍스트 출력
				var userInfoHtml = "";
				if (grpId > 0) {
					userInfoHtml = userNm + "(" + grpId + ")";
				} else {
					userInfoHtml = userComDis + " " + userDeptNm + " " + userNm + "(" + userId + ")";					
				}
				userInfoHtml = '선택하신 <span class="wrd_depth_title_BG01">' + userInfoHtml + '</span> 의 권한';
				$("#userInfoTd").html(userInfoHtml);

				//로그인한 사용자의 권한이 있는 app버튼들 show
				$("#appCdBtns a").removeClass("red");	//red 클래스 삭제 (아무것도 선택되지 않은 상태)
				$("#appCdBtns").show();
				$("#appCdBtns").closest("tr")
					.attr("userComDis",userComDis)
					.attr("userDeptNm",userDeptNm)
					.attr("userNm",userNm)
					.attr("userId",userId)
					.attr("grpId",grpId)

				//세부 메뉴별 권한(menuAuthDiv) hide
				$("#menuAuthDiv").hide();

				return false;
			});
/*
			//app선택
			$(document).on("click", ".appSelect", function(){
				var appCd		= $(this).attr("appCd");
				var userComDis	= $(this).closest("tr").attr("userComDis");
				var userDeptNm	= $(this).closest("tr").attr("userDeptNm");
				var userNm		= $(this).closest("tr").attr("userNm");
				var userId		= $(this).closest("tr").attr("userId");
				if (!(userId)) { userId = $("#searchUserId").val(); }
				var grpId		= $(this).closest("tr").attr("grpId");
				if (!(grpId)) { grpId = $("#searchGrpId").val(); }
				$("#searchAppCd").val(appCd);
				$("#searchUserId").val(userId);
				$("#searchGrpId").val(grpId);
				$("#userSearchFrm").prop("action", "/user/mgrList.do");
				$("#userSearchFrm").submit();
			});
*/
			//권한Lv 멀티변경
			$(".allSelectLv").change(function(){
				var selectedLv = $(this).val();
				if (selectedLv != '') {
					var targetSelObj = $(this).closest(".wrd_data_tbl").find(".wrd_data_tbl_iiner").eq(1).find("select");
					targetSelObj.each(function(){
						$(this).val(selectedLv).prop("selected", true);
					});
				}
	   		});

			//사용자목록에서 특정사용자 클릭
			$(document).on("click", "#userListTbody td", function(){
				var userComDis	= $(this).closest("tr").attr("userComDis");
				var userDeptNm	= $(this).closest("tr").attr("userDeptNm");
				var userNm		= $(this).closest("tr").attr("userNm");
				var userId		= $(this).closest("tr").attr("userId");
				if (!(userId)) { userId = $("#searchUserId").val(); }
				if (!(!(userId))) {
					$("#searchUserId").val(userId);
					$("#userSearchFrm").prop("action", "/user/mgrList.do");
					$("#userSearchFrm").submit();
				}
			});

			//SuperAdmin 체크시 모든 체크박스를 강제로 checked 및 disabled 처리
			//SuperAdmin 체크해제시 원래DB에서 가져온 값으로 환원
			$(document).on("click", "#isSuperMgr", function(){
				var flag = $(this).prop("checked");
				if (flag == true) {
					$("#admChkDiv input:checkbox[name='tmpAdmYn']").each(function(){
						$(this).parent().addClass("on");
						$(this).parent().css("cursor","default");
						$(this).parent().find("input[name='admYn']").eq(0).val("Y");
						$(this).prop("checked", true);
						$(this).prop("disabled", true);
					});
				} else {
					$("#userSm").empty().append($("#userSmOrg").html());
					$("#admSm").empty().append($("#admSmOrg").html());
					$("#admChkDiv input:checkbox[name='tmpAdmYn']").each(function(){
						//통합권한관리자는 활성화되면 안된다.
						if ($(this).parent().find("input[name='appCd']").eq(0).val() != 'itg_authmgr') {
							$(this).parent().css("cursor","pointer");
							$(this).prop("disabled", false);
						} else {
							$(this).parent().removeClass("on");
							$(this).parent().css("cursor","default");
							$(this).prop("checked", false);
							$(this).prop("disabled", true);
						}
					});
				}

			});

			// SR popup radio button 클릭 시 
			$('#popHistReg').on('click', 'input[name=authType]', function(){
				var radioValue = $(this).val();
				var srNoText = "";
				if (radioValue == 'authTypeMail') {
					$('#updDesc').focus();
					srNoText = "MAIL"
				} else if (radioValue == 'authTypeOthers') {
					$('#updDesc').focus();
					srNoText = "OTHERS"
				} else {
					$('#srNo').focus();
				}
				$('#srNo').val(srNoText);
				$('#srNo').prop('readonly', radioValue != 'authTypeSR');
			});
		});


		

		//검색
		function userSearch() {
			try {
				var searchComNm = $("#searchComNm").val();
				var trimSearchWord = $.trim($("#searchWord").val());
				if (trimSearchWord=='' && searchComNm != 'APPMGR') {	//시스템관리자로 검색시엔 검색어가 없어도 검색되어야 한다.
					alert('사용자명/행번/부서명을 입력하세요.');
					$("#searchWord").focus();
					return false;
				} else if (isExistSpecialChar(trimSearchWord)) {
					alert('검색어에 특수문자를 사용할수 없습니다.');
					$("#searchWord").focus();
					return false;
				}
				$("#searchWord").val(trimSearchWord);
				$("#pageNo").val('1');
				$("#searchUserId").val('');
				$("#searchGrpId").val('');
				$("#userSearchFrm").prop("action", "/user/mgrList.do");
				$("#userSearchFrm").submit();
			} catch (e) {
				console.log(e);
				return false;
			}
			//shwMsgBox();
			return true;
		}

		//저장
		function mergeMenuAuth() {
			var srNoText = $('#srNo').val();
			if (!srNoText) {
				alert("SR 번호 입력은 필수입니다.");
				$('#srNo').focus();
				return;
			} else if (isSpace(srNoText) || isExistSpecialChar(srNoText)) {
				alert("공백이나 특수문자는 SR 번호에 포함될 수 없습니다.");
				$('#srNo').focus();
				return;
			}
			if(confirm("각 메뉴별 권한을 저장하시겠습니까?")){
				url = "/user/mergeAdmYn.do";
				if ($("#isSuperMgr").is(":checked")) {
					$("#userType").val("SS");
				} else {
					if ($("#admChkDiv input:checkbox[name='tmpAdmYn']:checked").length > 0) {
						$("#userType").val("SM");						
					} else {
						$("#userType").val("UR");
					}
				}
				$("#menuAuthMergeUserId").val($("#searchUserId").val());
				$("#menuAuthMergeGrpId").val($("#searchGrpId").val());
				$("#menuAuthMergeSrNo").val($("#srNo").val());
				$("#menuAuthMergeUpdDesc").val($("#updDesc").val());
				$("#menuAuthMergeFrm input:checkbox[name='tmpAdmYn']").each(function(){
					if( $(this).is(":checked") == true ){
						$(this).parent().find("input[name='admYn']").eq(0).val("Y");
					} else {
						$(this).parent().find("input[name='admYn']").eq(0).val("N");
					}
				});
				var queryString = $("#menuAuthMergeFrm").serialize();
				$.ajax({
					type:"post",
					url:url,
					header:{"Content-Type":"application/x-www-from-urlencoded;charset=UTF-8"},
					dataType:"json",
					data:queryString,
					success : function(data, status, xhr) {
						if (data.RESULT == 'OK') {
							alert("저장되었습니다.");
							$("#userSearchFrm").submit();
						} else {
							alert("저장에 실패하였습니다.");
						}
					},
					error : function(xhr, status, error) {
						if (xhr.status == 991) {
							alert("세션이 종료되었습니다.\n다시 로그인 해주시기 바랍니다.");
							location.href = '/common/login.jsp';
						}
					}
				});
			}
		}

		//SR입력 팝업
		function fnOpenUpdHist() {
			$(".mask2").fadeIn();
			$("#popHistReg").css('display','block');
			$('#authTypeSR').prop('checked', true);
			$('#srNo').removeAttr('readonly');
			$('#srNo').focus();
		}

		//팝업 닫기
		function closePopup(id){
			$(".mask2").fadeOut();
			$("#"+id).css('display','none');
			$('#srNo').val('');
			$('#updDesc').val('');
		}

		// 공백 체크
		function isSpace(str) {
			return str.search(/\s/) != -1 ? true : false;
		}

		// 특수문자 체크
		function isExistSpecialChar(str) {
			var regExp = /[\{\}\[\]\/?.,;:|\)*~`!^\-+<>@\#$%&\\\=\(\'\"]/gi;
			return (regExp.test(str));
		}

		// 글자 수 제한 체크
		function chkWord(obj, max) {
			var str = obj.value;
			var max_length = max;
			var total_byte = 0;
			var one_char = "";

			for (var i = 0; i < str.length; i++) {
				// 한글자 추출
				one_char = str.charCodeAt(i); // 한글이면 charCode 값 128 이상
				(one_char > 128) ? total_byte += 2 : total_byte++;
				if (total_byte > max_length) {
					alert("SR 번호는 20byte를 초과할 수 없습니다.");
					obj.value = str.substr(0, i);
					$('#srNo').focus();
					break;
				}
			}

			obj.focus();
		}
		
	</script>
</head>

<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>

<div class="wrd_content">

	<form id="userSearchFrm" name="userSearchFrm" action="/user/mgrList.do" method="POST">
	<input type="hidden" id="pageNo" name="pageNo" value="<c:out value="${userVO.pageNo}" />"/>
	<input type="hidden" id="searchUserId" name="searchUserId" value="<c:out value="${userVO.searchUserId}" />" />
	<input type="hidden" id="searchGrpId" name="searchGrpId" value="<c:out value="${userVO.searchGrpId}" />" />
	<input type="hidden" name="colNm" value="<c:out value="${userVO.colNm}" />" />
	<input type="hidden" name="sorting" value="<c:out value="${userVO.sorting}" />" />	
	<div class="wrd_search AIHUB_Admin_Search">
		<div class="wrd_search_detail1 AIHUB_Admin_Search_inner">
			<div class="chkList">
				<div class="wrd_SearchArea_T in_block">
					<label class="sel wd150 padNo txt16">
						<select class="selectpicker form-control in_block" id="searchComNm" name="searchComNm" >
							<option value="USERNM"<c:if test="${userVO.searchComNm eq 'USERNM'}"> selected</c:if>>사용자명</option>
							<option value="UESRID"<c:if test="${userVO.searchComNm eq 'UESRID'}"> selected</c:if>>행번</option>
							<option value="DEPTNM"<c:if test="${userVO.searchComNm eq 'DEPTNM'}"> selected</c:if>>부서명</option>
						</select>
					</label>
					<div class="AIHUB_input_box">
						<input class="AIHUB_input_txt" type="text" placeholder="사용자명 / 행번 / 부서명으로 검색합니다." id="searchWord" name="searchWord" value="${userVO.searchWord}" />
					</div>
					<div class="AIHUB_btn_box">
						<button type="submit" class="searchBtn" onclick="userSearch();return false;">검색</button>
					</div>
				</div>
			</div>
		</div>
	</div>
	</form>


	<div class="wrd_data pb10 dp_table">

		<div class="wrd_data_top dp_tablerow">
			<h3>관리자 관리</h3>
			<div class="wrd_data_top_right dp_tablecell" style="position: inherit;text-align: right;">
				<a href="#" class="normalBtn bg_blue2 wd130" id="userSync">사용자동기화</a>
				<a href="#" class="icoBtn wd130 bor_green ico_download" id="csvDownload"><span class="green">다운로드</span></a>
			</div>
		</div>
<c:choose>
	<c:when test="${userVO.searchComNm eq 'USERNM'}">	<c:set var="searchComNmNm" value="사용자명" />		</c:when>
	<c:when test="${userVO.searchComNm eq 'UESRID'}">	<c:set var="searchComNmNm" value="행번" />			</c:when>
	<c:when test="${userVO.searchComNm eq 'DEPTNM'}">	<c:set var="searchComNmNm" value="부서명" />		</c:when>
</c:choose>	
		<div class="wrd_data_top dp_tablerow">
<c:choose>
	<c:when test="${!empty fn:trim(userVO.searchWord)}">
			<h3><span class="h3_title_sub pd0"><span class="pd0">${searchComNmNm} &gt; "${userVO.searchWord}"</span>검색 결과</span> <span id="totCnt" class="ml5 "><b>${totCnt}</b> 건</span></h3>
	</c:when>
	<c:otherwise>
			<h3><span class="h3_title_sub pd0"><span class="pd0">관리자만 출력</span></span> <span id="totCnt" class="ml5 "><b>${totCnt}</b> 건</span></h3>
			<!-- <span class="h3_title_sub"><span>검색조건 없음</span></span> -->
	</c:otherwise>
</c:choose>	

<c:if test="${searchUserMap['USER_ID'] ne null && searchUserMap['USER_ID'] ne ''}">
			<div class="wrd_data_top_right dp_tablecell wrd_data_right_txtst">
				선택하신 <span class="wrd_depth_title_BG01">${searchUserMap['USER_COM_DIS']} ${searchUserMap['USER_DEPT_NM']} "${searchUserMap['USER_NM']}(${searchUserMap['USER_ID']}) 님"</span>의 권한 &nbsp;&nbsp;&nbsp; <label class="mr5 pointer"> <span class="red"> <input type="checkbox" id="isSuperMgr" value="SS" <c:if test="${searchUserMap['USER_TYPE'] eq 'SS'}"> checked</c:if>/> SuperAdmin</span> </label>
			</div>
</c:if>
		</div>

		<div class="wrd_60per dp_tablecell">
			<div class="wrd_data_tbl">
				<div class="wrd_data_tbl_iiner wdt_ck" >
					<table id="metaTblListHeader" class="bor_BNo">
						<colgroup>
							<col width="18%">
							<col width="%">
							<col width="15%">
							<col width="20%">
							<col width="23%">
						</colgroup>
						<thead>
						<tr>
							<th>
								<a href="#" class="sort_link">소속<span id="USER_COM_DIS" class="sort<c:if test="${userVO.colNm eq 'USER_COM_DIS'}"> ${userVO.sorting}</c:if>"></span></a>
							</th>
							<th>
								<a href="#" class="sort_link">부서명<span id="USER_DEPT_NM" class="sort<c:if test="${userVO.colNm eq 'USER_DEPT_NM'}"> ${userVO.sorting}</c:if>"></span></a>
							</th>
							<th>
								<a href="#" class="sort_link">사용자명<span id="USER_NM" class="sort<c:if test="${userVO.colNm eq 'USER_NM'}"> ${userVO.sorting}</c:if>"></span></a>
							</th>
							<th>행번</th>
							<th>권한</th>
						</tr>
						</thead>
					</table>
				</div>
				<div class="wrd_data_tbl_iiner scroll line10 user_list" style="min-height: 390px;">
					<table id="metaTblListTable" class="bor_TNo">
						<colgroup>
							<col width="18%">
							<col width="%">
							<col width="15%">
							<col width="20%">
							<col width="23%">
						</colgroup>
						<tbody class="dataList blue_ver depth_tbody02" id="userListTbody">

					<c:forEach var="userList" items="${userList}" varStatus="status">
						<tr userComDis="${userList.USER_COM_DIS}" userDeptNm="${userList.USER_DEPT_NM}" userNm="${userList.USER_NM}" userId="${userList.USER_ID}" grpId="${userList.GRP_ID}"<c:if test="${userVO.searchUserId eq userList.USER_ID}"> class="active"</c:if><c:if test="${userVO.searchUserId eq '' and userVO.searchGrpId eq userList.GRP_ID}"> class="active"</c:if>>
							<td class="tac">${userList.USER_COM_DIS}</td>
							<td class="tac"><span title="${userList.USER_DEPT_CD}">${userList.USER_DEPT_NM}</span></td>
							<td class="tac">${userList.USER_NM}</td>
							<td class="tac">
								<c:if test="${userList.USER_ID != null}">${userList.USER_ID}</c:if>
							</td>
							<td class="tac appBtns">${userList.USER_TYPE}</td>						
						</tr>
					</c:forEach>
						</tbody>
					</table>
				</div>

				<c:if test="${totCnt > 0 }">
				<div class="paging" id="paging">
					<a href="javascript:fnPageMove(${pageInfo.firstPageNo })" class="fst"><span>처음</span>&nbsp;</a>
					<a href="javascript:fnPageMove(${pageInfo.prevPageNo })" class="prev"><span>이전</span>&nbsp;</a>
					<c:forEach var ="i" begin="${pageInfo.startPageNo }" end="${pageInfo.endPageNo }" step="1" >
						<c:choose>
							<c:when test="${i eq pageInfo.pageNo}">
								<a href="javascript:fnPageMove(${i})" class="on">${i}</a>
							</c:when>
							<c:otherwise>
								<a href="javascript:fnPageMove(${i})">${i}</a>
							</c:otherwise>
						</c:choose>
					</c:forEach>
					<a href="javascript:fnPageMove(${pageInfo.nextPageNo })" class="next"><span>다음</span>&nbsp;</a>
					<a href="javascript:fnPageMove(${pageInfo.finalPageNo })" class="last"><span>마지막</span>&nbsp;</a>
				</div>
				</c:if>
			</div>
		</div>




<c:choose>
	<c:when test="${fn:length(menuAuthListOuterJoin) > 0}">

		<ul id="userSmOrg" style="display:none;">
		<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
			<c:if test="${menuAuth.MENU_DEPTH eq 0 && menuAuth.MENU_TYPE eq 'USR'}">
				<c:choose>
					<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
			<li>
				<label class="on" style="cursor:default;">
					<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
					<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
					<input type="hidden" name="admYn" value="Y"/>
					<input type="checkbox" name="tmpAdmYn" value="Y" checked disabled />
					<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
					<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>					
					&emsp;${menuAuth.MENU_NM}
				</label>
			</li>					
					</c:when>		
					<c:otherwise>
			<li>
				<label <c:if test="${menuAuth.ADM_YN eq 'Y'}">class="on"</c:if>>
					<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
					<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
					<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}"/>
					<input type="checkbox" name="tmpAdmYn" value="Y" <c:if test="${menuAuth.ADM_YN eq 'Y'}">checked</c:if>/>
					<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
					<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>					
					&emsp;${menuAuth.MENU_NM}
				</label>
			</li>					
					</c:otherwise>
				</c:choose>
			</c:if>
		</c:forEach>
		</ul>
		<ul id="admSmOrg" style="display:none;">
		<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
			<c:if test="${menuAuth.MENU_DEPTH eq 0 && menuAuth.MENU_TYPE eq 'ADM'}">
				<c:choose>
					<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
			<li>
				<label class="on" style="cursor:default;">
					<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
					<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
					<input type="hidden" name="admYn" value="Y"/>
					<input type="checkbox" name="tmpAdmYn" value="Y" checked disabled />
					<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
					<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>					
					&emsp;${menuAuth.MENU_NM}
				</label>
			</li>				
					</c:when>		
					<c:otherwise>
						<c:choose>
							<c:when test="${menuAuth.APP_CD eq 'itg_authmgr'}">
			<li>
				<label style="cursor:default;">
					<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
					<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
					<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}"/>
					<input type="checkbox" name="tmpAdmYn" value="Y" disabled />
					<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
					<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>					
					&emsp;${menuAuth.MENU_NM}
				</label>
			</li>							
							</c:when>		
							<c:otherwise>
			<li>
				<label <c:if test="${menuAuth.ADM_YN eq 'Y'}">class="on"</c:if>>
					<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
					<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
					<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}"/>
					<input type="checkbox" name="tmpAdmYn" value="Y" <c:if test="${menuAuth.ADM_YN eq 'Y'}">checked</c:if>/>
					<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
					<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>					
					&emsp;${menuAuth.MENU_NM}
				</label>
			</li>							
							</c:otherwise>
						</c:choose>					
					</c:otherwise>
				</c:choose>		
			</c:if>
		</c:forEach>
		</ul>

		<div class="wrd_40per dp_tablecell take01">
			<div class="wrd_depth_add">
				<div class="wrd_depth_add_box" id="admChkDiv">
					<form id="menuAuthMergeFrm" name="menuAuthMergeFrm" method="POST">
					<input type="hidden" id="userType" name="userType" value="" />
					<input type="hidden" id="menuAuthMergeUserId" name="menuAuthMergeUserId" value="" />
					<input type="hidden" id="menuAuthMergeGrpId" name="menuAuthMergeGrpId" value="" />
					<input type="hidden" id="menuAuthMergeSrNo" name="menuAuthMergeSrNo" value="" />
					<input type="hidden" id="menuAuthMergeUpdDesc" name="menuAuthMergeUpdDesc" value="" />
					<div class="wrd_depth_title">사용자 화면 <span class="info_icon01">사용자 화면 권한 목록 </span></div>
					<div class="chkList chkbox">
						<ul id="userSm" class="wrd_depth_txt wrd_depth_align">
		<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
			<c:if test="${menuAuth.MENU_DEPTH eq 0 && menuAuth.MENU_TYPE eq 'USR'}">
				<c:choose>
					<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
							<li>
								<label class="on" style="cursor:default;">
									<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
									<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
									<input type="hidden" name="admYn" value="Y"/>
									<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
									<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>
									<input type="checkbox" name="tmpAdmYn" value="Y" checked disabled />
									&emsp;${menuAuth.MENU_NM}
								</label>
							</li>					
					</c:when>		
					<c:otherwise>
							<li>
								<label for="${menuAuth.APP_CD}" <c:if test="${menuAuth.ADM_YN eq 'Y'}">class="on"</c:if>>
									<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
									<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
									<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}"/>
									<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
									<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>									
									<input type="checkbox" id="${menuAuth.APP_CD}" name="tmpAdmYn" value="Y" <c:if test="${menuAuth.ADM_YN eq 'Y'}">checked</c:if>/>
									&emsp;${menuAuth.MENU_NM}
								</label>
							</li>					
					</c:otherwise>
				</c:choose>
			</c:if>
		</c:forEach>
						</ul>
					</div>
					<div class="wrd_depth_title pt20">관리자 화면 <span class="info_icon01">관리자 화면 권한 목록 </span></div>
					<div class="chkList chkbox">
						<ul id="admSm" class="wrd_depth_txt wrd_depth_align">
		<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
			<c:if test="${menuAuth.MENU_DEPTH eq 0 && menuAuth.MENU_TYPE eq 'ADM'}">
				<c:choose>
					<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
							<li>
								<label class="on" style="cursor:default;">
									<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
									<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
									<input type="hidden" name="admYn" value="Y"/>
									<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
									<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>									
									<input type="checkbox" name="tmpAdmYn" value="Y" checked disabled />
									&emsp;${menuAuth.MENU_NM}
								</label>
							</li>				
					</c:when>		
					<c:otherwise>
						<c:choose>
							<c:when test="${menuAuth.APP_CD eq 'itg_authmgr'}">
							<li>
								<label style="cursor:default;">
									<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
									<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
									<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}"/>
									<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
									<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>									
									<input type="checkbox" name="tmpAdmYn" value="Y" disabled />
									&emsp;${menuAuth.MENU_NM}
								</label>
							</li>
							</c:when>		
							<c:otherwise>
							<li>
								<label for="${menuAuth.APP_CD}" <c:if test="${menuAuth.ADM_YN eq 'Y'}">class="on"</c:if>>
									<input type="hidden" name="menuType" value="${menuAuth.MENU_TYPE}"/>
									<input type="hidden" name="appCd" value="${menuAuth.APP_CD}"/>
									<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}"/>
									<input type="hidden" name="viewYn" value="${menuAuth.VIEW_YN}"/>
									<input type="hidden" name="editYn" value="${menuAuth.EDIT_YN}"/>									
									<input type="checkbox" id="${menuAuth.APP_CD}" name="tmpAdmYn" value="Y" <c:if test="${menuAuth.ADM_YN eq 'Y'}">checked</c:if>/>
									&emsp;${menuAuth.MENU_NM}
								</label>
							</li>							
							</c:otherwise>
						</c:choose>
					</c:otherwise>
				</c:choose>		
			</c:if>
		</c:forEach>
						</ul>
					</div>
					</form>
				</div>
			</div>
		</div>
	</c:when>
	<c:otherwise>
		<div class="wrd_40per dp_tablecell take01">
			<div class="wrd_depth_add">
				<div class="wrd_depth_add_box1 active">
					<div class="ring003"> 검색 리스트를 선택하여<br>권한을 설정 하세요. </div>
				</div>
			</div>
		</div>
	</c:otherwise>
</c:choose>
	


	</div>
	<div class="tac mt20">
		<a href="/user/mgrList.do" id="btn_close" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">취소</span></a>
		<a href="#" onclick="fnOpenUpdHist();return false;" class="icoBtn wd115 bg_blue2 ico_write"><span class="white">저장</span></a>
	</div>
</div>
<%-- ############## 수정내역 레이어 팝업 ############################################################################ --%>
<div class="wrd_popup" id="popHistReg" style="top:75%;left:66.5%;width:40%;height:460px;">
		
	<div class="wrd_popup_top">
		<h4>SR 입력</h4>
		<a href="#" title="닫기" onclick="closePopup('popHistReg');">닫기</a>
	</div>
	
	<div class="wrd_popup_con" style="height:320px;">
		<div class="wrd_data">
			<div style="text-align: left;">
				<input type="radio" id="authTypeSR" name="authType" value="authTypeSR">
				<label for="authTypeSR">SR</label>&emsp;
				<input type="radio" id="authTypeMail" name="authType" value="authTypeMail">
				<label for="authTypeMail">메일</label>&emsp;
				<input type="radio" id="authTypeOthers" name="authType" value="authTypeOthers">
				<label for="authTypeOthers">기타</label>
			</div>
			<div class="wrd_data_tbl">
				<div class="wrd_data_tbl_iiner">
					<table>
						<colgroup>
							<col width="20%">
							<col width="">
						</colgroup>
						<tbody class="view_tbl">
							<tr>
								<th>변경자</th>
								<td><%=session.getAttribute("SSOID")%>
								</td>
							</tr>
							<tr>
								<th>SR 번호<span class="red">*</span></th>
								<td><input type="text" class="infoArea wd150" id="srNo" onkeyup="chkWord(this,20)"></td>
							</tr>
							<tr>
								<th>수정 내용</th>
								<td style="height:100px;">
									<textarea class="textarea h80" id="updDesc" onkeyup="chkWord(this,200)"></textarea>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
	
	<div class="tac mt20">
		<a href="#" onclick="closePopup('popHistReg');" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">닫기</span></a>
		<a href="#" onclick="mergeMenuAuth();return false;" class="icoBtn wd115 bg_blue2 ico_save"><span class="white" >저장</span></a>  
	</div>
	
</div>


<div class="mask2"></div>
<c:import url="../itg_bottom.jsp"/>
</body>
</html>