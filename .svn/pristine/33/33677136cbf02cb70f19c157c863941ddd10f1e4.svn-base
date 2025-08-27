<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/itg_head.jsp" %>

<script type="text/javascript">

$(document).ready(function(){

// 	search(0);

	$("#btn_search").click(function(){
		search(1);
	});

	$("#excel").click(function(){
// 		csvDownload();
		downloadAuthMartExcel();
	});
	
	initDaterangepicker();

	//메뉴선택
	$('#appCd').val('all').select2().on('select2:select', function(e) {
		var id = e.params.data.id;
		var value = $(this).val();
		if(id == 'all'){
			$('#appCd').val(null);
			$('#appCd').val('all').trigger('change');
		} else{
			$('#all').prop('selected', false).trigger('change');
		}

		$('#appCd').select2('open');
	}).on("select2:unselecting", function(e){
		$(this).data('unselecting', true);
	}).on("select2:opening", function(e){
		if($(this).data('unselecting')){
			$(this).removeData('unselecting');
			e.preventDefault();
		}
	}).change(function(e){
		if($(this).val() == null || $(this).val() == ''){
			$('#appCd').val('all').trigger('change');
		}
	});

	//페이징처리
	$("#pageNum").val('1');

	// 조회 전 excel download 버튼 숨기기
	$("#btn_download_area").hide();

	//검색조건 변경 시 다운로드 버튼 안보이게 처리
	$('input[name="appCd[]"], #authYn, #criteria, #searchDay, #startDate, #endDate, #subMenuExclYn, #userDeptCd, #userDeptNm, #userNm, #userId')
	.on('propertychange paste input', function() { //필터 변경 시
		$("#btn_download_area").hide();
	});
});

let totalCnt = "";
let currentPage = 1;
const pageSize = 10;

function csvDownload() {

	const auditConditionJSON = makeAuditConditionJSON(2);
	
	$.ajax({
		type:"POST",
		url:"/audit/api/auth-mart/csv",
// 		header:{"Content-Type":"application/json;charset=UTF-8", "AJAX":"true"},
		contentType: "application/json;charset=UTF-8",
		data: JSON.stringify(auditConditionJSON),
		datatype:"json",
// 		method:"GET",
		xhrFields:{
			responseType:"blob"
		},
		success : function(data) {
			const file_name = 'audit_auth_mart.csv';
			const blob = new Blob([data], { type: 'text/csv;charset=utf-8;' });

			let link = document.createElement('a');
			document.body.appendChild(link);
			link.style = "display: none";
			link.href = URL.createObjectURL(blob);
			link.download = file_name;
			link.click();
			URL.revokeObjectURL(link.href);
			link.remove();
		},
		error : function(xhr, status, error) {
			console.log("ajax 에러");
			console.log(xhr);
            console.log(status);
            console.log(error);
		}
	});
}

function downloadAuthMartExcel() {

	const appCdList = $('#appCd').val();
	let appCd = [];
	if(appCdList[0] == 'all'){
		$("option[name='menus']").each(function(i) {
			appCd.push($(this).val());
		});
	} else {
		appCd = appCdList;
	}
	const authYn = $('#authYn option:selected').val();
	const subMenuExclYn = $('#subMenuExclYn option:selected').val();
	const userDeptCd = $('#userDeptCd').val();
	const userDeptNm = $('#userDeptNm').val();
	const userId = $('#userId').val();
	const userNm = $('#userNm').val();
	const criteria = $('#criteria').val();
	const startDate = $('#startDate').val();
	const endDate = $('#endDate').val();

	if(confirm('권한 현황 조회 결과를 다운로드 하시겠습니까?')){
		const param = 'appCd='+appCd
		        +'&authYn='+authYn
		        +'&subMenuExclYn='+subMenuExclYn
		        +'&userDeptCd='+userDeptCd
		        +'&userDeptNm='+userDeptNm
		        +'&userId='+userId
		        +'&userNm='+userNm
		        +'&criteria='+criteria
		        +'&startDate='+startDate
		        +'&endDate='+endDate
		const url = '/audit/api/auth-mart/excel?' + param;
		window.location = url;
	}
}


