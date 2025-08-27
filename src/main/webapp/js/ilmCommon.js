"use strict"

var console = window.console || {log:function(){}};

$(function() {
	
	$.datepicker.regional['ko'] = {
			closeText: '닫기',
			prevText: '이전',
			nextText: '다음',
			currentText: '오늘',
			monthNames: ['1월','2월','3월','4월','5월','6월','7월','8월','9월','10월','11월','12월'],
			monthNamesShort: ['1','2','3','4','5','6','7','8','9','10','11','12'],
			dayNames: ['일','월','화','수','목','금','토'],
			dayNamesShort: ['일','월','화','수','목','금','토'],
			dayNamesMin: ['일','월','화','수','목','금','토'],
			weekHeader: 'Wk',
			dateFormat: 'yy-mm-dd',
			firstDay: 0,
			isRTL: false,
			showMonthAfterYear: true,
			buttonImage: "/img/ico_cal.png",
			buttonImageOnly: true,
			buttonText: "날짜선택",
			showButtonPanel: true,
			changeYear: true,
			changeMonth: true,
			showOtherMonths: true,
			selectOtherMonths: true,
			yearSuffix: ''
		};
  
    $.datepicker.setDefaults($.datepicker.regional['ko']);
  
	$.datepicker._gotoToday = function(id) {
		var target = jQuery(id);
		var inst = this._getInst(target[0]);
		if (this._get(inst, 'gotoCurrent') && inst.currentDay) {
			inst.selectedDay = inst.currentDay;
			inst.drawMonth = inst.selectedMonth = inst.currentMonth;
			inst.drawYear = inst.selectedYear = inst.currentYear;
		}
		else {
			var date = new Date();
			inst.selectedDay = date.getDate();
			inst.drawMonth = inst.selectedMonth = date.getMonth();
			inst.drawYear = inst.selectedYear = date.getFullYear();
			this._setDateDatepicker(target, date);
			this._selectDate(id, this._getDateDatepicker(target));
		}
		this._notifyChange(inst);
		this._adjustDate(target);
		
		this._setDateDatepicker(target, date);
		this._selectDate(id, this._getDateDatepicker(target));
	}
	
	cfn_init();

});

