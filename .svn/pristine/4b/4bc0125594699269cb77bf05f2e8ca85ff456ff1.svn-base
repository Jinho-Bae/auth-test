<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%><%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%@ include file="/WEB-INF/jsp/itg_head.jsp" %>
<script type="text/javascript">
	$(document).ready(function() {
		// 회사명 select box 검색조건으로 유지..였으나 HTML이 로드되고 나서 실행이 되면 조건 유지가 안됨 > JSTL로 HTML에 넣음
		/*
		var userComDis = '${userVO.userComDis }';
		if (userComDis != "") {
			$('#userComDis > option[value='+userComDis+']').attr('selected', 'selected');
		}
		*/
		// 그룹상세나 신규등록에서 검색한 경우 검색어를 입력한 상태로 보여주기
		var searchWord = "${userNm }" + "${userId }" + "${userDeptNm}";
		if (searchWord != "") {
			searchSubmit();
		}
		// 부모창에서 groupUserList 가져오기
		var groupUserList = {};
		groupUserList = opener.$('#dataList input[class=userId]');
		groupUserList.each(function(){
			var groupUserId = $(this).val();
			var userList = $('#listTable').find('input[class=userId]');
			userList.each(function(){
				if ($(this).val() == groupUserId) {
					$(this).attr('disabled', true);
					$(this).attr('class', 'disable');
					return false;
				}
			});
		});
		// table row 클릭 시 checkbox
		/*
		$('#listTable tr').click(function() {
			var checkbox = $(this).find('input[type="checkbox"]');
			if (!checkbox.is(':disabled')) {
				checkbox.prop('checked', !checkbox.is(':checked'));
			}
		});
		*/
		$('#listTable').on('click', '.userId, #dataList tr .checkable', function(){
			var checkbox = $(this).parent('tr').find('.userId');
			if (checkbox.attr('disabled') != 'disabled') {
				checkbox.prop('checked', !checkbox.is(':checked'));
			}

			var is_checked = true;
			
			$(".userId").each(function(){
				if ($(this).attr('disabled') != 'disabled' && !$(this).is(":checked")) {
					is_checked = false;
					return false;
				}
			});

			$("#commonCode_checkAll").prop("checked", is_checked);
		});
	});
	/*
	// 검색 엔터키 누르면 폼 전송
	$('#searchForm input').keydown(function(e) {
		if (e.keyCode == 13) {
			searchSubmit();
		}
	});
	*/
	function cmmnCodeCheckAll()
	{
	    if($("#commonCode_checkAll").prop("checked"))
	    {
	        $("input[class=userId]:not(:disabled)").prop("checked", true);
	    }
	    else
	    {
	        $("input[class=userId]").prop("checked", false);
	    }
	}

	// checked된 userList groupDtl.jsp로 보내기
	// $('#sendDataList').click(function() {
	function sendDataList() {
		// 구성원 검색 / 검색 초기화 버튼 활성화
		opener.$('#resetSearch').show();
		opener.$('#searchGroupMember').show();
		//var urlParams = new URLSearchParams(window.location.search);
		var dataList = [];
		var rowHtml = "";
		// var rowHtml1 = "";
		var cnt = 0;
		$('#dataList input[type="checkbox"]:checked').each(function() {
			//idList.push($(this).parent().siblings('#userId').val());
			rowHtml += '<tr>' + $(this).parents('tr').html();
			rowHtml += '<input type="hidden" name="userIdSent" value="' + $(this).val() + '"/>';
			rowHtml += '</tr>';
			cnt++;
		});
		if (cnt == 0) {
			alert("추가할 사용자를 선택하세요!");
			return;
		}
		// rowHtml1 = '<form id="groupUserForm" action="" method="POST">' + rowHtml + '</form>';
		opener.$('#dataList').append(rowHtml);	// 부모창의 기존 유저리스트에 자식창에서 체크한 유저리스트 추가
		// 부모창의 총 사용자 수 변경
		var totCntLen = opener.$('#totCnt').text().length;
		var strTotCnt = opener.$('#totCnt').text().substr(0, totCntLen - 1);
		var numTotCnt = parseInt(strTotCnt);
		// 신규등록일 때 사용자 수가 없어서 cnt만 추가
		if (isNaN(numTotCnt)) {
			numTotCnt = 0;
		}
		numTotCnt += cnt;
		opener.$('#totCnt').text(numTotCnt + '명');
		
		alert(cnt + "명 추가하였습니다.");
		self.close();
		/*
		$.ajax({
			url: "/group/groupInsertJson.do?" + urlParams.toString(),  // userList를 팝업으로 하면 querString 버리기
			type: "POST",
			cache: false,
			dataType: "json",
			data: {
				'idList':idList
				},
			success: function(){
				alert("성공");
			},
			error: function(request, status, error){
				var msg = "ERROR<br><br>";
				msg += request.status + "<br>" + request.responseText + "<br>" + error;
			}
		});
		*/
	}
	//})
	
	// 공백 체크
	function isSpace(str) {
		return str.search(/\s/) != -1 ? true : false;
	}

	// 특수문자 체크
	function isExistSpecialChar(str) {
		var regExp = /[\{\}\[\]\/?.,;:|\)*~`!^\-+<>@\#$%&\\\=\(\'\"]/gi;
		return (regExp.test(str));
	}

	function isSpaceAndExistSpecialChar(str1, str2, str3, str4) {
		return isSpace(str1) || isExistSpecialChar(str1) || isSpace(str2) || isExistSpecialChar(str2)
			 || isSpace(str3) || isExistSpecialChar(str3) || isSpace(str4) || isExistSpecialChar(str4);
	}
		
	function searchSubmit() {
		// 현재 URL을 그대로 담으면 되잖아.
		var grpId = urlParam('grpId');
		grpId = "grpId=" + grpId;
		var form = $('#searchForm');
		// trim 처리
		var userNm = $.trim(form.find('input[name=userNm]').val());
		var userId = $.trim(form.find('input[name=userId]').val());
		var userLevelNm = $.trim(form.find('input[name=userLevelNm]').val());
		var userDeptNm = $.trim(form.find('input[name=userDeptNm]').val());
		// 공백&특수문자 체크
		if (isSpaceAndExistSpecialChar(userNm, userId, userLevelNm, userDeptNm)) {	
			alert("공백이나 특수문자는 검색할 수 없습니다.");
			return;
		}
		// form parameter들 trim처리한 것으로 변경
		form.find('input[name=userNm]').val(userNm);
		form.find('input[name=userId]').val(userId);
		form.find('input[name=userLevelNm]').val(userLevelNm);
		form.find('input[name=userDeptNm]').val(userDeptNm);
		form.attr('action', '/group/groupUserList.do?' + grpId);
		// 회사 select 값 hidden input에 담기
		// var userComDis = $('.dropdown-toggle').attr('title');
		// $('#userComDis').val(userComDis);
		form.submit();
	}

	// urlParam - url에서 parameter value return
	function urlParam(name) {
		var results = new RegExp('[\?&]' + name + '=([^&#]*)').exec(window.location.href);
		if (results == null) {
			return null;
		}
		else {
			return decodeURI(results[1]) || 0;
		}
	}

	//페이지 이동
	function fnPageMove(page){
		$("#pageNo").val(page);
		searchSubmit();
	}			

</script>
</head>
<body class="normalPop Data_pop">
	<div class="wrd_popup_con">
		<div class="wrd_data pb0">
			<div class="wrd_data_top">
				<h3>사용자 / 부서검색</h3>
			</div>
			<div class="wrd_data_tbl mt0">
				<div class="wrd_data_tbl_iiner">
					<form id="searchForm" action="" method="POST">
						<input type="hidden" id="pageNo" name="pageNo" value="${userVO.pageNo}"/>
						<input type="hidden" id="pageSize" name="pageSize" value="${userVO.pageSize}"/>	
						<table>
							<colgroup>
								<col width="16%">
								<col width="">
								<col width="16%">
								<col width="">
							</colgroup>
							<tbody class="view_tbl">
							<tr>
								<th class="tal">회사</th>
								<td>
									<select class="selectpicker form-control in_block" id="userComDis" name="userComDis" tabindex="-98">
										<option value="" <c:if test="${userVO.userComDis eq ''}"> selected</c:if>>전체</option>
										<option value="우리은행" <c:if test="${userVO.userComDis eq '우리은행'}"> selected</c:if>>우리은행</option>
										<option value="우리에프아이에스" <c:if test="${userVO.userComDis eq '우리에프아이에스'}"> selected</c:if>>우리에프아이에스</option>
									</select>
								</td>
								<th class="tal">부서</th>
								<td>
									<input type="text" name="userDeptNm" class="infoArea w100per" 
									placeholder="부서를 입력하세요." value="${userVO.userDeptNm }" maxlength="20"
									onkeypress="if(event.keyCode==13){$('#pageNo').val('1');searchSubmit(); return false;}">
								</td>
							</tr>
							<tr>
								<th class="tal">성명</th>
								<td>
									<input type="text" name="userNm" class="infoArea w100per" 
									placeholder="성명을 입력하세요." value="${userVO.userNm }" maxlength="20"
									onkeypress="if(event.keyCode==13){$('#pageNo').val('1');searchSubmit(); return false;}">
								</td>
								<th class="tal">사번</th>
								<td>
									<input type="text" name="userId" class="infoArea w100per" 
									placeholder="사번을 입력하세요." value="${userVO.userId }" maxlength="20"
									onkeypress="if(event.keyCode==13){$('#pageNo').val('1');searchSubmit(); return false;}">
								</td>
								<th class="tal">직급</th>
								<td>
									<input type="text" name="userLevelNm" class="infoArea w100per" 
									placeholder="직급을 입력하세요." value="${userVO.userLevelNm }" maxlength="20"
									onkeypress="if(event.keyCode==13){$('#pageNo').val('1');searchSubmit(); return false;}">
								</td>
							</tr>
							</tbody>
						</table>
					</form>
				</div>
				<div class="tac mt20">
					<a href="#" onclick="$('#pageNo').val('1');searchSubmit();" class="icoBtn wd115 bg_blue2 ico_search"><span class="white">검색</span></a>
				</div>
			</div>
			<div class="padNo pt5 pb5">
				<div class="wrd_data_top">
					<h3>총 <span id="totCnt" class="ml5 "><b>${totCnt}</b> 건</span></h3>

					<div class="wrd_data_top_right">
					</div>
				</div>

				<div class="wrd_data_tbl">
					<div class="wrd_data_tbl_iiner">
						<table id="listHeader" class="bor_BNo">
							<colgroup>

								<col width="10%">
								<col width="20%">
								<col width="19%">
								<col width="11%">
								<col width="16%">
								<col width="*">
							</colgroup>
							<thead>
							<tr>
								<th><input type="checkbox" class="mr5" id="commonCode_checkAll" onclick="cmmnCodeCheckAll();"></th>
								<th>사번</th>
								<th>성명</th>
								<th>직급</th>
								<th>부서</th>
								<th>회사</th>
							</tr>
							</thead>
						</table>
					</div>
					<div class="wrd_data_tbl_iiner scroll line8">
						<table id="listTable" class="bor_TNo">
							<colgroup>
								<col width="10%">
								<col width="20%">
								<col width="19%">
								<col width="11%">
								<col width="16%">
								<col width="*">
							</colgroup>
							<tbody class="dataList blue_ver" id="dataList">
<c:choose>
	<c:when test="${totCnt > 0}">
		<c:forEach var="userList" items="${userList}" varStatus="status">
								<tr>
									<td class="tac" onclick="event.cancelBubble=true"><input type="checkbox" class="userId" value="${userList.USER_ID}"></td>
									<td class="tac checkable" name="userId">${userList.USER_ID}</td>
									<td class="checkable" name="userNm">${userList.USER_NM}</td>
									<td class="tac checkable">${userList.USER_LEVEL_NM}</td>
									<td class="checkable" name="userDeptNm">${userList.USER_DEPT_NM}</td>
									<td class="checkable" name="userComDis">${userList.USER_COM_DIS}</td>
								</tr>		
		</c:forEach>	
	</c:when>
	<c:otherwise>
								<tr><td colspan="6" align="center">검색 결과가 존재하지 않습니다.</td></tr>
	</c:otherwise>
</c:choose>							
							</tbody>
						</table>
					</div>

					<c:if test="${totCnt > 0}">
					<div class="paging" id="paging" >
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
		</div>

		<div class="btnArea tac">
			<a href="#" onclick="window.close()" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">취소</span></a>
			<a href="#" onclick="sendDataList()" id="sendDataList" class="icoBtn wd115 bg_blue2 ico_write"><span class="white">확인</span></a>
		</div>
	</div>
</body>
</html>