function search(code) {

	if (code == 1) {	// 조회 버튼
		currentPage = 1;
		$("#btn_download_area").show();
	}

	let auditConditionJSON = makeAuditConditionJSON(code);
	console.dir(auditConditionJSON);

	$.ajax({
		type: "POST",
		url: "/audit/api/auth-mart",
		contentType: "application/json;charset=UTF-8",
		data: JSON.stringify(auditConditionJSON),
		success: function(data) {
			console.log(data);
			let html;
			if(!data || data.length == 0) {
				html += "<tr><td colspan=13 class='tac'> 데이터가 없습니다. </td></tr>";
			} else {
				html = makeHTML(data);
			}
			$('#dataList').html(html);
			setTotalCnt();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			alert(errorThrown);
		}
	});
}

function setTotalCnt() {

	let auditConditionJSON = makeAuditConditionJSON();
	
	$.ajax({
		type: "POST",
		url: "/audit/api/auth-mart-count",
		contentType: "application/json;charset=UTF-8",
		data: JSON.stringify(auditConditionJSON),
		success: function(data) {
			totalCnt = data;
			if(data == 0) {
				$("#btn_download_area").hide();
			}
			$('#is_dataCount').html( makeComma(totalCnt) );
			paging();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			alert(errorThrown);
		}
	});
}

function paging() {
	var pageCount = pageSize;

	if( currentPage == 0 ){
		currentPage = 1
	}
	
	var page = Math.ceil( totalCnt / pageCount );
	var pageGroup = Math.ceil(currentPage / pageCount);

	var last = pageGroup * pageCount;

	if(last > page)
		last = page;
	
	var first = last - (pageCount-1);
	if(first < 1)
		first = 1

	//페이징 초과 조회시 적용
	if (currentPage > last)
		currentPage = last
	
	$("#pageLast").val(String(page));
	
    var pgHtml = '<a href="javascript:pageMove(1)" class="fst"><span>처음</span></a>'
                  +'<a href="javascript:pageMove(-1)" class="prev"><span>이전</span></a>';

    for(var i=first; i <= last; i++){
    	pgHtml += '<a href="javascript:pageMove('+ i +')">' + i + '</a>'
    }
    
		pgHtml += '<a href="javascript:pageMove(0)" class="next"><span>다음</span></a>'
        	   + '<a href="javascript:pageMove(' + page + ')" class="last"><span>마지막</span></a>'

		$('#pagingCol').html(pgHtml);
      			
		$('.paging').find('a').each(function(){
		if( $(this).html() != currentPage){
			$(this).removeClass('on');
		}else{
			$(this).addClass('on');
		}
	});
}

function pageMove(pageNum) {
	$('.paging').find('a').each(function(){
		if( $(this).html() != pageNum){
			$(this).removeClass('on');
		}else{
			$(this).addClass('on');
		}
	});

	if (pageNum == "0") {
		pageLast = parseInt($("#pageLast").val());
		page = parseInt($("#pageNum").val());
		pageNum = page + 1
		
		if (pageNum > pageLast) {
			pageNum = pageLast; 
		}
	} else if (pageNum == "-1") {
		page = parseInt($("#pageNum").val());
		pageNum = page - 1
		
		if (pageNum < 1) {
			pageNum = 1; 
		}
	}

	currentPage = pageNum;
	$("#pageNum").val(currentPage);
	search(3);
}

function makeHTML(data) {
	let html;

	for ( let i in data ) {
		html += '<tr>'
			+'<td class="tac">' + data[i].order + '</td>'
		    +'<td class="tac">' + data[i].menuNmTop + '</td>'
		    +'<td class="tac">' + data[i].menuNm + '</td>'
		    +'<td class="tac">' + data[i].userDeptCd + '</td>'
		    +'<td class="tac">' + data[i].userDeptNm + '</td>'
		    +'<td class="tac">' + data[i].userId + '</td>'
		    +'<td class="tac">' + data[i].userNm + '</td>'
		    +'<td class="tac">' + data[i].authYn + '</td>'
		    +'<td class="tac">' + data[i].hstDtmC + '</td>'
		    +'<td class="tac">' + data[i].maxAccessDtm + '</td>'
		    +'<td class="tac">' + data[i].hstDtmD + '</td>'
		    +'<td>' + data[i].srNoC + '</td>'
		    +'<td>' + data[i].srNoD + '</td>'
		    +'</tr>';
	}
	
    return html;
}

