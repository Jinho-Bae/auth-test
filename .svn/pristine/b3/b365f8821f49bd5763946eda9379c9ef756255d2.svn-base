<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/itg_head.jsp" %>

<script type="text/javascript">

$(document).ready(function(){

	// 검색
	search(0);
	
	$("#btn_search").click(function(){
		pageSettingSearch();
	});

	//날짜설정
	var start = moment().subtract(29, 'days');
	var end = moment();
	
	function cb(start, end) {
		$('.dateType').html(start.format('YYYY-MM-DD') + '|' + end.format('YYYY-MM-DD'));
		
		$('#searchStaDtFrom').val(start.format('YYYYMMDD'));
		$('#searchStaDtTo').val(end.format('YYYYMMDD'));
	}
	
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
	
	//CSV다운로드
	$("#btn_download").click(function(){
		exeDownload();
	});

	//검색조건 변경 시 다운로드 버튼 안보이게 처리
	$('#appCd, #searchDay, #searchUserDeptCd, #searchUserDeptNm, #searchUserId, #searchUserNm').on('propertychange change keyup paste input', function() { //텍스트 변경
		$("#btn_download_area").hide();
	});
});

/* ============ 데이터 불러오기 및 서치 ============ */

var totalCnt = "";
var currentPage = 1;

//조회버튼 클릭하여 검색 시 페이지 초기화 처리 및 엑셀 다운로드 버튼 활성화
function pageSettingSearch() {
	currentPage = 1;
	
	$.ajax({
		type: "POST",
		url: "/audit/api/auth-record-count",
		contentType: "application/json;charset=UTF-8",
		data: JSON.stringify(getAuditConditionJSON()),
		success: function(outerData) {
			// 여기서 총 페이지 수 세팅
			totalCnt = outerData;
			$('#is_dataCount').html( makeComma(totalCnt) );
			if(totalCnt == 0){ // 0건일 때 다운로드 버튼 안보이게
				$("#btn_download_area").hide();
			}else{
				$("#btn_download_area").show();
			}
			paging();
			dataSetting();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			alert(errorThrown);
		}
	});
}

function getAuditConditionJSON(code){
	if (code == 0) {
		var searchFrom = moment().subtract(29, 'days').format('YYYYMMDD');
		var searchTo = moment().format('YYYYMMDD');
		var menuList = [];
		var pageSize = 10;
		var pageNo = 1;
		
		$("option[name='menus']").each(function(i) {
			menuList.push($(this).val());
		});
		
		return {
			"appCdList" : menuList,
			"srcFrom" : searchFrom,
			"srcTo" : searchTo,
			"srcUserDeptCd" : $('#searchUserDeptCd').val(),
			"srcUserDeptNm" : $('#searchUserDeptNm').val(),
			"srcUserId" : $('#searchUserId').val(),
			"srcUserNm" : $('#searchUserNm').val(),
			"pageSize" : pageSize,
			"pageNo" : pageNo,
			"totalCnt" : totalCnt
		};
	} else {
		auditConditionJSON = makeAuditConditionJSON();
	}

	return auditConditionJSON;
}

function search(code) {
	$.ajax({
		type: "POST",
		url: "/audit/api/auth-record-count",
		contentType: "application/json;charset=UTF-8",
		data: JSON.stringify(getAuditConditionJSON(code)),
		success: function(outerData) {
			// 여기서 총 페이지 수 세팅
			totalCnt = outerData;
			$('#is_dataCount').html( makeComma(totalCnt) );
			paging();
			dataSetting();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			alert(errorThrown);
		}
	});
}

function dataSetting(){
	$.ajax({
		type: "POST",
		url: "/audit/api/auth-record",
		contentType: "application/json;charset=UTF-8",
		data: JSON.stringify(getAuditConditionJSON()),
		success: function(innerData) {
			let html;
			if(!innerData || innerData.length == 0) {
				html += "<tr><td colspan=13 class='tac'> 데이터가 없습니다. </td></tr>";
			} else {
				html = makeHTML(innerData);
			}
			$('#dataList').html(html);
		},
		error: function(jqXHR, textStatus, errorThrown) {
			alert(errorThrown);
		}
	});
}

function makeHTML(data) {
	let html;

	for ( let i in data ) {
		html += '<tr>'
			+'<td class="tac">' + data[i].rn + '</td>'
			+'<td class="tac">' + data[i].hstDtm + '</td>'
			+'<td class="tac">' + data[i].userDeptCd + '</td>'
			+'<td class="tac">' + data[i].userDeptNm + '</td>'
			+'<td class="tac">' + data[i].userId + '</td>'
			+'<td class="tac">' + data[i].userNm + '</td>'
		    +'<td class="tac">' + data[i].menuNmTop + '</td>'
		    +'<td class="tac">' + data[i].menuNm + '</td>'
		    +'<td class="tac">' + data[i].hstCud + '</td>'
		    +'<td>' + data[i].srNo + '</td>'
		    +'</tr>';
	}
	
    return html;
}

