// js
$(window).ready(function(){

	//content 높이 지정
	var cont_H = $(window).height() - 60;
	$('.wrd_content').css({'min-height' : cont_H });

	//오름차순 & 내림차순 정렬
	/*$(".sort_link").click(function(){

		var $link = $(this).children('.sort');

		if($link.hasClass('desc')){

			$link.attr('class','sort asc');

		}else{
			$link.attr('class','sort desc');
		}

	});*/

	$(".wrd_data_top.tab ul li").click(function(){
		var cont_H = $(window).height() - 60;
		$('.wrd_content').css({'min-height' : cont_H });
	});

	//상세검색
	$(".detailBtn").click(function(){
		if( $(this).hasClass('show') ){
			$(".wrd_search_detail").slideUp();
			$(this).removeClass('show');
			$(this).html('상세검색');
		}else{
			$(".wrd_search_detail").slideDown();
			$(this).addClass('show');
			$(this).html('닫기');
		}
	});
	
	//상세검색 선택된 Radio / Checkbox 체크
	$(document).on("click", ".chkList input", function(){
		$(".chkList input[type='radio']").each(function(){
			if( $(this).is(":checked") ){
				$(this).parent('label').addClass('on');
			}else{
				$(this).parent('label').removeClass('on');
			}
		});

		$(".chkList input[type='checkbox']").each(function(){
			if( $(this).is(":checked") ){
				$(this).parent('label').addClass('on');
			}else{
				$(this).parent('label').removeClass('on');
			}
		});
	});
	
	//펼치기 / 접기
	$(".listView").click(function(){
		if( $(this).hasClass('hide') ){
			$(this).removeClass('hide');
			$(this).html('접기');
			$(this).closest('.wrd_data').removeClass('hide');
			$(this).parent().parent().parent().find('.wrd_data_tbl').slideDown('fast');
		}else{
			$(this).addClass('hide');
			$(this).html('펼치기');
			$(this).closest('.wrd_data').addClass('hide');
			$(this).parent().parent().parent().find('.wrd_data_tbl').slideUp('fast');
		}
	});

	//탭이동
	$(".wrd_data_top.tab ul li").click(function(){
		$(".wrd_data_top.tab ul li").removeClass('on');
		$(this).addClass('on');

		//테스트용
		$("#table01, #table02, #table03").hide();
		$("#"+$(this).data('id')).show();
	});

	//파일찾기
    $('.fileName').val('선택한 파일이 없습니다 ( **MB이하 )');    
		var uploadFile = $('.fileBox .uploadBtn');

		uploadFile.on('change', function(){
			if(window.FileReader){
				var filename = $(this)[0].files[0].name;
			} else {
				var filename = $(this).val().split('/').pop().split('\\').pop();
			}
			$(this).siblings('.fileName').val(filename);
		});
	
	// 테이블 가로스크롤시
	$(".topFixed").scroll(function(){
		$(".headerFixed > table").css('left','-'+$(".topFixed").scrollLeft()+'px');
	});

});

$(window).resize(function(){
	var cont_H = $(window).height() - 60;
	$('.wrd_content').css({'min-height' : cont_H });
});	

function showData(){
	$(".wrd_data").show();
	$(".wrd_data.noData").hide();

	$(".wrd_search_detail").slideUp();
	$(".detailBtn").removeClass('show');
	$(".detailBtn").html('상세검색');
}

function openPop(type,id){
	
	if(type == 'layer'){
		$(".mask2").fadeIn();
		$("#"+id).show();
	}else{
		window.open(id,'','width=1030,height=580,left=100,top=100,,scrollbars=no,location=no,menubar=no,toolbar=no,status=no');
	}
}

function closePop(type,id){
	
	if(type == 'layer'){
		$(".mask2").fadeOut();
		$("#"+id).hide();
	}
}
function closePop2(type,id){

	if(type == 'layer'){
		$(".mask3").fadeOut();
		$("#"+id).hide();
	}
}

function breakMask(type,id){
	
	if(type == 'layer'){
		$("#"+id).hide();
	}
}


function numberFormat(Num){
	return Num.toString().replace(/\B(?=(\d{3})+(?!\d))/g,",");
}