function makeAuditConditionJSON(code) {
	
	const appCdList = $('#appCd').val();
	let appCd = [];
	
	if(appCdList[0] == 'all'){
		$("option[name='menus']").each(function(i) {
			appCd.push($(this).val());
		});
	} else {
		appCd = appCdList;
	}
	const authYn = $('#authYn option:selected').val();
	const subMenuExclYn = $('#subMenuExclYn option:selected').val();
	const userDeptCd = $('#userDeptCd').val();
	const userDeptNm = $('#userDeptNm').val();
	const userId = $('#userId').val();
	const userNm = $('#userNm').val();
	const criteria = $('#criteria').val();
	const startDate = $('#startDate').val();
	const endDate = $('#endDate').val();

	let pageNo = currentPage;
	if (code == 2) { // csv download
		pageNo = 0;
	}

	let json = {
		"appCd" : appCd,
		"authYn" : authYn,
		"subMenuExclYn" : subMenuExclYn,
		"userDeptCd" : userDeptCd,
		"userDeptNm" : userDeptNm,
		"userId" : userId,
		"userNm" : userNm,
		"criteria" : criteria,
		"startDate" : startDate,
		"endDate" : endDate,
		"pageSize" : pageSize,
		"pageNo" : pageNo,
	};

	return json;
}

function chgPage(val){
	location.href = "/audit/auth-"+val;
}

function initDaterangepicker() {
	const start = moment().subtract(29, 'days');
	const end = moment();

	$('.dateType').daterangepicker({
		startDate:start,
		endDate:end,
		ranges:{
		'오늘': [moment(), moment()],
		'어제': [moment().subtract(1, 'days'), moment().subtract(1, 'days')],
		'7일전': [moment().subtract(6, 'days'), moment()],
		'30일전': [moment().subtract(29, 'days'), moment()],
		'이번달': [moment().startOf('month'), moment().endOf('month')],
		'지난달': [moment().subtract(1, 'month').startOf('month'), moment().subtract(1, 'month').endOf('month')]
		},
		startDate: moment().startOf('days').add(-29, 'days'),
		endDate: moment().startOf('hour'),
		locale: {
			monthNames:['1월','2월','3월','4월','5월','6월','7월','8월','9월','10월','11월','12월'],
			daysOfWeek:['일','월','화','수','목','금','토'],
			format:'YYYY-MM-DD',
			cancelLabel:'취소',
			applyLabel:'확인'
		}
	}, cb);

	cb(start, end);
}

function cb(start, end) {
	$('.dateType').html(start.format('YYYY-MM-DD') + '|' + end.format('YYYY-MM-DD'));
	
	$('#startDate').val(start.format('YYYYMMDD'));
	$('#endDate').val(end.format('YYYYMMDD'));
}

function makeComma(str) {
	var str = String(str);
	return str.replace(/(\d)(?=(?:\d{3})+(?!\d))/g, "$1,");
}

</script>
</head>
<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>

