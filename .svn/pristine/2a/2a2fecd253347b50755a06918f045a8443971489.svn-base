$(document).ready(function(){
	//달력 클릭 이벤트01
    $(".wrd_depth .wrd_data_tbl .wrd_data_tbl_iiner.wdt_ck td").click(function(e){
        $(this).parent().parent().children("tr").removeClass('depth_ck');
        $(this).parent().addClass('depth_ck');
    });
    // $("#fromDateCal").click(function(){$('#datepicker1').datepicker('show');});
});

function nvl(str, defaultStr) {
	if (typeof str == 'undefined' || str == null || str == "") {
		str = defaultStr;
	}
	return str;
}

jQuery.fn.serializeObject = function() {
	var obj = null;
	try {
		if (this[0].tagName && this[0].tagName.toUpperCase() == "FORM") {
			var arr = this.serializeArray();
			if (arr) {
				obj = {};
				jQuery.each(arr, function() {
					obj[this.name] = this.value;
				});
			}
		}
	} catch (e) {
		console(e.message);
	} finally {
		//
	}
	return obj;
}

//CSV 다운로드
function gfn_csvDownload(psUrl, objArgs){
    let newIFrameDownloadCsv = document.createElement("iframe");
    newIFrameDownloadCsv.name = "newIFrameDownloadCsv";
    newIFrameDownloadCsv.id = "newIFrameDownloadCsv";
    newIFrameDownloadCsv.width = 0;
    newIFrameDownloadCsv.height = 0;
    document.body.appendChild(newIFrameDownloadCsv);

    let ifrmDownCsv = document.getElementsByName("newIFrameDownloadCsv");

    let newFormDownloadCsv = document.createElement("form");
    newFormDownloadCsv.name = "newFormDownloadCsv";
    newFormDownloadCsv.id   = "newFormDownloadCsv";
    newFormDownloadCsv.method = "post";
    newFormDownloadCsv.action = psUrl;
    newFormDownloadCsv.target = "newIFrameDownloadCsv";

    Object.getOwnPropertyNames(objArgs).forEach(function (value, index, ar) {
        if(!gfn_isNull(objArgs[value])){
            let newElement = document.createElement("input");
            newElement.setAttribute("type" , "hidden");
            newElement.setAttribute("name" , value);
            newElement.setAttribute("id"   , value);
            newElement.setAttribute("value", objArgs[value]);

            newFormDownloadCsv.appendChild(newElement);
        }
    });
    document.body.appendChild(newFormDownloadCsv);

    try {
        let formDownCsv = document.getElementById("newFormDownloadCsv");
        formDownCsv.action = psUrl;
        formDownCsv.target = "newIFrameDownloadCsv";
        formDownCsv.submit();
    } catch(e) {
        console.log(e);
    } finally {
        if(gfn_getBrowser() == "msie"){
            setTimeout(gfn_csvDownloadAfter, 100);
        }else{
            setTimeout(gfn_csvDownloadAfter, 50000);
        }
    }
}
//다운로드 후 처리, 다운로드 관련 resource를 삭제.
function gfn_csvDownloadAfter() {
    let strBrowser = gfn_getBrowser();
    try{

        if(document.getElementById("newFormDownloadCsv")){
            if(strBrowser == "msie"){
                let formDownCsv = document.getElementById("newFormDownloadCsv");
                formDownCsv.parentNode.removeChild(formDownCsv);
            }else{
                document.getElementById("newFormDownloadCsv").remove();
            }
        }
    }
    catch (e){
        console.log(e);
    }

    try{
        if(document.getElementById("newIFrameDownloadCsv")){
            if(strBrowser == "msie"){
                let ifrmDownCsv = document.getElementById("newIFrameDownloadCsv");
                ifrmDownCsv.parentNode.removeChild(ifrmDownCsv);
            }else{
                document.getElementById("newIFrameDownloadCsv").remove();
            }
        }
    }
    catch (e){
        console.log(e);
    }
}
function gfn_isNull(pValue){
	if(pValue === null || pValue === undefined || pValue === "" || pValue === "undefined"){
		return true;
	}else{
		if(gfn_isArray(pValue)){
			if (pValue.length < 1) return true;
		}
		return false
	}
}
function gfn_isNotNull(pValue){
	return !gfn_isNull(pValue);
}
function gfn_isArray(pValue){
	try{
		return pValue
			&& typeof(pValue) == 'object'
			&& typeof(pValue.length) == 'number'
			&& typeof(pValue.splice) == 'function'
			&& !(pValue.propertyIsEnumerable('length')) ;
	} catch (e){
		return false;
	}
}
function gfn_getBrowser() {
    let agent  = navigator.userAgent.toLowerCase();
    let strRtn = "";
    if( navigator.appName == "Netscape" && agent.indexOf("msie") > -1) {
        strRtn = "msie";
    }else
    if( navigator.appName == "Netscape" && navigator.userAgent.search("Trident") > -1 ) {
        strRtn = "msie";    //ie11
    }else
    if(agent.indexOf("chrome") > -1){
        strRtn = "chrome";
    }else
    if(agent.indexOf("safari") > -1){
        strRtn = "safari";
    }else
    if(agent.indexOf("firefox") > -1){
        strRtn = "firefox";
    }
    return strRtn;
}
