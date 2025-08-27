<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/itg_head.jsp" %>

	<script type="text/javascript">
		$(document).ready(function(){
			//검색어 포커싱
			$("#searchWordGroupMember").focus();
			//검색항목 변경시에도 검색어 포커싱
			$("#searchCriteria").change(function(){
				$("#searchWordGroupMember").focus();
			});
			// 페이지 속성(신규 등록 / 수정)에 따른 초기 세팅 
			var cuFlag = '<c:out value="${cuFlag}" />';
			if (cuFlag == "U"){
				// 그룹명 넣기
				var grpNm = '<c:out value="${grpNm}" />';
				$('#grpNmDupChk').val(grpNm);
				// 제목 수정
				$('#titleWord').text('역할그룹 수정');
			} else if (cuFlag == "C") {
				$('#titleWord').text('역할그룹 등록');
//				$('#resetSearch').hide();
				$('#searchGroupMember').hide();
				$('#deleteButton').hide();
			}
			$('#listTable').on('click', '.userId, #dataList tr .checkable', function(){
				var checkbox = $(this).parent('tr').find('.userId');
				checkbox.prop('checked', !checkbox.is(':checked'));
				
				var is_checked = true;
				
				$(".userId").each(function(){
					if (!$(this).is(":checked")) {
						is_checked = false;
						return false;
					}
				});

				$("#commonCode_checkAll").prop("checked", is_checked);
			});
			/*
			// checkbox 개별 선택 시
			$("#listTable").on("click", ".userId", function(){
				var is_checked = true;
				console.log("여기");
				$("#listTable .userId").each(function(){
					console.log((this).is(":checked"));
					is_checked = is_checked && (this).is(":checked");
//					return false;
				});

				$("#commonCode_checkAll").prop("checked", is_checked);
			});
			*/
			// 검색 조건 select 변경 시 input placeholder 변경
			$('#searchCriteria').on('change', function(){
				var criteria = $(this).val();
				switch (criteria) {
					case 'userNm':
						criteria = "성명 검색";
						break;
					case 'userId':
						criteria = "사번 검색"
						break;
					case 'userDeptNm':
						criteria = "지점(부서) 검색"
						break;
					case 'userComDis':
						criteria = "회사 검색"
						break;
					case 'userLevelNm':
						criteria = "직급 검색"
						break;
				}
				$('#searchWordGroupMember').attr('placeholder', criteria);
			});
		});
		function createGroup() {
			var isValid = $('#isValid').text();
			if (isValid == "사용 가능 / 사용 중") {
				alert("역할그룹명 중복체크는 필수입니다.");
				return;	
			} else if (isValid == "사용 중") {
				alert("역할그룹명이 중복됩니다.")
				return;
			}
			var grpNm = $('#grpNmDupChk').val();
			$('#grpNmSent').val(grpNm);
			var form = $('#groupUserForm');
			form.attr('action', '/group/create.do');
			form.submit();
			alert("저장되었습니다.");
		}
 		function updateGroup() {
			var grpNm = '<c:out value="${grpNm}" />';
			var grpNmSent = $('#grpNmDupChk').val();		// 바뀔 수도 있는 그룹명
			var isValid = $('#isValid').text();
			if (isValid == "사용 가능") {
				$('#grpNmSent').val(grpNmSent);
				alert("역할그룹명이 수정되었습니다.");
			} else if (isValid == "사용 중") {
				alert("역할그룹명이 중복됩니다.");
				return;
			} else if (grpNm != grpNmSent) {				// 그룹명이 바뀜 & 중복체크를 안함
				alert("역할그룹명 중복체크는 필수입니다.");
				return;
			}
			/*			
			var grpId = urlParam('grpId');
			var url = '/group/update.do?grpId=' + grpId;
			var searchWord = urlParam('searchWord');
			if (searchWord != '') {
				url += '&searchWord=' + searchWord;
			}
			*/
			var form = $('#groupUserForm');
			// var params = document.location.href.split("?");
			// location.href = 'group/update.do?' + params[1];
			var queryStr = 'grpId=' + urlParam('grpId');
			form.attr('action', '/group/update.do?' + queryStr);
			form.submit();
			alert("저장되었습니다.");
		}
		function deleteGroup() {
			var grpNm = '<c:out value="${grpNm}" />';
			var isDeleted = confirm(grpNm + " 그룹을 영구적으로 삭제하시겠습니까?");
			if (isDeleted) {
				var grpId = urlParam('grpId');
				$('#grpIdSent').val(grpId);
				var form = $('#groupUserForm');
				form.attr('action', '/group/delete.do');
				form.submit();
				alert("삭제되었습니다.");
			}
		}
		function deleteUserList() {
			var cnt = 0;
			$('#dataList input[type="checkbox"]:checked').each(function() {
				$(this).parent().parent().remove();
				cnt++;
			});
			// 한 개도 체크하지 않은 경우 (cnt 개수가 0)
			if (cnt == 0) {
				alert("삭제할 사용자를 선택해 주십시오.");
				return;
			}
			// 검색된 사용자가 있는 경우
			var objectSearchCnt = $('#searchCnt'); 
			if (objectSearchCnt.css('display') != 'none') {
				// searchCnt 가져오기
				var numSearchCnt = objectSearchCnt.children('span').text();
				numSearchCnt = parseInt(numSearchCnt.substr(0, numSearchCnt.length - 1));
				// 명수를 cnt된 것만큼 빼기
				numSearchCnt -= cnt;
				// searchCnt 그리기
				objectSearchCnt.children('span').text(numSearchCnt + '명');
			}
			// 총 사용자 수 변경
			var totCntTxt = $('#totCnt').text();
			var strTotCnt = totCntTxt.substr(0, totCntTxt.length - 1);
			var numTotCnt = parseInt(strTotCnt);
			numTotCnt -= cnt;
			$('#totCnt').text(numTotCnt + '명');
			alert(cnt + "명 삭제합니다. 저장 후 삭제가 반영됩니다.");
		}
		function popupCallback(data) {
			console.log(data);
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
		function chkWord(obj) {
			var str = obj.value;
			var max_length = 100;
			var total_byte = 0;
			var one_char = "";

			for (var i = 0; i < str.length; i++) {
				// 한글자 추출
				one_char = str.charCodeAt(i); // 한글이면 charCode 값 128 이상
				(one_char > 128) ? total_byte += 2 : total_byte++;
				if (total_byte > max_length) {
					alert("그룹명은 100byte를 초과할 수 없습니다.");
					obj.value = str.substr(0, i);
					break;
				}
			}

			obj.focus();
		}
		
		// 중복 체크
		function duplicateCheck() {
			var groupVO = {};
			var grpNmOrigin = '<c:out value="${grpNm}" />';
			var grpNm = $('#grpNmDupChk').val();
			if (grpNm == "") {	// 입력 안되어있으면
				alert("역할그룹명을 입력하십시오.");
				return;
			} else if (grpNm == grpNmOrigin) {	// 원래 그룹명과 같으면
				alert("역할그룹명 수정 후 중복체크 하십시오.");
				return;
			} else {
				if (isSpace(grpNm) || isExistSpecialChar(grpNm)) {	// 공백&특수문자 체크
					alert("공백이나 특수문자는 역할그룹명에 포함될 수 없습니다.");
					return;
				}
			}
			groupVO["grpNm"] = grpNm;
			$.ajax({
				type : "POST",
				header:{"Content-Type":"application/json;charset=UTF-8"},
				url : "/group/duplicateCheck.do",
				data : groupVO,
				dataType : "json",
				timeout : 100000,
				success : function(data) {
					if (data.isValid == true) {
						$('#isValid').text("사용 가능");
					} else if (data.isValid == false) {
						$('#isValid').text("사용 중");
					}
				},
				error : function(e) {
					console.log("ERROR: ", e);
				}
			});
		}
		function searchSubmit() {
			resetSearch(1);
			var searchWord = $('#searchWordGroupMember').val();
			var searchCriteria = $('#searchCriteria').val(); 
			// 검색 조건에 맞는 것을 제외한 나머지는 hide
			// data for문을 돌며 검색 조건에 부합하지 않으면~ hide
			// var totCnt = $('#totCnt').val();
			/*
			if (totCnt == null) {
				alert('totCnt null');
			}
			if (totCnt == '') {
				alert('totCnt is blank');
			}
			*/
			var totCntTxt = $('#totCnt').text();
			var totCnt = totCntTxt.substr(0, totCntTxt.length - 1);
			var cnt = 0;	// hide한 것의 개수 (이 값과 totCnt가 같으면 검색 결과 존재하지 않음)
			$('#dataList tr').each(function(){
				var word = $(this).find('td[name='+searchCriteria+']').text();
				// 검색어가 일부라도 해당되면 검색 (일부라도 없다면 hide)
				if (word.indexOf(searchWord) < 0) {
					$(this).closest('tr').hide();
					cnt++;
				}
			});
			var searchCnt = totCnt - cnt;
			$('#searchCnt').show();
			$('#searchCnt span').text(searchCnt + '명');
			if (cnt == totCnt) {
				var htmlEmpty = '<tr id="htmlEmpty"><td colspan="6" align="center">검색 결과가 존재하지 않습니다.</td></tr>';
				$('#dataList').append(htmlEmpty);
			}
			/*
			var url = "/group/groupUserList.do?";
			url += "searchWord=" + searchWord;
			url += "&searchCriteria=" + searchCriteria;
			// 가능하면 grpId required=false 로 하여 뺄 것
			var grpId = urlParam('grpId');
			if (grpId == '') {
				grpId = 0;
			}
			url += "&grpId=" + grpId;
			window.open(url,"MonitorDetail","width=1000, height=720, scrollbars=yes");
			*/
		}
		// 검색 조건 초기화
		function resetSearch(flag) {
			// 검색창 초기화
			if (flag == -1)	$("#searchWordGroupMember").val("");
			// 검색창 focus
			$("#searchWordGroupMember").focus();
			// 검색 시 선택된 것들은 초기화되게끔
			$("input[class=userId]").prop("checked", false);
			$("#commonCode_checkAll").prop("checked", false);
			// 검색 수 hide
			$('#searchCnt').hide();
			$('#dataList tr').each(function(){
				// htmlEmpty가 있다면 없애
				if ($(this).attr('id') == 'htmlEmpty'){
					$(this).remove();
				} else {
					$(this).show();
				}
			});
		}

	
		// 메뉴 신규등록
		/*
		function popUpModiCode4(){
			$(".mask2").fadeIn();
			openPop('layer','aihubData_Write_re4');
		}
		*/
		
		// 기석 팝업관련 스크립트 정의
		
		// 윈도우팝업 이벤트
		function popView() {
			//var urlParams = new URLSearchParams(window.location.search);
			var grpId = urlParam('grpId');
			var url = "";
			if (grpId == '') {
				grpId = 0;
			}
			grpId = "grpId=" + grpId;
		    var url = "/group/groupUserList.do?" + grpId; // userList를 팝업으로 하면 querString 버리기
		    //window.open(url,"MonitorDetail","width=1000, height=720, scrollbars=yes");
		    window.open(url,"MonitorDetail","width=1000, height=760, scrollbars=yes");
		}

		// urlParam - url에서 parameter value return
		function urlParam(name) {
			var results = new RegExp('[\?&]' + name + '=([^&#]*)').exec(window.location.href);
			if (results == null) {
				return '';
			}
			else {
				return decodeURI(results[1]) || 0;
			}
		}
		
		// 기석 팝업관련 스크립트 정의
		
		function cmmnCodeCheckAll()
		{
		    if($("#commonCode_checkAll").prop("checked"))
		    {
				// tr이 display: none이 아닐 경우만
				// $("#listTable").children("tr"):not([style*="display: none;"]).children(("input[class=userId]").prop("checked", true));
				// $("#listTable").children("tr :not[style='display: none;']").children(("input[class=userId]").prop("checked", true));
				$("#listTable").find("tr").not("[style='display: none;']").find("input[class=userId]").prop("checked", true);
		        // $("input[class=userId]").prop("checked", true);
		    }
		    else
		    {
		        $("input[class=userId]").prop("checked", false);
		    }
		}
		// 취소 버튼 누르면 뒤로가기
		function historyBack()
		{
			var url = 'groupList.do';
			/*
			var searchWord = urlParam('searchWord');
			url += 'searchWord=' + searchWord;
			
			var searchCriteria = urlParam('searchCriteria');
			if (searchCriteria != '') {
				url += '&searchCriteria=' + searchCriteria;
			}
			location.href = url;
			*/
			var frm = $('#groupUserForm');
			frm.attr('action', url);
			frm.submit();
		}
	</script>
</head>

<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>

<div class="wrd_content" style="min-height: 861px;">
	<div class="wrd_data">
        <div class="wrd_data_top">
            <h3 class="line_height38">역할그룹등록</h3>
            <div class="wrd_data_top_right">
            	<button id="deleteButton" onclick="deleteGroup()" class="smallBtn bg_gray wd80 bg_blue2"><span class="white">그룹 삭제</span></button>
         	</div>
        </div>		
		
		<div class="wrd_data_tbl">
			<div class="wrd_data_tbl_iiner">
			    <table>
			        <colgroup>
			            <col width="16%">
			            <col width="">
			            <col width="16%">
			            <col width="">
			        </colgroup>
			        <tbody class="view_tbl">
			        <tr>
			            <th class="tal">역할그룹명 <span class="red">*</span></th>
			            <td colspan="3">
			                <input type="text" id="grpNmDupChk" name="aihub_id0001" class="infoArea w50per require" placeholder="역할그룹명 입력하세요." 
			                onkeyup="chkWord(this)" value="" maxlength=""> 
			                <button class="smallBtn bg_orange wd80" onclick="duplicateCheck()">중복 체크</button> 
			                <span id="isValid" class="fontNomal red ml5">사용 가능 / 사용 중</span>
			            </td>
			        </tr>
			        <tr id="searchGroupMember">
			            <th class="tal">그룹원 검색</th>
			            <td colspan="3">
			            	<select id="searchCriteria">
			            		<option value="userNm">성명</option>
			            		<option value="userId">사번</option>
			            		<option value="userComDis">회사</option>
			            		<option value="userDeptNm">지점(부서)</option>
			            		<option value="userLevelNm">직급</option>
			            	</select>
			                <input type="text" id="searchWordGroupMember" name="aihub_id0001" class="infoArea w50per" placeholder="사용자명 검색" value="" maxlength=""
			                onkeypress="if(event.keyCode==13){searchSubmit(); return false;}">
			                <button class="smallBtn bg_orange wd50" onclick="searchSubmit(); return false;">검색</button>
			                <button id="resetSearch" class="smallBtn bg_gray wd60" onclick="resetSearch(-1);">초기화</button>
			            </td>
			        </tr>
			        <tr>
			            <th class="tal">그룹원</th>
			            <td colspan="3">
			
			                <div class="wrd_data padNo pt5 pb5">
			                    <div class="wrd_data_top">
									<h3>
										총 사용자 <span id="totCnt" class="ml5 "><b>${groupUserList.size() }</b>명</span>
										<b id="searchCnt" style="display: none;"> / 
											<span class="ml5 "></span> 검색</b>
									</h3>

									<div class="wrd_data_top_right">
			                            <a href="#" class="normalBtn bg_blue2 wd120" onclick="popView();">사용자 추가</a>
		                                <a href="#" class="normalBtn bg_gray wd90" onclick="deleteUserList()">사용자 삭제</a>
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
			                                    <col width="">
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
	                        		<form id="groupUserForm" action="" method="POST">
	                        			<input type="hidden" id="grpNmSent" name="grpNm" value="">
	                        			<input type="hidden" id="grpIdSent" name="grpId" value="0">
	                        			<input type="hidden" name="searchWord" value="${groupVO.searchWord }">
	                        			<input type="hidden" name="searchCriteria" value="${groupVO.searchCriteria }">
										<input type="hidden" id="pageNo" name="pageNo" value="${groupVO.pageNo}"/>
										<input type="hidden" name="pageSize" value="${groupVO.pageSize}"/>
				                        <div class="wrd_data_tbl_iiner scroll line6">
				                            <table id="listTable" class="bor_TNo">
				                                <colgroup>
				                                    <col width="10%">
				                                    <col width="20%">
				                                    <col width="19%">
				                                    <col width="11%">
				                                    <col width="16%">
				                                    <col width="%">
				                                </colgroup>
				                                <tbody class="dataList blue_ver" id="dataList">
					                                <c:forEach var="result" items="${groupUserList }" varStatus="status">
					                                	<tr>
						                                    <td class="tac"><input type="checkbox" class="userId" value="${result.userId }"></td>
						                                    <td class="tac checkable" name="userId">${result.userId }</td>
						                                    <td class="checkable" name="userNm">${result.userNm }</td>
						                                    <td class="tac checkable" name="userLevelNm">${result.userLevelNm }</td>
						                                    <td class="checkable" name="userDeptNm">${result.userDeptNm }</td>
						                                    <td class="checkable" name="userComDis">${result.userComDis }</td>
						                                	<input type="hidden" name="userIdSent" value="${result.userId }"/>
						                                </tr>
					                                </c:forEach>
				                                </tbody>
				                            </table>
				                        </div>
	                                </form>
			                    </div>
			                </div>
			            </td>
			        </tr>
			        </tbody>
			    </table>
			</div>
	
			<div class="tac mt20">
			    <a href="#" onclick="historyBack();" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">취소</span></a>
			    <c:choose>
					<c:when test="${cuFlag eq 'C' }">
						<a href="#" onclick="createGroup(); return false;" class="icoBtn wd115 bg_blue2 ico_write"><span class="white">등록</span></a>
					</c:when>
				    <c:when test="${cuFlag eq 'U' }">
					    <a href="#" onclick="updateGroup()" class="icoBtn wd115 bg_blue2 ico_write"><span class="white">저장</span></a>
					</c:when>
			    </c:choose>
			</div>
		</div>
	</div>
</div>




<c:import url="../itg_bottom.jsp"/>
</body>
</html>