function cfn_init() {
	$('input:text').attr('autocomplete','off');
	/**
	 * 날짜시간 입력 (data-type="datetime")
	 */
	if ($('input[data-type="datetime"]').length > 0) {
		$.datetimepicker.setLocale('kr');
		$('input[data-type="datetime"]').datetimepicker({
			format:'Y-m-d H:i:s',
			validateOnBlur:false
		}).after('&nbsp;<img class="ui-datetimepicker-trigger" src="/img/ico_cal.png" alt="날짜선택" title="날짜선택" />'
		).blur(function(e) {
			if (gfn_dateValid($(e.target).val()) == true) {
				var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				var year = datetime.substring(0, 4);
			    var month = datetime.substring(4, 6);
			    var day = datetime.substring(6, 8);

			    if (datetime.length > 8) {
			    	var hour = datetime.substring(8, 10);
			    	var minute = datetime.substring(10, 12);
			    	var second = datetime.substring(12, 14);
			    } else {
			    	var hour = '00';
			    	var minute = '00';
			    	var second = '00';
			    }
				
				$(e.target).val(year + '-' + month + '-' + day + ' ' + hour + ':' + minute + ':' + second);
			} else {
				$(e.target).val('');
			}
		});
		$('.ui-datetimepicker-trigger').click(function(e) {
			$(e.target).prev().datetimepicker('show');
		});
	}
	
	/**
	 * 시간 입력 (data-type="time")
	 */
	if ($('input[data-type="time"]').length > 0) {
		$.datetimepicker.setLocale('kr');
		$('input[data-type="time"]').datetimepicker({
			datepicker:false,
			format:'H:i:s',
			validateOnBlur:false
		}).after('<img class="ui-datetimepicker-trigger" src="/images/lingoframework/cmmn/btn_calendar.png" alt="시간선택" title="시간선택" />'
		).blur(function(e) {
			if (gfn_timeValid($(e.target).val()) == true) {
				var time = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				var hour = time.substring(0, 2);
		    	var minute = time.substring(2, 4);
		    	if (gfn_empty(minute) == true) {
		    		minute = '00';
		    	}
		    	var second = time.substring(4, 6);
		    	if (gfn_empty(second) == true) {
		    		second = '00';
		    	}
				$(e.target).val(hour + ':' + minute + ':' + second);
			} else {
				$(e.target).val('');
			}
		});
		$('.ui-datetimepicker-trigger').click(function(e) {
			$(e.target).prev().datetimepicker('show');
		});
	}
	
	/**
	 * 날짜 입력 (data-type="date")
	 */
	if ($('input[data-type="date"]').length > 0) {
		$('input[data-type="date"]').datepicker({
			dateFormat: 'yy-mm-dd',
			showOn: 'button',
		}).css({'width': '90px','ime-mode':'disabled','text-align':'center','padding':'0px', 'margin-right':'5px'}).attr('maxlength', 10				
		).blur(function(e) {
			if (gfn_dateValid($(e.target).val()) == true) {
				var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				var year = datetime.substring(0, 4);
			    var month = datetime.substring(4, 6);
			    var day = datetime.substring(6, 8);

				$(e.target).val(year + '-' + month + '-' + day);
			} else {
				var today = new Date();
				var year = today.getFullYear();
				var month = today.getMonth()+1; //January is 0!
				var day = today.getDate();
				
				if(month<10) {
					month='0'+month
				} 

				if(day<10) {
					day='0'+day
				} 
				
				$(e.target).val(year + '-' + month + '-' + day);
			}
		}).click(function(e){
			var isDatepicker = $(e.target).datepicker('widget').is(':visible');
			if(isDatepicker){
				$(e.target).datepicker('hide');
			}
			$(e.target).select();
		});
	}
	
	/**
	 * 날짜 입력 (data-type="date")
	 */
	if ($('input[data-type="dateMonth"]').length > 0) {
		$('input[data-type="dateMonth"]').datepicker({
			dateFormat: 'yy-mm',
			showOn: 'both'
		}).css({'width': '80px','ime-mode':'disabled','text-align':'center','padding':'0px'}).attr('maxlength', 7				
		).blur(function(e) {
			if (gfn_dateValid($(e.target).val()) == true) {
				var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				var year = datetime.substring(0, 4);
			    var month = datetime.substring(4, 6);

				$(e.target).val(year + '-' + month);
			} else {
				var today = new Date();
				var year = today.getFullYear();
				var month = today.getMonth()+1; //January is 0!
				
				if(month<10) {
					month='0'+month
				} 
				
				$(e.target).val(year + '-' + month);
			}
		}).click(function(e){
			var isDatepicker = $(e.target).datepicker('widget').is(':visible');
			if(isDatepicker){
				$(e.target).datepicker('hide');
			}
			$(e.target).select();
		});
		
	}
	
	/**
	 * 시분 입력 (data-type="time_4")
	 */
	if ($('input[data-type="time_4"]').length > 0) {
		$('input[data-type="time_4"]')
		.css({'width': '43px','ime-mode':'disabled'}).attr('maxlength', 4				
		).blur(function(e) {
			if($(e.target).val() == ''){
				$(e.target).val('00:00');
			} else {
				var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				
				var len = datetime.length;
				if(len>4) datetime = datetime.substring(0,4);
				var etcLen = 4-len;
				for(var i=0; i<etcLen; i++) datetime += '0';
				
				var Hour = datetime.substring(0,2);
				var Min = datetime.substring(2,4);
				var chartTime;
				if (Hour>=0 && Hour<24 && Min >= 0 && Min<60){
					chartTime = datetime.substring(0,2)+':'+datetime.substring(2,4);
				}else{
					chartTime = '00:00';
				}
				$(e.target).val(chartTime);
			}
		}).keydown(function(e){
			if(e.keyCode==8 ||e.keyCode==9 || (e.keyCode>=48 && e.keyCode <= 57) || (e.keyCode>=96 && e.keyCode <= 105) ){
				
			}else{
				return false;
			}
		}).click(function(e){
			var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
			$(e.target).val(datetime);
			$(e.target).select();
		});
	}
	/**
	 * 시분 입력.빈값허용 (data-type="time_blank")
	 */
	
	if ($('input[data-type="time_blank"]').length > 0) {
		$('input[data-type="time_blank"]')
		.css({'width': '40px','ime-mode':'disabled'}).attr('maxlength', 4				
		).blur(function(e) {
				var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				
				var len = datetime.length;
				if(len>4) datetime = datetime.substring(0,4);
				var etcLen = 4-len;
				for(var i=0; i<etcLen; i++) datetime += '';
				var chartTime;
				if (datetime !=""){
					chartTime = datetime.substring(0,2)+':'+datetime.substring(2,4);
				}else{
					chartTime = '';
				}
				$(e.target).val(chartTime);
		}).click(function(e){
			var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
			$(e.target).val(datetime);
			$(e.target).select();
		});
	}
	
	/**
	 * 날짜 입력. 빈값허용 (data-type="date_blank")
	 */
	if ($('input[data-type="date_blank"]').length > 0) {
		$('input[data-type="date_blank"]').datepicker({
			dateFormat: 'yy-mm-dd',
			showOn: 'button',
		}).css({'width': '80px','ime-mode':'disabled'}).attr('maxlength', 10				
		).blur(function(e) {
			if($(e.target).val() == ''){
				
			} else if (gfn_dateValid($(e.target).val()) == true) {
				var datetime = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll($(e.target).val(), '-', ''), ' ', ''), ':', '');
				var year = datetime.substring(0, 4);
				var month = datetime.substring(4, 6);
				var day = datetime.substring(6, 8);
				
				$(e.target).val(year + '-' + month + '-' + day);
			} else {
				var today = new Date();
				var year = today.getFullYear();
				var month = today.getMonth()+1; //January is 0!
				var day = today.getDate();
				
				if(month<10) {
					month='0'+month
				} 
				
				if(day<10) {
					day='0'+day
				} 
				
				$(e.target).val(year + '-' + month + '-' + day);
			}
		}).click(function(e){
			var isDatepicker = $(e.target).datepicker('widget').is(':visible');
			if(isDatepicker){
				$(e.target).datepicker('hide');
			}
			$(e.target).select();
		});
	}

	/**
	 * 년월 입력 (data-type="yyyymm")
	 */
	if ($('[data-type="yyyymm"]').length > 0) {
		$('[data-type="yyyymm"]').datepicker({
			dateFormat: 'yy-mm',
			showOn: 'both'
		}).css('ime-mode', 'disabled').attr('maxlength', 7);
	}
	
	
	/**
	 * input태그 숫자만 입력 (data-type="number")
	 */
	if ($('input[data-type="number"]').length > 0) {
		
		$('input[data-type="number"]').blur(function(e) {
			e.target.value = e.target.value.replace(/[\ㄱ-ㅎㅏ-ㅣ가-힣]/g, '');
		}).keydown(function(e) {
			e = e || window.event;
			var keyID = (e.which) ? e.which : e.keyCode;
			if ((keyID >= 48 && keyID <= 57) || (keyID >= 96 && keyID <= 105) ||
					keyID == 16 || keyID == 8 || keyID == 9 || keyID == 46 || keyID == 35 || keyID == 36 || keyID == 37 || keyID == 39 ) 
				return;
			else
				return false;
		}).keyup(function(e) {
			e = e || window.event;
			var keyID = (e.which) ? e.which : e.keyCode;
			if (keyID == 8 || keyID == 9 || keyID == 16 || keyID == 46 || keyID == 35 || keyID == 36 || keyID == 37 || keyID == 39) 
				return;
			else
				e.target.value = e.target.value.replace(/[^0-9]/g, '');
		}).css('ime-mode','disabled');
		
	}
	/**
	 * input태그 숫자만 입력 (data-type="english")
	 */
	if ($('input[data-type="eng"]').length > 0) {
		
		$('input[data-type="eng"]').blur(function(e) {
			e.target.value = e.target.value.replace(/[\ㄱ-ㅎㅏ-ㅣ가-힣]/g, '');
		}).keydown(function(e) {

			e = e || window.event;
			var keyID = (e.which) ? e.which : e.keyCode;
			if ((keyID >= 65 && keyID <= 90) || (keyID >= 97 && keyID <= 122) ||
					keyID == 16 || keyID == 8 || keyID == 9) 
				return;
			else
				return false;
		}).keyup(function(e) {
			e = e || window.event;
			e.target.value = e.target.value.replace(/[\ㄱ-ㅎㅏ-ㅣ가-힣]/g, '');
				 
		}).css('ime-mode','disabled');
		
	}
	/**
	 * input태그 숫자만 입력 (data-type="notKor")
	 */
	if ($('input[data-type="notKor"]').length > 0) {
		
		$('input[data-type="notKor"]').blur(function(e) {
			e.target.value = e.target.value.replace(/[\ㄱ-ㅎㅏ-ㅣ가-힣]/g, '');
		}).keydown(function(e) {

			e = e || window.event;
			var keyID = (e.which) ? e.which : e.keyCode;
			if ((keyID >= 48 && keyID <= 57) || (keyID >= 96 && keyID <= 105) || (keyID >= 65 && keyID <= 90) || (keyID >= 97 && keyID <= 122) ||
					keyID == 16 || keyID == 8 || keyID == 9) 
				return;
			else
				return false;
			
		}).keyup(function(e) {
			e = e || window.event;
			e.target.value = e.target.value.replace(/[\ㄱ-ㅎㅏ-ㅣ가-힣]/g, '');
			
		}).css('ime-mode','disabled');
		
	}
	
	/**
	 * input태그 소수점1자리 입력 (data-type="decimal1")
	 */
	if ($('input[data-type="decimal1"]').length > 0) {
		$('input[data-type="decimal1"]').number(true, 1);
	}
	/**
	 * input태그 소수점2자리 입력 (data-type="decimal2")
	 */
	if ($('input[data-type="decimal2"]').length > 0) {
		$('input[data-type="decimal2"]').number(true, 2);
	}
	/**
	 * input태그 소수점3자리 입력 (data-type="decimal3")
	 */
	if ($('input[data-type="decimal3"]').length > 0) {
		$('input[data-type="decimal3"]').number(true, 3);
	}
	/**
	 * input태그 소수점4자리 입력 (data-type="decimal4")
	 */
	if ($('input[data-type="decimal4"]').length > 0) {
		$('input[data-type="decimal4"]').number(true, 4);
	}
	/**
	 * input태그 대문자 입력
	 */	
	if ($('input[type="text"]').length > 0) {
		$('input[type="text"]').bind("keyup", function() {
			if($(this).attr("data-type")=="upper"){
				$(this).val($(this).val().toUpperCase());
			}
		});
	}

	if($("[name=selHour]").length > 0){
		$("[name=selHour]").bind("keyup", function(){
			if($("[name=selHour]").val().length == 2){
				$("[name=selMinute]").focus();
			}
		});
	}
	
	if($("[name=selHour2]").length > 0){
		$("[name=selHour2]").bind("keyup", function(){
			if($("[name=selHour2]").val().length == 2){
				$("[name=selMinute2]").focus();
			}
		})		
	}
	
	//시간 분 합친거
	if ($('input[data-type="hh24mi"]').length > 0) {
		$('input[data-type="hh24mi"]').eq(0).val("00:00");
		$('input[data-type="hh24mi"]').eq(1).val("23:59");
		
		$('input[data-type="hh24mi"]').timeEntry({spinnerImage: '',show24Hours: true,noSeparatorEntry:true});
		
		$('input[data-type="hh24mi"]').blur(function(){
			if($(this).val().length != 5){
				if($('input[data-type="hh24mi"]').index(this) == 0){
					$('input[data-type="hh24mi"]').eq($('input[data-type="hh24mi"]').index(this)).val("00:00");
				} else {
					$('input[data-type="hh24mi"]').eq($('input[data-type="hh24mi"]').index(this)).val("23:59");
				}
			}
		})
	}
	
	//시간 분 따로
	if ($('input[data-type="hour"]').length > 0) {
		$('input[data-type="hour"]').css("width","23px");
		$('input[data-type="hour"]').css("text-align","center");
		$('input[data-type="hour"]').css("padding","0px");
		$('input[data-type="hour"]').bind("keydown", function(event) {
			var code = event.which;
			if ((code >= 37 && code <= 40) ||(code >= 48 && code <= 57) || (code >= 96 && code <= 105) || (code==8) || (code==9) || (code==46) || (code==13)) { 
				return;
			} else {
				event.preventDefault(); 
			}
		});
		
		$('input[data-type="hour"]').bind("keyup", function(event) {
			var code = event.which;
			if ((code >= 37 && code <= 40) ||(code >= 48 && code <= 57) || (code >= 96 && code <= 105) || (code==8) || (code==9) || (code==46) || (code==13)) { 
				return;
			} else {
				event.preventDefault(); 
			}
		});
		
		
		$('input[data-type="hour"]').blur(function(){
			if($(this).val().length>2) $(this).val($(this).val().substring(0,2));
			if($(this).val() > 23){
				$(this).val("23");
			} else if($(this).val() >= 0 && $(this).val() < 10){
				$(this).val("0"+Number($(this).val()));
			} else if($(this).val() == ""){
				$(this).val("00");
			}
		});
	}
}

