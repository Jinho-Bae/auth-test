<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/itg_head.jsp" %>

<script type="text/javascript">
	// 메뉴 신규등록
	/*
	function popUpModiCode4(){
		$(".mask2").fadeIn();
		openPop('layer','aihubData_Write_re4');
	}
	*/
	function insrtUpd(flag, grpId) {
		var url = "";
		if (flag == 'I') {
			url = '/group/groupWrite.do';
		} else if (flag == 'U') {
			url = '/group/groupDtl.do?grpId=' + grpId;
			/*
			var searchWord = '${groupVO.searchWord }';
			if (searchWord != '') {
				url += '&searchWord=' + searchWord;
			}
			var searchCriteria = '${groupVO.searchCriteria }';
			if (searchCriteria != '') {
				url += '&searchCriteria=' + searchCriteria;
			}
			*/
		}
		var frm = $('#groupSearchFrm');
		frm.attr('action', url);
		frm.submit();
		// location.href = url;
	}
	// csv download
	function fnCsvDownload(csvType) {
		try {
			/*
			var downloadWin = window.open('about:blank','downloadGroupCsv','');
			var frm = $('#groupSearchFrm');
			frm.attr('action', '/group/downloadCsv.do');
			$('input[name=csvType]', frm).val(csvType);
			frm.attr('target', 'downloadGroupCsv');
			frm.submit();
			*/
			let frmJsonData = $("#groupSearchFrm").serializeObject();
			let sUrl = "<c:url value='/group/downloadCsv.do'/>";
		    gfn_csvDownload(sUrl, frmJsonData);
		    return;
		} catch(e) {
			console.log(e);
		} finally {
			return false;	//anchor 기본 이벤트 차단
		}
	}
	// 검색
	/*
	function searchList() {
		var url = "/group/groupList.do?searchWord=" + $('#searchWord').val();
		console.log(url);
		location.href = url;
	}
	*/

	/* 페이징처리 START */
	//테이블목록 페이지 이동
	function fnPageMove(page){
		$("#pageNo").val(page);
		var frm = $("#groupSearchFrm");
		frm.attr('action', '/group/groupList.do');
		$("#groupSearchFrm").submit();
	}
	/* 페이징처리 END */
	
	$(document).ready(function() {
		//검색어 포커싱
		$("#searchWord").focus();
		var len = $("#searchWord").val().length 
		$("#searchWord")[0].setSelectionRange(len, len);
		//검색항목 변경시에도 검색어 포커싱
		$("#searchCriteria").change(function(){
			$("#searchWord").focus();
		});
		
		//CSV 다운로드
		/*
		$("#csvDownload").click(function(){
			try {
				var downloadWin = window.open('about:blank','downloadCsv','');
				var frm = document.getElementById('groupSearchFrm');
				// frm.searchWord.value = $("#searchWord").val();
				frm.action = "/group/downloadCsv.do";
				frm.target = "downloadCsv";
				frm.submit();
			} catch(e) {
				console.log(e);
			} finally {
				return false;	//anchor 기본 이벤트 차단
			}
		});
		*/	
		// page 당 보여줄 data수 변경
		$('#pageSize').on('change', function(){
			// alert(this.value);
			// location.href = "/bigMetaList.do?numPerPage=" + this.value;
			pageSize = this.value;
			$('#groupSearchFrm [name=pageSize]').val(pageSize);
			fnPageMove(1);
		});
		// 검색 후 pageSize 유지
		var searchCriteria = '<c:out value="${groupVO.searchCriteria}" />';
		if (searchCriteria != 'grpNm' && searchCriteria != '') {
			$('#pageSize option[value="100"]').prop('selected', true);
		} else {
			$('#pageSize option[value="${groupVO.pageSize}"]').prop('selected', true);
		}
	});	

	// 공백 체크
	function isSpace(str) {
		return str.search(/\s/) != -1 ? true : false;
	}

	// 특수문자 체크
	function isExistSpecialChar(str) {
		var regExp = /[\{\}\[\]\/?.,;:|\)*~`!^\-+<>@\#$%&\\\=\(\'\"]/gi;
		return (regExp.test(str));
	}
	
	function searchGroup() {
		try {
			var searchWordVal = $.trim($("#searchWord").val());
			// 공백&특수문자 체크
			if (isSpace(searchWordVal) || isExistSpecialChar(searchWordVal)) {	// 공백&특수문자 체크
				alert("공백이나 특수문자는 검색할 수 없습니다.");
				return;
			}
			$("#searchWord").val(searchWordVal);
			$('#pageNo').val(1);
			var frm = $("#groupSearchFrm");
			frm.attr('action', '/group/groupList.do') ;
			$("#groupSearchFrm").submit();
		} catch(e) {
			alert(e);
			return false;
		}
	}
</script>
</head>

<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>

<div class="wrd_content">


	<form id="csvDownloadFrm" name="csvDownloadFrm" action="/group/downloadCsv.do" method="POST">
		<input type="hidden" name="searchWord" value="" />
	</form>
	<form id="groupSearchFrm" name="groupSearchFrm" action="/group/groupList.do" method="POST">
		<input type="hidden" id="pageNo" name="pageNo" value="${groupVO.pageNo}"/>
		<input type="hidden" name="pageSize" value="${groupVO.pageSize}"/>
		<input type="hidden" name="csvType" value="0"/> 
		<div class="wrd_search AIHUB_Admin_Search">
			<div class="wrd_search_detail1 AIHUB_Admin_Search_inner">
				<div class="chkList">
					<div class="wrd_SearchArea_T in_block">
						<label class="sel wd150 padNo txt16">
							<select class="selectpicker form-control in_block" id="searchCriteria" name="searchCriteria">
								<option value="grpNm" <c:if test="${groupVO.searchCriteria eq 'grpNm' }">selected</c:if>>역할그룹명</option>
								<option value="userNm" <c:if test="${groupVO.searchCriteria eq 'userNm' }">selected</c:if>>사용자명</option>
								<option value="userId" <c:if test="${groupVO.searchCriteria eq 'userId' }">selected</c:if>>사번</option>
							</select>
						</label>
						<div class="AIHUB_input_box">
							<input class="AIHUB_input_txt" type="text" placeholder="역할그룹명/사용자명으로 검색합니다." id="searchWord" name="searchWord" value="${groupVO.searchWord}" />
						</div>
						<div class="AIHUB_btn_box">
							<button type="submit" class="searchBtn" onclick="searchGroup();return false;">검색</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>

	<div class="wrd_data">
		<div class="wrd_data_top">
			<h3 class="line_height38">역할그룹관리 <span id="totCnt" class="ml5 "><b><c:if test="${totCnt > 0}">${totCnt } 건</c:if></b></span></h3>
			<div class="wrd_data_top_right">
				<a href="#" onclick="insrtUpd('I', 1);return false;" class="normalBtn bg_blue2 wd130">신규등록</a>
				<a href="#" onclick="fnCsvDownload(0);" class="icoBtn wd130 bor_green ico_download" id="csvDownload"><span class="green">다운로드(그룹)</span></a>
				<a href="#" onclick="fnCsvDownload(1);" class="icoBtn wd130 bor_green ico_download" id="csvDownload"><span class="green">다운로드(사용자)</span></a>
			</div>
		</div>

		<div class="wrd_data_tbl">
			<div class="wrd_data_tbl_iiner" >
				<table id="metaTblListHeader" class="bor_BNo">
					<colgroup>
						<col width="12%">
						<col width="">
						<col width="20%">
						<col width="10%">
						<col width="10%">
					</colgroup>
					<thead>
					<tr>
						<th>그룹ID</th>
						<th>역할그룹명</th>
						<th>사용자 수</th>
						<th>등록일</th>
						<th>변경일</th>
					</tr>
					</thead>
				</table>
			</div>

			<div class="wrd_data_tbl_iiner scroll">
				<table id="metaTblListTable" class="bor_TNo">
					<colgroup>
						<col width="12%">
						<col width="">
						<col width="20%">
						<col width="10%">
						<col width="10%">
					</colgroup>
					<tbody class="dataList blue_ver" id="dataList">
						<c:choose>
							<c:when test="${groupList.size() == 0}">
								<tr><td colspan="5" align="center">검색 결과가 존재하지 않습니다.</td></tr>
							</c:when>
							<c:when test="${groupList.size() != 0}">
								<c:forEach var="resultGroup" items="${groupList }" varStatus="status">
									<tr>
										<td id="grp_id" class="tac" value="${resultGroup.grpId }">
											GRPID_<fmt:formatNumber value="${resultGroup.grpId }" pattern="0000"/>
										</td>
										<td class="tac">
											<a href="#" onclick="insrtUpd('U', ${resultGroup.grpId });return false;">
												${resultGroup.grpNm }
											</a>
										</td>
										<td>
											<%--
											<c:set var="cnt" value="0" />
											<c:forEach var="resultGroupMember" items="${groupMemberList }" varStatus="status">
												<c:if test="${resultGroup.grpId eq resultGroupMember.grpId }">
													<c:choose>
														<c:when test="${cnt eq 0 }">
															${resultGroupMember.userNm } 
															<c:set var="cnt" value="1" />
														</c:when>
														<c:otherwise>
															<c:set var="cnt" value="${cnt + 1 }" />
														</c:otherwise>
													</c:choose>
												</c:if>
											</c:forEach>
											 --%>
											<c:if test="${resultGroup.memberCnt >= 1 }">
												&emsp;${resultGroup.memberCnt }명
											</c:if>
											<c:if test="${resultGroup.memberCnt == 0 }">
												&emsp;-
											</c:if>
										</td>
										<td>
											${resultGroup.fstRegDtm }
										</td>
										<td>
											${resultGroup.lstChgDtm }
										</td>
									</tr>
								</c:forEach>
							</c:when>
						</c:choose>
					</tbody>
				</table>
				<c:if test="${totCnt > 0 }">
				<div class="page_select_nom">
					<div class="dropdown bootstrap-select w100per">
						<select name="ccl_codeGroup1" id="pageSize" class="selectpicker w100per" tabindex="-98">
							<option value="10" <c:if test="${groupVO.pageSize eq '10' }">selected</c:if>>10개 보기</option>
							<option value="20" <c:if test="${groupVO.pageSize eq '20' }">selected</c:if>>20개 보기</option>
							<option value="50" <c:if test="${groupVO.pageSize eq '50' }">selected</c:if>>50개 보기</option>
							<option value="100" <c:if test="${groupVO.pageSize eq '100' }">selected</c:if>>100개 보기</option>
						</select>
						<div class="dropdown-menu " role="combobox">
							<div class="inner show" role="listbox" aria-expanded="false" tabindex="-1">
								<ul class="dropdown-menu inner show"></ul>
							</div>
						</div>
					</div>
				</div>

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

</div>

<c:import url="../itg_bottom.jsp"/>
</body>
</html>