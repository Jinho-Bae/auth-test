<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%><%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%@ include file="/WEB-INF/jsp/itg_head.jsp" %>

<style>
.mapped {
	text-decoration:underline;
	font-weight:bold;
}
.unMapped {
	padding-left:10px
}

</style>

	<script type="text/javascript">
		function isExistSpecialChar(str) {
			var regExp = /[\{\}\[\]\/?.,;:|\)*~`!^\-+<>@\#$%&\\\=\(\'\"]/gi;
			return (regExp.test(str));
		}
	
		/*신규등록 - 사용안함*/
		function popUpModiCode4(){
			$(".mask2").fadeIn();
			// openPop('layer','popupShowScript');
			openPop('layer','aihubData_Write_re4');
		}

		//페이지 이동
		function fnPageMove(page){
			$("#pageNo").val(page);
			$("#userSearchFrm").prop("action", "/user/userList.do");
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

			//CSV 다운로드
			$("#csvDownload").click(function(){
				try {
					let frmJsonData = $("#userSearchFrm").serializeObject();
					let sUrl = "<c:url value='/user/downloadUserCsv.do'/>";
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
				$("#userSearchFrm").prop("action", "/user/userList.do");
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
				if ($("#searchComNm").val() == "GRPNM") {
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
						case 'menu0depth' :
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

					//일괄체크 해제 및 기존 자식메뉴 출력된거 클리어 (자식뿐 아니라 손주, 증손주,... 모두 클리어)
					for (i=5 ; i>targetMenuDepth-1 ; i--) {
						$("#menu" + i + "depth input:checkbox[name='viewAllChk']").prop("checked",false);
						$("#menu" + i + "depth input:checkbox[name='editAllChk']").prop("checked",false);
						$("#menu" + i + "depth tbody").eq(1).empty();
					}

					//menuAllTbl에서 자식메뉴를 추출하여 append한다.
					var dataTrObj = $("#menuAllTbl tr");
					var trObj;
					var vcId;
					var ecId;
					$.each(dataTrObj, function(index) {
						//clone()안해주면, #menuAllTbl에서 한번 빼먹은 tr은 없는걸로 인식한다.
						trObj = $(this).clone();
						//checkbox의 id 및 label의 for를 동적으로 부여해줘야 한다. 
						vcId = 'vc_' + $(this).attr("appCd") + '_' + $(this).attr("menuCd");
						ecId = 'ec_' + $(this).attr("appCd") + '_' + $(this).attr("menuCd");
						trObj.find("input:checkbox[name='tmpViewAuthYn']").eq(0).attr("id",vcId).next().attr("for",vcId);
						trObj.find("input:checkbox[name='tmpEditAuthYn']").eq(0).attr("id",ecId).next().attr("for",ecId);

						//①0depth : 선택한appCd + targetMenuDepth로 조회
						if (targetMenuDepth == 1) {
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth"))) {
								$("#" + targetDivId + " tbody").eq(1).append(trObj);
							}
						}
						//②1depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 2) {
							menuCdPrefix = menuCd.substr(0,4);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append(trObj);
							}
						}

						//③2depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 3) {
							menuCdPrefix = menuCd.substr(0,8);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append(trObj);
							}
						}

						//④3depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 4) {
							menuCdPrefix = menuCd.substr(0,12);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append(trObj);
							}
						}

						//⑤4depth : 선택한appCd + menuCd + targetMenuDepth로 조회
						if (targetMenuDepth == 5) {
							menuCdPrefix = menuCd.substr(0,16);
							if (appCd == $(this).attr("appCd") && targetMenuDepth == Number($(this).attr("menuDepth")) && $(this).attr("menuCd").indexOf(menuCdPrefix) == 0) {
								$("#" + targetDivId + " tbody").eq(1).append(trObj);
							}
						}
					});
				} catch(e) {
					console.log(e);
				} finally {
					scrollOverset();
					toggleChkAll("View"); 
					toggleChkAll("Edit");
					return false;	//anchor 기본 이벤트 차단
				}
			});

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

			// page 당 보여줄 data수 변경
			$('#pageSizeSelect').on('change', function(){
				pageSize = this.value;
				console.log(pageSize);
				$('#pageSize').val(pageSize);
				fnPageMove(1);
			});
			// 검색 후 pageSize 유지
			$('#pageSizeSelect option[value="${userVO.pageSize}"]').prop('selected', true);	   		

			//appCD 강제 클릭
			var choiseAppCd = $("#searchAppCd").val();
			if ($("span.appcdSpan[appCd='"+choiseAppCd+"']").length == 1) {
				$("span.appcdSpan[appCd='"+choiseAppCd+"']").eq(0).css("color","blue");
				$("span.appcdSpan[appCd='"+choiseAppCd+"']").eq(0).trigger("click");
			}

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
				var trimSearchWord = $.trim($("#searchWord").val());
				if (trimSearchWord=='') {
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
				$("#userSearchFrm").prop("action", "/user/userList.do");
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
				url = "/user/mergeMenuAuthJson.do";
				$("#menuAuthMergeUserId").val($("#searchUserId").val());
				$("#menuAuthMergeGrpId").val($("#searchGrpId").val());
				$("#menuAuthMergeSrNo").val($("#srNo").val());
				$("#menuAuthMergeUpdDesc").val($("#updDesc").val());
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

		//사용자선택
		$(document).on("click", "#userListTbody td", function(){
			var appCd		= $(this).attr("appCd");
			var userComDis	= $(this).closest("tr").attr("userComDis");
			var userDeptNm	= $(this).closest("tr").attr("userDeptNm");
			var userNm		= $(this).closest("tr").attr("userNm");
			var userId		= $(this).closest("tr").attr("userId");
			if (!(userId)) { userId = $("#searchUserId").val(); }
			var grpId		= $(this).closest("tr").attr("grpId");
			if (!(grpId)) { grpId = $("#searchGrpId").val(); }
			$("#searchAppCd").val(appCd);
			//userId가 있을 경우엔 userId만 넘기고, grpId는 넘기지 않는다.
			if (userId != '') {
				$("#searchUserId").val(userId);
				$("#searchGrpId").val('');
			} else {
				if (grpId != '') {
					$("#searchUserId").val('');
					$("#searchGrpId").val(grpId);
				}
			}
			
			$("#userSearchFrm").prop("action", "/user/userList.do");
			$("#userSearchFrm").submit();
		});

		//히든 데이터 일괄 처리
		function hiddenChkUpdateTotal(checkbox) {
			var chkName		= checkbox.attr("name");
			var appCd		= checkbox.closest("tr").attr("appCd");
			var menuCd		= checkbox.closest("tr").attr("menuCd");
			var menuDepth	= checkbox.closest("tr").attr("menuDepth");
			var flag		= checkbox.prop("checked");
			var ynValue		= (flag == true) ? "Y" : "N";
			var menuCdPrefix;

			var hiddenTr;
			//depth가 0일때는 appCd만으로 비교하여 체크
			if (menuDepth == 0) {
				hiddenTr = $("#menuAllTbl tr[appCd='"+appCd+"']");
			//depth가 1이상일땐 appCd와 menuCd조합으로 비교하여 체크
			} else {
				menuCdPrefix = menuCd.substring(0,menuDepth*4);
				hiddenTr = $("#menuAllTbl tr[appCd='"+appCd+"'][menuCd^='"+menuCdPrefix+"']");
			}

			//hiddenTr.find("td").css("border","1px dotted red");

			if (chkName == 'tmpViewAuthYn') {
				hiddenTr.find("input[name='viewAuthYn']").val(ynValue);
				hiddenTr.find("input[name='tmpViewAuthYn'][disabled!='disabled']").prop("checked",flag);
			} else if (chkName == 'tmpEditAuthYn') {
				hiddenTr.find("input[name='editAuthYn']").val(ynValue);
				hiddenTr.find("input[name='tmpEditAuthYn'][disabled!='disabled']").prop("checked",flag);
			}
		}

		//tmpViewAuthYn 클릭시 자식메뉴들 모두를 view체크 해야함
		$(document).on("click", "input:checkbox[name='tmpViewAuthYn']", function(){
			$(this).removeClass("cks1");
		//	cksToggle(this, false);
			var appCd		= $(this).closest("tr").attr("appCd");
			var menuCd		= $(this).closest("tr").attr("menuCd");
			var menuDepth	= $(this).closest("tr").attr("menuDepth");
			var flag = $(this).prop("checked");

			//step1 : 히든메뉴들 일괄 처리 (단, disabled처리된 checkbox는 패스)
			hiddenChkUpdateTotal($(this));

			//step2 : 아래는 펼쳐진 메뉴에대해서만 처리 (자기 자신보다 낮은 단계의 DIV의 checkBox를 일괄 변환 (단, disabled처리된 checkbox는 패스))
			for (var i=(Number(menuDepth)+1) ; i<5 ; i++) {
				//자신의 자식들만 제어할수 있다.
				if (i==1) {
					//1단계는 appCd로만 체크
					$("#menu" + i + "depth input:checkbox[name='tmpViewAuthYn'][disabled!='disabled']").each(function() {
						if ($(this).closest("tr").attr("appCd") == appCd) {
							$(this).prop("checked",flag);
						}
					});
				} else {
					//2~5단계는 appCd와 menucdPrefix로 체크
					$("#menu" + i + "depth input:checkbox[name='tmpViewAuthYn'][disabled!='disabled']").each(function() {
						if ($(this).closest("tr").attr("appCd") == appCd && ($(this).closest("tr").attr("menuCd").indexOf(menuCd.substring(0,(i-1)*4)) == 0)) {							$(this).prop("checked",flag);
						}
					});
				}
			}

			//만약 체크해제될시엔 짝꿍edit 및 자식들의 edit체크도 해제되어야 한다.
			if (flag == false) {
				var friendCheckbox = $(this).closest("td").find("input[name='tmpEditAuthYn']").eq(0);
				friendCheckbox.prop("checked", flag);
				//step1 : 히든메뉴들 일괄 처리 (단, disabled처리된 checkbox는 패스)
				hiddenChkUpdateTotal(friendCheckbox);
				//step2 : 아래는 펼쳐진 메뉴에대해서만 처리 (자기 자신보다 낮은 단계의 DIV의 checkBox를 일괄 변환 (단, disabled처리된 checkbox는 패스))
				for (var i=(Number(menuDepth)+1) ; i<5 ; i++) {
					//자신의 자식들만 제어할수 있다.
					if (i==1) {
						//1단계는 appCd로만 체크
						$("#menu" + i + "depth input:checkbox[name='tmpEditAuthYn'][disabled!='disabled']").each(function() {
							if ($(this).closest("tr").attr("appCd") == appCd) {
								$(this).prop("checked",flag);
							}
						});
					} else {
						//2~5단계는 appCd와 menucdPrefix로 체크
						$("#menu" + i + "depth input:checkbox[name='tmpEditAuthYn'][disabled!='disabled']").each(function() {
							if ($(this).closest("tr").attr("appCd") == appCd && ($(this).closest("tr").attr("menuCd").indexOf(menuCd.substring(0,(i-1)*4)) == 0)) {							$(this).prop("checked",flag);
							}
						});
					}
				}
			}	
			cngCheckboxType(this, "View");
			if (flag == false) cngCheckboxType(this, "Edit");

		});
		//tmpEditAuthYn 클릭시 자식메뉴들 모두를 view체크 해야함
		$(document).on("click", "input:checkbox[name='tmpEditAuthYn']", function(){
			$(this).removeClass("cks1");
		//	cksToggle(this, false);
			var appCd		= $(this).closest("tr").attr("appCd");
			var menuCd		= $(this).closest("tr").attr("menuCd");
			var menuDepth	= $(this).closest("tr").attr("menuDepth");
			var flag = $(this).prop("checked");

			//step1 : 히든메뉴들 일괄 처리 (단, disabled처리된 checkbox는 패스)
			hiddenChkUpdateTotal($(this));

			//step2 : 아래는 펼쳐진 메뉴에대해서만 처리 (자기 자신보다 낮은 단계의 DIV의 checkBox를 일괄 변환 (단, disabled처리된 checkbox는 패스))
			for (var i=(Number(menuDepth)+1) ; i<5 ; i++) {
				//자신의 자식들만 제어할수 있다.
				if (i==1) {
					//1단계는 appCd로만 체크
					$("#menu" + i + "depth input:checkbox[name='tmpEditAuthYn'][disabled!='disabled']").each(function() {
						if ($(this).closest("tr").attr("appCd") == appCd) {
							$(this).prop("checked",flag);
						}
					});
				} else {
					//2~5단계는 appCd와 menucdPrefix로 체크
					$("#menu" + i + "depth input:checkbox[name='tmpEditAuthYn'][disabled!='disabled']").each(function() {
						if ($(this).closest("tr").attr("appCd") == appCd && ($(this).closest("tr").attr("menuCd").indexOf(menuCd.substring(0,(i-1)*4)) == 0)) {
							$(this).prop("checked",flag);
						}
					});
				}
			}

			//만약 체크될시엔 짝꿍view 및 자식들의 view가 체크되어야 한다.
			if (flag == true) {
				var friendCheckbox = $(this).closest("td").find("input[name='tmpViewAuthYn']").eq(0);
				friendCheckbox.prop("checked", flag).removeClass("cks1");
				//step1 : 히든메뉴들 일괄 처리 (단, disabled처리된 checkbox는 패스)
				hiddenChkUpdateTotal(friendCheckbox);
				//step2 : 아래는 펼쳐진 메뉴에대해서만 처리 (자기 자신보다 낮은 단계의 DIV의 checkBox를 일괄 변환 (단, disabled처리된 checkbox는 패스))
				for (var i=(Number(menuDepth)+1) ; i<5 ; i++) {
					//자신의 자식들만 제어할수 있다.
					if (i==1) {
						//1단계는 appCd로만 체크
						$("#menu" + i + "depth input:checkbox[name='tmpViewAuthYn'][disabled!='disabled']").each(function() {
							if ($(this).closest("tr").attr("appCd") == appCd) {
								$(this).prop("checked",flag);
							}
						});
					} else {
						//2~5단계는 appCd와 menucdPrefix로 체크
						$("#menu" + i + "depth input:checkbox[name='tmpViewAuthYn'][disabled!='disabled']").each(function() {
							if ($(this).closest("tr").attr("appCd") == appCd && ($(this).closest("tr").attr("menuCd").indexOf(menuCd.substring(0,(i-1)*4)) == 0)) {	
								$(this).prop("checked",flag);
							}
						});
					}
				}
			} else {
				var friendCheckbox = $(this).closest("td").find("input[name='tmpViewAuthYn']").eq(0);
				//friendCheckbox.prop("checked", false);
			}

			cngCheckboxType(this, "Edit");
			if (flag == true) cngCheckboxType(this, "View");
						
		});

		
		function cngCheckboxType(obj, kind){
			const prefix = "menu";
			const suffix = "depth";  
			const depth = $(obj).closest("div.wrd_data_tbl").attr("id").replace(prefix, "").replace(suffix, "");
			if (depth == undefined) return;
				
			childToggle(obj, kind, depth);			
			if (parseInt(depth) == 0) {
				cksToggle(obj, false, $(obj).prop("checked"));
				toggleChkAll(kind);
				return;
			}
						
			for (let j=parseInt(depth); j>-1; j--){
				const cObj = $(obj).closest("div[class=wrd_depth]").find("div[id=menu" + j.toString() + "depth]");
				const cbox = $(cObj).find("tbody.dataList input[type=checkbox]");
				var chkTrue = 0;
				var chkFalse = 0;  
				var isCks = false;
				$.each(cbox, function(idx) {
					if ($(this).attr("disabled") == "disabled"){
					} else if ($(this).hasClass("cks1")){
						isCks = true;
					} else {
						if ($(this).attr("name").toLowerCase().indexOf(kind.toLowerCase()) > -1) {
							if ($(this).prop("checked")){
								chkTrue++;
							} else {
								chkFalse++;
							}
						}
					}
				}); 
				
				const pObj = $(obj).closest("div[class=wrd_depth]").find("div[id=menu" + (j-1).toString() + "depth]");
				const aTr = $(pObj).find("tr[class=active] input[name=tmp" + kind + "AuthYn]");
				
				if (chkTrue > 0 && chkFalse > 0 || isCks ) toggleChkBox(aTr, 1, kind, true, false);
				if (chkTrue == 0 && chkFalse > 0 && isCks == false) toggleChkBox(aTr, 2, kind, false, false);
				if (chkTrue > 0 && chkFalse == 0 && isCks == false) toggleChkBox(aTr, 3, kind, true, true);
			}

			/*
			const cbox = $(wrdData).find("tbody.dataList input[type=checkbox]");
			var chkTrue = 0;
			var chkFalse = 0;  
			var isCks = false;
			$.each(cbox, function(idx) {
				if ($(this).attr("disabled") == "disabled"){
				} else if ($(this).hasClass("cks1")){
					isCks = true;
				} else {
					if ($(this).attr("name").toLowerCase().indexOf(kind.toLowerCase()) > -1) {
						if ($(this).prop("checked")){
							chkTrue++;
						} else {
							chkFalse++;
						}
					}
				}
			}); 
			
			if (parseInt(depth) > 0){
				const pDepth = parseInt(depth);
				for (let j=pDepth-1; j>-1; j--){
					const pObj = $(obj).closest("div[class=wrd_depth]").find("div[id=menu" + j.toString() + "depth]");
					const aTr = $(pObj).find("tr[class=active] input[name=tmp" + kind + "AuthYn]");
					if (chkTrue > 0 && chkFalse > 0 || isCks ) toggleChkBox(aTr, 1, kind);
					if (chkTrue == 0 && chkFalse > 0 && isCks == false) toggleChkBox(aTr, 2, kind);
					if (chkTrue > 0 && chkFalse == 0 && isCks == false) toggleChkBox(aTr, 3, kind);
				}
			} else {
				cksToggle(obj, false);
				toggleChkAll(kind);
			}		
			*/
		}
		//checkbox 토글
		function toggleChkBox(obj, type, kind, chk, isYN){
			switch(type){
			case 1:
				cksToggle(obj, true, isYN);  
				$(obj).prop("checked", true); 
				break;
			case 2:  
				cksToggle(obj, false, isYN);
				$(obj).prop("checked", false).removeClass("cks1");  
				break;
			case 3:  
				cksToggle(obj, false, isYN);
				$(obj).prop("checked", true).removeClass("cks1");  
				break;
			}
			toggleChkAll(kind); 
		}
		//단계별 전체 토글
		function toggleChkAll(kind){
			for (let i=0; i<5; i++){
				const wrdData = $("div[id=menu" + i + "depth]");
				const cbox = $(wrdData).find("tbody.dataList input[type=checkbox]");
				var chkTrue = 0;
				var chkFalse = 0;  
				var isCks = false;
				$.each(cbox, function() {
					if ($(this).attr("disabled") == "disabled"){
					} else if ($(this).hasClass("cks1")){
						isCks = true;
					} else {
						if ($(this).attr("name").toLowerCase().indexOf(kind.toLowerCase()) > -1) {
							if ($(this).prop("checked")){
								chkTrue++;
							} else {
								chkFalse++;
							}
						}
					}
				}); 

				const aObj = $(wrdData).find("input[name=" + kind.toLowerCase() + "AllChk]");
				if (chkTrue == 0 && chkFalse == 0) {
					$(aObj).prop("checked", false)
				} else {
					if (chkFalse == 0 && isCks || chkTrue > 0 && chkFalse == 0  ) {
						$(aObj).prop("checked", true)
					} else {
						$(aObj).prop("checked", false)
					}
				}
			}
		}
		//하위단계 토글
		function childToggle(obj, kind, depth){ 
			const pappcd  = $(obj).closest("tr").attr("appcd");
			var pmenucd  = [];
			const pmenucds = $(obj).closest("tr").attr("menucd");
			if (pmenucds != undefined) pmenucd = pmenucds.split("_");
			for (let i=parseInt(depth)+1; i < 5; i++){
				const pObj = $(obj).closest("div[class=wrd_depth]").find("div[id=menu" + i.toString() + "depth]");
				const aTr = $(pObj).find("tr input[name=tmp" + kind + "AuthYn]");
				$.each(aTr, function() {
					const trObj = $(this).closest("tr");
					const cappcd = $(trObj).attr("appcd");
					const cmenucd = $(trObj).attr("menucd").split("_");
					let matchMenuCd = true;
					if ( parseInt(depth) > 0) {
						for (j = 0 ; j <= parseInt(depth) ; j++) {
							if ( pmenucd[j] != cmenucd[j]) {
								matchMenuCd = false;
							}
						}
					}
					if (pappcd == cappcd && matchMenuCd) {
						if ($(this).attr("disabled") == "disabled"){
						} else {
							cksToggle(this, false, $(this).prop("checked"));
							$(this).prop("checked", $(obj).prop("checked"));
						}
					}
				});
			}
		}
		//check 복합 코글
		function cksToggle(obj, kind, isYN){
			const tObj = $(obj).closest("tr");
			const appcd = $(tObj).attr("appcd");
			const menucd = $(tObj).attr("menucd");

			if (appcd == undefined || menucd == undefined) return;
			
			const grayFld =  $("table[id=menuAllTbl] tr[appcd="+appcd+"][menucd="+menucd+"] input[name=" + ($(obj).attr("name") == "tmpViewAuthYn" ? "viewGrayYn" : "editGrayYn")+ "]");
			const authFld =  $("table[id=menuAllTbl] tr[appcd="+appcd+"][menucd="+menucd+"] input[name=" + ($(obj).attr("name") == "tmpViewAuthYn" ? "viewAuthYn" : "editAuthYn") + "]");
			if (kind) {
				$(obj).addClass("cks1");
				$(grayFld).val("Y");
				$(authFld).val("Y").addClass("cks1");	

			} else {
				$(obj).removeClass("cks1");
				$(grayFld).val("N");
				$(authFld).val((isYN ? "Y":"N")).removeClass("cks1");
			}

			//const chkFld =  $("table[id=menuAllTbl] tr[appcd="+appcd+"][menucd="+menucd+"] input[name=" + $(obj).attr("name") + "]");
			//$(chkFld).prop("checked",kind);
		}
		//전체선택시 동기화
		function checkBoxSync(obj, kind){
			const prefix = "menu";
			const suffix = "depth";  
			const wrdData = $(obj).closest("div.wrd_data_tbl");
			//하위처리
			const depth = $(wrdData).attr("id").replace(prefix, "").replace(suffix, "");
			const isChecked = $(obj).prop("checked");
			for(let i=depth; i<5; i++){
				const subData = $("div[id=" + prefix + i + suffix + "]").find("input[type=checkbox]");
				$.each(subData, function() {
					if ($(this).attr("disabled") == "disabled"){
					} else {
						if (kind != "") {
							if ($(this).attr("name").toLowerCase().indexOf(kind) > -1) {
								$(this).prop("checked", isChecked);
								cksToggle(this, false);
							}
						} else {
							$(this).prop("checked", isChecked);
							cksToggle(this, false);
						}
					}					
				});
			};
			//hidden 처리
			const cbox = $(wrdData).find("div.line14 input[type=checkbox]");
			$.each(cbox, function(index) {
				if (kind != "") {
					if ($(this).attr("name").toLowerCase().indexOf(kind) > -1) {
						hiddenChkUpdateTotal($(this))
					}
				} else {
					hiddenChkUpdateTotal($(this))
				}
			});			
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

		$(document).ready(function() {
			//view 일괄체크 (disabled는 제외)
			$("input[name='viewAllChk']").click(function(){
				checkBoxSync(this, ($(this).prop("checked") ? "view" : ""));
				cngCheckboxType(this, "View");
				if ($(this).prop("checked") == false) cngCheckboxType(this, "Edit");
			});
			//edit 일괄체크 (disabled는 제외)
			$("input[name='editAllChk']").click(function(){
				checkBoxSync(this, ($(this).prop("checked") ? "" : "edit"));
				//편집누를땐 VIEW도 같이 권한부여되어야 함
				cngCheckboxType(this, "Edit");
				cngCheckboxType(this, "View");
			});
		});
	</script>
</head>

<body>
<c:import url="../itg_top.jsp"/>
<c:import url="../itg_left.jsp"/>

<div class="wrd_content">

	<form id="userSearchFrm" name="userSearchFrm" action="/user/userList.do" method="POST">
	<input type="hidden" id="pageNo" name="pageNo" value="<c:out value="${userVO.pageNo}" />"/>
	<input type="hidden" id="pageSize" name="pageSize" value="<c:out value="${userVO.pageSize}" />"/>	
	<input type="hidden" id="searchAppCd" name="searchAppCd" value="<c:out value="${userVO.searchAppCd}" />" />
	<input type="hidden" id="searchUserId" name="searchUserId" value="<c:out value="${userVO.searchUserId}" />" />
	<input type="hidden" id="searchGrpId" name="searchGrpId" value="<c:out value="${userVO.searchGrpId}" />" />
	<input type="hidden" name="colNm" value="<c:out value="${userVO.colNm}" />" />
	<input type="hidden" name="sorting" value="<c:out value="${userVO.sorting}" />" />
	<div class="wrd_search AIHUB_Admin_Search">
		<div class="wrd_search_detail1 AIHUB_Admin_Search_inner">
			<div class="chkList">
				<div class="wrd_SearchArea_T in_block">
					<label class="sel wd150 padNo txt16">
						<select class="selectpicker form-control in_block" title="::검색항목::" id="searchComNm" name="searchComNm" >
							<option value="USERNM"<c:if test="${userVO.searchComNm eq null || userVO.searchComNm eq '' || userVO.searchComNm eq 'USERNM'}"> selected</c:if>>사용자명</option>
							<option value="UESRID"<c:if test="${userVO.searchComNm eq 'UESRID'}"> selected</c:if>>행번</option>
							<option value="DEPTNM"<c:if test="${userVO.searchComNm eq 'DEPTNM'}"> selected</c:if>>부서명</option>
						</select>
					</label>
					<div class="AIHUB_input_box">
						<input class="AIHUB_input_txt" type="text" placeholder="사용자명 / 행번 / 부서명 으로 검색합니다." id="searchWord" name="searchWord" value="${userVO.searchWord}" />
					</div>
					<div class="AIHUB_btn_box">
						<button type="submit" class="searchBtn" onclick="userSearch();return false;">검색</button>
					</div>
				</div>
			</div>
		</div>
	</div>
	</form>


	<div class="wrd_data pb10">

		<div class="wrd_data_top">
<c:choose>
	<c:when test="${userVO.searchComNm eq 'USERNM'}">	<c:set var="searchComNmNm" value="사용자명" />		</c:when>
	<c:when test="${userVO.searchComNm eq 'UESRID'}">	<c:set var="searchComNmNm" value="행번" />			</c:when>
	<c:when test="${userVO.searchComNm eq 'DEPTNM'}">	<c:set var="searchComNmNm" value="부서명" />		</c:when>
</c:choose>		
			<h3>
				사용자 관리
<c:choose>
	<c:when test="${!empty fn:trim(userVO.searchComNm) or !empty fn:trim(userVO.searchWord)}">
				<span class="h3_title_sub"><span>${searchComNmNm} &gt; "${userVO.searchWord}"</span>검색 결과</span> <span id="totCnt" class="ml5"><b>${totCnt}</b> 건</span>
	</c:when>
	<c:otherwise>
				<span class="h3_title_sub"><span>검색조건 없음</span></span>
	</c:otherwise>
</c:choose>	
			</h3>
			<div class="wrd_data_top_right">
				<a href="#" class="icoBtn wd130 bor_green ico_download" id="csvDownload"><span class="green">다운로드</span></a>
			</div>
		</div>

		<div class="wrd_data_tbl">
			<div class="wrd_data_tbl_iiner wdt_ck" >
				<table id="metaTblListHeader" class="bor_BNo">
					<colgroup>
						<col width="17%"><col width="*"><col width="17%"><col width="17%"><col width="17%"><col width="17%">
					</colgroup>
					<thead>
						<tr>
							<th>
								<a href="#" class="sort_link">소속<span id="USER_COM_DIS" class="sort<c:if test="${userVO.colNm eq 'USER_COM_DIS'}"> ${userVO.sorting}</c:if>"></span></a>
							</th>
							<th>
								<a href="#" class="sort_link">부서명<span id="USER_DEPT_NM" class="sort<c:if test="${userVO.colNm eq 'USER_DEPT_NM'}"> ${userVO.sorting}</c:if>"></span></a>
							</th>
							<th>직급</th>
							<th>
								<a href="#" class="sort_link">사용자명<span id="USER_NM" class="sort<c:if test="${userVO.colNm eq 'USER_NM'}"> ${userVO.sorting}</c:if>"></span></a>
							</th>
							<th>행번</th>
							<th>권한</th>
							<th width="16px"></th>
						</tr>
					</thead>
				</table>
			</div>
			<div class="wrd_data_tbl_iiner scroll line5 user_list">
				<table id="metaTblListTable" class="bor_TNo">
					<colgroup>
						<col width="17%"><col width="*"><col width="17%"><col width="17%"><col width="17%"><col width="17%">
					</colgroup>
					<tbody class="dataList blue_ver depth_tbody02" id="userListTbody">
<c:choose>
	<c:when test="${(empty fn:trim(userVO.searchComNm) and empty fn:trim(userVO.searchWord)) or totCnt == 0}">
					<tr><td colspan="6" align="center">검색 결과가 존재하지 않습니다.</td></tr>
	</c:when>
	<c:otherwise>
		<c:forEach var="userList" items="${userList}" varStatus="status">
					<tr userComDis="${userList.USER_COM_DIS}" userDeptNm="${userList.USER_DEPT_NM}" userNm="${userList.USER_NM}" userId="${userList.USER_ID}" grpId="${userList.GRP_ID}"<c:if test="${userVO.searchUserId eq userList.USER_ID}"> class="active"</c:if><c:if test="${userVO.searchUserId eq '' and userVO.searchGrpId eq userList.GRP_ID}"> class="active"</c:if>>
						<td class="tac">${userList.USER_COM_DIS}</td>
						<td class="tac"><span title="${userList.USER_DEPT_CD}">${userList.USER_DEPT_NM}</span></td>
						<td class="tac">${userList.USER_LEVEL_NM}</td>
						<td class="tac">${userList.USER_NM}</td>
						<td class="tac"><c:if test="${userList.USER_ID != null}">${userList.USER_ID}</c:if></td>
						<td class="tac">${userList.USER_TYPE}</td>
					</tr>
		</c:forEach>
	</c:otherwise>
</c:choose>				
					</tbody>
				</table>
			</div>

			<c:if test="${totCnt > 0 }">
			<div class="page_select_nom">
				<div class="dropdown bootstrap-select w100per">
					<select name="ccl_codeGroup1" id="pageSizeSelect" class="selectpicker w100per" tabindex="-98">
						<option value="10" <c:if test="${userVO.pageSize eq '10' }">selected</c:if>>10개 보기</option>
						<option value="20" <c:if test="${userVO.pageSize eq '20' }">selected</c:if>>20개 보기</option>
						<option value="50" <c:if test="${userVO.pageSize eq '50' }">selected</c:if>>50개 보기</option>
						<option value="100" <c:if test="${userVO.pageSize eq '100' }">selected</c:if>>100개 보기</option>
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





<form id="menuAuthMergeFrm" name="menuAuthMergeFrm" method="POST">
<input type="hidden" id="menuAuthMergeUserId" name="menuAuthMergeUserId" value="" />
<input type="hidden" id="menuAuthMergeGrpId" name="menuAuthMergeGrpId" value="" />
<input type="hidden" id="menuAuthMergeSrNo" name="menuAuthMergeSrNo" value="" />
<input type="hidden" id="menuAuthMergeUpdDesc" name="menuAuthMergeUpdDesc" value="" />
	<span style="display:none;">
		<input type="radio" name="userType" value="SS"<c:if test="${searchUserMap['USER_TYPE'] eq 'SS'}"> checked</c:if> /> 슈퍼관리자
		<input type="radio" name="userType" value="SM"<c:if test="${searchUserMap['USER_TYPE'] eq 'SM'}"> checked</c:if> /> 시스템관리자
		<input type="radio" name="userType" value="MM"<c:if test="${searchUserMap['USER_TYPE'] eq 'MM'}"> checked</c:if> /> 메뉴관리자
		<input type="radio" name="userType" value="UR"<c:if test="${searchUserMap['USER_TYPE'] eq 'UR'}"> checked</c:if> /> 사용자
	</span>
<c:if test="${fn:length(menuAuthListOuterJoin) > 0}">
<table id="menuAllTbl" style="display:none;">
	<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
		<c:choose>
			<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
	<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
		<td class="showChildrenMenu pointer">
			<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>><c:if test="${menuAuth.MENU_DEPTH eq 0}"></c:if>${menuAuth.MENU_NM}</span>
			<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
		</td>
		<td>
			<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
			<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
			<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
			<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
			<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
			<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
			<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
			<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
			<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
			<div class="in_block txt14 select_box_min w100per tac">
				<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> <c:if test="${menuAuth.VIEW_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for=""></label></div>
				<div class="ckl tac">/</div>
				<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> <c:if test="${menuAuth.EDIT_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for=""></label></div>
			</div>
		</td>
	</tr>				
			</c:when>		
			<c:otherwise>
				<%-- //슈퍼관리자라 할지라도, 특정시스템의 SM인 사람의 권한들은 건드리지 못해야 한다. => 히든테이블 및 실제 보여지는 계단식 테이블의 권한에도 동일한 로직 적용 --%>
				<c:if test="${fn:contains(ssoAppSum, menuAuth.APP_CD) == true}">

					<c:choose>
						<c:when test="${admYnMap[menuAuth.APP_CD] eq 'Y'}">
	<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
		<td class="showChildrenMenu pointer">
			<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>><c:if test="${menuAuth.MENU_DEPTH eq 0}"></c:if>${menuAuth.MENU_NM}</span>
			<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
		</td>
		<td>
			<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
			<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
			<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
			<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
			<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
			<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
			<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
			<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
			<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
			<div class="in_block txt14 select_box_min w100per tac">
				<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> <c:if test="${menuAuth.VIEW_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for=""></label></div>
				<div class="ckl tac">/</div>
				<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> <c:if test="${menuAuth.EDIT_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for=""></label></div>
			</div>
		</td>
	</tr>							
						</c:when>
						<c:otherwise>
	<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
		<td class="showChildrenMenu pointer">
			<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>><c:if test="${menuAuth.MENU_DEPTH eq 0}"></c:if>${menuAuth.MENU_NM}</span>
			<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
		</td>
		<td>
			<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
			<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
			<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
			<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
			<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
			<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
			<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
			<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
			<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
			<div class="in_block txt14 select_box_min w100per tac">
				<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" <c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.VIEW_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> <c:if test="${menuAuth.VIEW_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for=""></label></div>
				<div class="ckl tac">/</div>
				<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" <c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.EDIT_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> <c:if test="${menuAuth.EDIT_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for=""></label></div>
			</div>
		</td>
	</tr>
						</c:otherwise>
					</c:choose>

				</c:if>			
			</c:otherwise>
		</c:choose>	
	</c:forEach>
</table>
</form>



	<div class="wrd_data app_depth_set wrd_depth_set pt0">
		<div class="dp_tablecell">
			선택하신 <span class="wrd_depth_title_BG01">
	<c:choose>
		<c:when test="${searchUserMap['USER_ID'] ne null && searchUserMap['USER_ID'] ne ''}">
				${searchUserMap['USER_COM_DIS']} ${searchUserMap['USER_DEPT_NM']} "${searchUserMap['USER_NM']}(${searchUserMap['USER_ID']}) 님"
		</c:when>
	</c:choose>
			</span>의 권한
		</div>
		<div class="wrd_depth_box depth_scroll">
			<div class="wrd_depth">
				<!-- 1단계 -->
				<div id="menu0depth" class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set">  <!--checkbox_set 클레스 추가-->
					<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
						<p class="mappingBack bg_deepblue_step1"></p>
						<p class="mappingBack box2"></p>
						<table class="bor_TNo bor_BNo">
							<colgroup>
								<col width="">
								<col width="30%">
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
										<tr>
											<td menuDepth="0">
												<div class="ckl"><input name="viewAllChk" type="checkbox" id="ckdep100"><label for="ckdep100"></label></div>
												<div class="ckl tac">/</div>
												<div class="ckl"><input name="editAllChk" type="checkbox" id="ckdep1000"><label for="ckdep1000"></label></div>
											</td>
										</tr>
									</table>
								</th>
							</tr>
							</thead>
						</table>
					</div>
					<div class="wrd_data_tbl_iiner scroll line14" style="overflow-y:scroll !important">
						<table class="bor_TNo ">
							<colgroup>
								<col width="">
								<col width="30%">
							</colgroup>
							<tbody class="dataList blue_ver depth_tbody01">
	<c:set var="tmpMenuType" value="" />
	<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
		<c:if test="${status.index eq 0}">
			<c:set var="firstAppCd" value='${menuAuth.APP_CD}'/>
		</c:if>
		<c:if test="${menuAuth.MENU_DEPTH eq 0}">
			<c:if test="${tmpMenuType ne menuAuth.MENU_TYPE and menuAuth.MENU_TYPE eq 'USR'}">
								<tr>
									<td colspan="2" class="tac">- - - - - - - - - - 사용자 - - - - - - - - - -</td>
								</tr>					
			</c:if>
			<c:if test="${tmpMenuType ne menuAuth.MENU_TYPE and menuAuth.MENU_TYPE eq 'ADM'}">
								<tr>
									<td colspan="2" class="tac">- - - - - - - - - - 관리자 - - - - - - - - - -</td>
								</tr>					
			</c:if>		
			<c:choose>
				<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}" /><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}" /><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>					
				</c:when>		
				<c:otherwise>
					<c:if test="${fn:contains(ssoAppSum, menuAuth.APP_CD) == true}">

						<c:choose>
							<c:when test="${admYnMap[menuAuth.APP_CD] eq 'Y'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}" /><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}" /><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>							
							</c:when>
							<c:otherwise>
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.VIEW_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}" <c:if test="${menuAuth.VIEW_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.EDIT_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}" <c:if test="${menuAuth.EDIT_GRAY_YN eq 'Y'}">class="cks1"</c:if> /><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>
							</c:otherwise>
						</c:choose>

					</c:if>				
				</c:otherwise>
			</c:choose>		
		</c:if>
		<c:set var="tmpMenuType" value="${menuAuth.MENU_TYPE}" />
	</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				<!-- 2단계 -->
				<div id="menu1depth" class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set">
					<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
						<p class="mappingBack bg_deepblue_step2"></p>
						<p class="mappingBack box2"></p>
						<table class="bor_TNo bor_BNo">
							<colgroup>
								<col width="">
								<col width="30%">
							</colgroup>
							<thead>
							<tr>
								<th colspan="2" class="bg_deepblue_step2 white">2단계</th>
							</tr>
							<tr>
								<th class="">메뉴명</th>
								<th class="">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
										<tr>
											<td>view  / edit</td>
										</tr>
										<tr>
											<td menuDepth="1">
												<div class="ckl"><input name="viewAllChk" type="checkbox" id="ckdep200"><label for="ckdep200"></label></div>
												<div class="ckl tac">/</div>
												<div class="ckl"><input name="editAllChk" type="checkbox" id="ckdep2000"><label for="ckdep2000"></label></div>
											</td>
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
								<col width="">
								<col width="30%">
							</colgroup>
							<tbody class="dataList blue_ver depth_tbody01">
	<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
		<c:if test="${menuAuth.MENU_DEPTH eq 1 and menuAuth.APP_CD eq firstAppCd}">
			<c:choose>
				<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>					
				</c:when>		
				<c:otherwise>
					<c:if test="${fn:contains(ssoAppSum, menuAuth.APP_CD) == true}">

						<c:choose>
							<c:when test="${admYnMap[menuAuth.APP_CD] eq 'Y'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>							
							</c:when>
							<c:otherwise>
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.VIEW_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.EDIT_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>
							</c:otherwise>
						</c:choose>

					</c:if>
				</c:otherwise>
			</c:choose>		
		</c:if>
	</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				<!-- 3단계 -->
				<div id="menu2depth" class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set">
					<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
						<p class="mappingBack bg_deepblue_step3"></p>
						<p class="mappingBack box2"></p>
						<table class="bor_TNo bor_BNo">
							<colgroup>
								<col width="">
								<col width="30%">
							</colgroup>
							<thead>
							<tr>
								<th colspan="2" class="bg_deepblue_step3 white white">3단계</th>
							</tr>
							<tr>
								<th class="">메뉴명</th>
								<th class=" ">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
										<tr>
											<td>view  / edit</td>
										</tr>
										<tr>
											<td menuDepth="2">
												<div class="ckl"><input name="viewAllChk" type="checkbox" id="ckdep300"><label for="ckdep300"></label></div>
												<div class="ckl tac">/</div>
												<div class="ckl"><input name="editAllChk" type="checkbox" id="ckdep3000"><label for="ckdep3000"></label></div>
											</td>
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
								<col width="">
								<col width="30%">
							</colgroup>
							<tbody class="dataList blue_ver depth_tbody01">
	<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
		<c:if test="${menuAuth.MENU_DEPTH eq 2 and menuAuth.APP_CD eq firstAppCd and fn:indexOf(menuAuth.MENU_CD,'001')==0}">
			<c:choose>
				<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>				
				</c:when>		
				<c:otherwise>
					<c:if test="${fn:contains(ssoAppSum, menuAuth.APP_CD) == true}">

						<c:choose>
							<c:when test="${admYnMap[menuAuth.APP_CD] eq 'Y'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>							
							</c:when>
							<c:otherwise>
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.VIEW_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.EDIT_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>
							</c:otherwise>
						</c:choose>

					</c:if>
				</c:otherwise>
			</c:choose>		
		</c:if>
	</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				<!-- 4단계 -->
				<div id="menu3depth" class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set">
					<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
						<p class="mappingBack bg_deepblue_step4"></p>
						<p class="mappingBack box2"></p>
						<table class="bor_TNo bor_BNo">
							<colgroup>
								<col width="">
								<col width="30%">
							</colgroup>
							<thead>
							<tr>
								<th colspan="2" class="bg_deepblue_step4 white">4단계</th>
							</tr>
							<tr>
								<th class="">메뉴명</th>
								<th class="">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
										<tr>
											<td>view  / edit</td>
										</tr>
										<tr>
											<td menuDepth="3">
												<div class="ckl"><input name="viewAllChk" type="checkbox" id="ckdep400"><label for="ckdep400"></label></div>
												<div class="ckl tac">/</div>
												<div class="ckl"><input name="editAllChk" type="checkbox" id="ckdep4000"><label for="ckdep4000"></label></div>
											</td>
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
								<col width="">
								<col width="30%">
							</colgroup>
							<tbody class="dataList blue_ver depth_tbody01">
	<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
		<c:if test="${menuAuth.MENU_DEPTH eq 3 and menuAuth.APP_CD eq firstAppCd and fn:indexOf(menuAuth.MENU_CD,'001_001')==0}">
			<c:choose>
				<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>					
				</c:when>		
				<c:otherwise>
					<c:if test="${fn:contains(ssoAppSum, menuAuth.APP_CD) == true}">

						<c:choose>
							<c:when test="${admYnMap[menuAuth.APP_CD] eq 'Y'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>							
							</c:when>
							<c:otherwise>
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.VIEW_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.EDIT_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>
							</c:otherwise>
						</c:choose>

					</c:if>
				</c:otherwise>
			</c:choose>		
		</c:if>
	</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				<!-- 5단계 -->
				<div id="menu4depth" class="wrd_data_tbl rel ovh fl_l wd480 checkbox_set">
					<div class="wrd_data_tbl_iiner scroll mappingBox" style="padding-right:17px; overflow:hidden !important;">
						<p class="mappingBack bg_deepblue_step5"></p>
						<p class="mappingBack box2"></p>
						<table class="bor_TNo bor_BNo">
							<colgroup>
								<col width="">
								<col width="30%">
							</colgroup>
							<thead>
							<tr>
								<th colspan="2" class="bg_deepblue_step5 white white">5단계</th>
							</tr>
							<tr>
								<th class="">메뉴명</th>
								<th class="">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="none_table01">
										<tr>
											<td>view  / edit</td>
										</tr>
										<tr>
											<td menuDepth="4">
												<div class="ckl"><input name="viewAllChk" type="checkbox" id="ckdep500"><label for="ckdep500"></label></div>
												<div class="ckl tac">/</div>
												<div class="ckl"><input name="editAllChk" type="checkbox" id="ckdep5000"><label for="ckdep5000"></label></div>
											</td>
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
								<col width="">
								<col width="30%">
							</colgroup>
							<tbody class="dataList blue_ver depth_tbody01">
	<c:forEach var="menuAuth" items="${menuAuthListOuterJoin}" varStatus="status">
		<c:if test="${menuAuth.MENU_DEPTH eq 4 and menuAuth.APP_CD eq firstAppCd and fn:indexOf(menuAuth.MENU_CD,'001_001_001')==0}">
			<c:choose>
				<c:when test="${searchUserMap['USER_TYPE'] eq 'SS'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>				
				</c:when>		
				<c:otherwise>
					<c:if test="${fn:contains(ssoAppSum, menuAuth.APP_CD) == true}">

						<c:choose>
							<c:when test="${admYnMap[menuAuth.APP_CD] eq 'Y'}">
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y" disabled <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>							
							</c:when>
							<c:otherwise>
								<tr appCd="${menuAuth.APP_CD}" menuCd="${menuAuth.MENU_CD}" menuDepth="${menuAuth.MENU_DEPTH}"<c:if test="${status.index eq 0}"> class="active"</c:if>>
									<td class="showChildrenMenu pointer">
										<span<c:if test="${menuAuth.CHILD_CNT > 0}"> class="subM"</c:if>>${menuAuth.MENU_NM}</span>
										<c:if test="${menuAuth.USE_YN eq 'N'}"><sub style="font-weight:bold;color:red;">&nbsp;비활성</sub></c:if>
									</td>
									<td>
										<input type="hidden" name="appCd" value="${menuAuth.APP_CD}" />
										<input type="hidden" name="menuCd" value="${menuAuth.MENU_CD}" />
										<input type="hidden" name="userId" value="${menuAuth.USER_ID}" />
										<input type="hidden" name="grpId" value="${menuAuth.GRP_ID}" />
										<input type="hidden" name="admYn" value="${menuAuth.ADM_YN}" />
										<input type="hidden" name="viewGrayYn" value="${menuAuth.VIEW_GRAY_YN}" />
										<input type="hidden" name="editGrayYn" value="${menuAuth.EDIT_GRAY_YN}" />
										<input type="hidden" name="viewAuthYn" value="${menuAuth.VIEW_AUTH_YN}" />
										<input type="hidden" name="editAuthYn" value="${menuAuth.EDIT_AUTH_YN}" />
										<div class="in_block txt14 select_box_min w100per tac">
											<div class="ckl"><input name="tmpViewAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.VIEW_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.VIEW_AUTH_YN eq 'Y'}">checked</c:if> id="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="vc_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
											<div class="ckl tac">/</div>
											<div class="ckl"><input name="tmpEditAuthYn" type="checkbox" value="Y"<c:if test="${menuAuth.USE_YN eq 'N' or menuAuth.EDIT_YN ne 'Y'}">disabled="disabled"</c:if> <c:if test="${menuAuth.EDIT_AUTH_YN eq 'Y'}">checked</c:if> id="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"><label for="ec_${menuAuth.APP_CD}_${menuAuth.MENU_CD}"></label></div>
										</div>
									</td>
								</tr>
							</c:otherwise>
						</c:choose>

					</c:if>
				</c:otherwise>
			</c:choose>		
		</c:if>
	</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				<div class="clearfix"></div>
			</div>
		</div>
		<div class="tac mt20">
			<a href="/user/userList.do" id="btn_close" class="icoBtn wd115 bor_blue2 ico_close"><span class="blue2">취소</span></a>
			<c:if test="${searchUserMap['USER_TYPE'] ne 'SS'}">
			<a href="#" onclick="fnOpenUpdHist();return false;" class="icoBtn wd115 bg_blue2 ico_save"><span class="white">저장</span></a>
			</c:if>
		</div>
	</div>
</c:if>

</div>
<%-- ############## 수정내역 레이어 팝업 ############################################################################ --%>
<div class="wrd_popup" id="popHistReg" style="top:100%;left:66.5%;width:40%;height:460px;">
		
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