/**
 * 날짜시간이 유효한지 검사
 */
function gfn_dateValid(date) {
    var rmDate = gfn_replaceAll(gfn_replaceAll(gfn_replaceAll(date, '-', ''), ' ', ''), ':', '');
    var month_day = [31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31];
    var year = Number(rmDate.substring(0, 4));
    var month = Number(rmDate.substring(4, 6));
    var day = Number(rmDate.substring(6, 8));
    if (rmDate.length > 8) {
    	var hour = Number(rmDate.substring(8, 10));
    	var minute = Number(rmDate.substring(10, 12));
    	var second = Number(rmDate.substring(12, 14));
    }
    if (day == 0) {
        return false;
    }

    var isValid = false;
    var leaf = false;

    if (year % 4 == 0) {
        leaf = true;

        if(year % 100 == 0) {
            leaf = false;
        }

        if(year % 400 == 0) {
            leaf = true;
        }
    }

    //윤년일때
    if (leaf) {
        if (month == 2) {
            if(day <= month_day[month-1] + 1) {
                isValid = true;
            }
        } else {
            if(day <= month_day[month-1]) {
                isValid = true;
            }
        }
    } else {
        if (day <= month_day[month-1]) {
            isValid = true;
        }
    }
    
    if (isValid == false) {
    	return false;
    }
    
    if (rmDate.length > 8) {
	    if (hour < 0 || hour > 23) {
	    	return false;
	    }
	    if (minute < 0 || minute > 59) {
	    	return false;
	    }
	    if (second < 0 || second > 59) {
	    	return false;
	    }
	}

    return isValid;
}

/**
 * 문자열 변경
 * @param {String} str : 처리할 문자열
 * @param {String} searchStr : 변경될 문자(열)
 * @param {String} replaceStr : 변경할 문자(열)
 * @returns {String} 변경된 문자열
 */
function gfn_replaceAll(str, searchStr, replaceStr) {
	if (cfn_empty(str) == false)
		str = str.split(searchStr).join(replaceStr)
	return str;
}

/**
 * null 또는 빈값인지 검사
 * @param {Object} val : 검사할 변수명
 * @returns {Boolean} true(빈값) 또는 false
 */
function cfn_empty(val) {
	if (typeof val == 'undefined')
		return true;
	else if (val == null)
		return true;
	else if (val.length < 1)
		return true;
	else if (val == '')
		return true;
	return false;
}