function makeAuditConditionJSON() {

	const appCdList = $('#appCd').val();
	var searchFrom = $('#searchStaDtFrom').val();
	var searchTo = $('#searchStaDtTo').val();
	var selectMenus = [];
	
	if(appCdList[0] == 'all'){
		$("option[name='menus']").each(function(i) {
			selectMenus.push($(this).val());
		});
	}else{
		selectMenus = appCdList;
	}

	//페이징 처리
	var pageSize = 10;
	var pageNo = currentPage;
	
	let json = {
		"appCdList" : selectMenus,
		"srcFrom" : searchFrom,
		"srcTo" : searchTo,
		"srcUserDeptCd" : $('#searchUserDeptCd').val(),
		"srcUserDeptNm" : $('#searchUserDeptNm').val(),
		"srcUserId" : $('#searchUserId').val(),
		"srcUserNm" : $('#searchUserNm').val(),
		"pageSize" : pageSize,
		"pageNo" : pageNo,
		"totalCnt" : totalCnt
	};

	return json;
}

/* ============ 페이징 처리 ==========*/
function paging(){
	var pageCount = 10;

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

function pageMove(pageNum){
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
	search();
}

function chgPage(val){
	location.href = "/audit/auth-"+val;
}

function makeComma(str) {
	var str = String(str);
	return str.replace(/(\d)(?=(?:\d{3})+(?!\d))/g, "$1,");
}

/* ============ 엑셀 다운로드 ==========*/
function exeDownload(){

	const appCdList = $('#appCd').val();
	var selectMenus = [];
	
	if(appCdList[0] == 'all'){
		$("option[name='menus']").each(function(i) {
			selectMenus.push($(this).val());
		});
	}else{
		selectMenus = appCdList;
	}
	
	if(confirm('권한 변경 이력 조회 결과를 다운로드 하시겠습니까?')){
		const param = 'appCdList='+selectMenus
		        +'&srcFrom='+$('#searchStaDtFrom').val()
				+'&srcTo='+$('#searchStaDtTo').val()
				+'&srcUserDeptCd='+$('#searchUserDeptCd').val()
				+'&srcUserDeptNm='+$('#searchUserDeptNm').val()
				+'&srcUserId='+$('#searchUserId').val()
				+'&srcUserNm='+$('#searchUserNm').val()
				+'&totalCnt='+totalCnt;
		const url = '/audit/auth-record/download?' + param;
		window.location = url;
	}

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
				<li class="dicMng" data-id="table01" onclick="chgPage('mart')">권한 현황</li>
				<li class="on dicMng" data-id="table02" onclick="chgPage('record')">권한 변경 이력</li>
			</ul>
		</div>
		
		<div class="wrd_data_top tab "></div>
		
		<div class="wrd_data_tbl mt0">
			<div class="wrd_data_tbl_iiner">
				<table>
					<colgroup>
						<col width="15%">
						<col width="35%">
						<col width="15%">
						<col width="35%">
					</colgroup>
					<tbody class="view_tbl">
						<tr>
							<th>메뉴</th>
							<td>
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
							<th>조회기간</th>
							<td>
								<input type="text" name="searchDay" id="searchDay" class="infoArea dateType w100per">
								<input type="hidden" name="searchStaDtFrom" id="searchStaDtFrom"/>
								<input type="hidden" name="searchStaDtTo" id="searchStaDtTo"/>
							</td>
						</tr>
						<tr>
							<th>부서명</th>
							<td>
								<input type="text" style="width: 100%" id="searchUserDeptNm" onkeypress="if(event.keyCode==13){pageSettingSearch();}"/>
							</td>
							<th>부서 코드</th>
							<td>
								<input type="text" style="width: 100%" id="searchUserDeptCd" onkeypress="if(event.keyCode==13){pageSettingSearch();}"/>
							</td>
						</tr>
						<tr>
							<th>사용자명</th>
							<td>
								<input type="text" style="width: 100%" id="searchUserNm" onkeypress="if(event.keyCode==13){pageSettingSearch();}"/>
							</td>
							<th>행번</th>
							<td>
								<input type="text" style="width: 100%" id="searchUserId" onkeypress="if(event.keyCode==13){pageSettingSearch();}"/>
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
				<a href="#" class="icoBtn wd130 bor_green ico_download" id="btn_download" name="btn_download"><span class="green">엑셀 다운로드</span></a>
			</div>
		</div>
	
		<div class="wrd_data_tbl">
			<div class="wrd_data_tbl_iiner" >
				<table id="metaTblListHeader" class="bor_BNo">
					<colgroup>
						<col width="4%">
						<col width="6%">
						<col width="4%">
						<col width="8%">
						<col width="6%">
						<col width="5%">
						<col width="8%">
						<col width="8%">
						<col width="4%">
						<col width="8%">
					</colgroup>
					<thead>
						<tr>
							<th>순번</th>
							<th>일자</th>
							<th>부서코드</th>
							<th>부서명</th>
							<th>행번</th>
							<th>사용자명</th>
							<th>최상위메뉴명</th>
							<th>하위메뉴명</th>
							<th>부여/회수 구분</th>
							<th>사유</th>
						</tr>
					</thead>
				</table>
			</div>
			
			<div class="wrd_data_tbl_iiner line14">
				<table id="metaTblListTable" class="bor_TNo">
					<colgroup>
						<col width="4%">
						<col width="6%">
						<col width="4%">
						<col width="8%">
						<col width="6%">
						<col width="5%">
						<col width="8%">
						<col width="8%">
						<col width="4%">
						<col width="8%">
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