<div class="wrd_content">
	<input type="hidden" id="pageNum" name="pageNum" />
	<input type="hidden" id="pageLast" name="pageLast" />
	
	<%-- 상단 탭 및 검색 조건 영역 --%>

	<div class="wrd_data">
		<div class="wrd_data_top tab rel h50">
			<ul>
				<li class="on dicMng" data-id="table01" onclick="chgPage('mart')">권한 현황</li>
				<li class="dicMng" data-id="table02" onclick="chgPage('record')">권한 변경 이력</li>
			</ul>
		</div>
		
		<div class="wrd_data_top tab "></div>
		
		<div class="wrd_data_tbl mt0">
			<div class="wrd_data_tbl_iiner">
				<table>
					<colgroup>
						<col width="15%">
						<col width="18%">
						<col width="15%">
						<col width="18%">
						<col width="15%">
						<col width="18%">
					</colgroup>
					<tbody class="view_tbl">
						<tr>
							<th>메뉴</th>
							<td colspan="3">
								<select class="select" title="" id="appCd" name="appCd" style="width:100%;" multiple="multiple">
									<option id="all" value="all">전체</option>
									<option value="rltm_mntg" name="menus">실시간 모니터링</option>
									<option value="extr_ta" name="menus">외부 텍스트 분석</option>
									<option value="ai_mdl_anls" name="menus">AI 모델 분석</option>
									<option value="wpbdalertuser" name="menus">Issue Alert 사용자</option>
									<option value="frg_fi_news" name="menus">관심뉴스 수집/분석</option>
									<option value="app_rvw" name="menus">앱 리뷰 모니터링</option>
									<option value="wonmapsy" name="menus">WON맵시(Mapsy)</option>
									<option value="wpbdtotinfo" name="menus">Total Inform</option>
								</select>
							</td>
							<th>권한보유여부</th>
							<td>
								<select title="" id="authYn" name="authYn" style="width:100%;">
									<option value="ALL">전체</option>
									<option value="Y">Y</option>
									<option value="N">N</option>
								</select>
							</td>
						</tr>
						<tr>
							<th>조회 기간</th>
							<td>
								<select title="" id="criteria" name="criteria" style="width:100%;">
									<option value="" style="text-align: center;">====== 기준 ======</option>
									<option value="1">권한부여일</option>
									<option value="2">최종접속일</option>
									<option value="3">권한회수일</option>
								</select>
							</td>
							<td colspan="2">
								<input type="text" name="searchDay" id="searchDay" class="infoArea dateType w100per">
								<input type="hidden" name="startDate" id="startDate"/>
								<input type="hidden" name="endDate" id="endDate"/>
							</td>
							<th>하위메뉴 표출</th>
							<td>
								<select title="" id="subMenuExclYn" name="subMenuExclYn" style="width:100%;">
									<option value="Y">N</option>
									<option value="N">Y</option>
								</select>
							</td>
						</tr>
						<tr>
							<th>부서명</th>
							<td>
								<input type="text" style="width: 100%" id="userDeptNm" onkeypress="if(event.keyCode==13){search(1);}" />
							</td>
							<th>부서 코드</th>
							<td>
								<input type="text" style="width: 100%" id="userDeptCd" onkeypress="if(event.keyCode==13){search(1);}" />
							</td>
						</tr>
						<tr>
							<th>사용자명</th>
							<td>
								<input type="text" style="width: 100%" id="userNm" onkeypress="if(event.keyCode==13){search(1);}" />
							</td>
							<th>행번</th>
							<td>
								<input type="text" style="width: 100%" id="userId" onkeypress="if(event.keyCode==13){search(1);}" />
							</td>
						</tr>
					</tbody>
				</table>
				<div class="tac mt20"> 
					<a href="#" class="icoBtn wd115 bg_blue2 ico_search" id="btn_search" name="btn_search">
						<span class="white">조회</span>
					</a>     
				</div>
			</div>
		</div>
	</div>
	
	<%-- 하단 데이터 테이블 영역 --%>
	<div class="wrd_data">
		<div class="wrd_data_top">	
			<h3>전체 <span id="totCnt" class="ml5"><b id="is_dataCount"></b> 건</span></h3>
			<div class="wrd_data_top_right" id="btn_download_area">
				<a href="javascript:void(0)" class="icoBtn wd130 bor_green ico_download" id="excel" ><span class="green">엑셀 다운로드</span></a>
			</div>
		</div>
	
		<div class="wrd_data_tbl">
			<div class="wrd_data_tbl_iiner" >
				<table id="metaTblListHeader" class="bor_BNo">
					<colgroup>
						<col width="3%">
						<col width="9%">
						<col width="9%">
						<col width="5%">
						<col width="9%">
						<col width="6%">
						<col width="5%">
						<col width="5%">
						<col width="7%">
						<col width="7%">
						<col width="7%">
						<col width="12%">
						<col width="13%">
					</colgroup>
					<thead>
						<tr>
							<th>
								<a>순번</a>
							</th>
							<th>
								<a>최상위메뉴명</a>
							</th>
							<th>
								<a>하위메뉴명</a>
							</th>
							<th>
								<a>부서코드</a>
							</th>
							<th>
								<a>부서명</a>
							</th>
							<th>
								<a>행번</a>
							</th>
							<th>
								<a>사용자명</a>
							</th>
							<th>
								<a>권한존재여부</a>
							</th>
							<th>
								<a>권한부여일</a>
							</th>
							<th>
								<a>최종접속일</a>
							</th>
							<th>
								<a>권한회수일</a>
							</th>
							<th>
								<a>권한부여사유</a>
							</th>
							<th>
								<a>권한회수사유</a>
							</th>
						</tr>
					</thead>
				</table>
			</div>
			
			<div class="wrd_data_tbl_iiner line14">
				<table id="metaTblListTable" class="bor_TNo">
					<colgroup>
						<col width="3%">
						<col width="9%">
						<col width="9%">
						<col width="5%">
						<col width="9%">
						<col width="6%">
						<col width="5%">
						<col width="5%">
						<col width="7%">
						<col width="7%">
						<col width="7%">
						<col width="12%">
						<col width="13%">
					</colgroup>
					<tbody class="dataList blue_ver" id="dataList">

					</tbody>
				</table>
				
				<div class="paging" id="pagingCol"></div>
                
			</div>
		</div>
	</div>
	
	
</div>

<c:import url="../itg_bottom.jsp"/>
</body>
</html>