<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
	<title>Big Insight</title>
	<meta http-equiv="X-UA-Compatible" content="IE=edge" />
    <link href="/error/error.css" rel="stylesheet" />
    <script src="/js/jquery-3.3.1.min.js"></script> 
	<script type="text/javascript">
		$(document).ready(function(){
		    $("a#closeWin").click(function(){
		        var appName = navigator.appName;
		        var agentName = navigator.userAgent.toLocaleLowerCase();
		        if ( (agentName.indexOf("msie")!=-1) || (agentName.search('trident')!=-1) ) {
		            window.opener = 'Self';
		            window.open('', '_parent', '');
		            window.close();
		        } else {
		            window.self.close();
		        }
		    });
		});
	</script>
</head>
<body>
    <div id="warp">
        <div class="error_content_result">            
            <div class="error_content">
                <h2>
                세션이 종료되었습니다 
                </h2>
            </div>
            <div class="error_content2">
                <p>
                       일정 시간이 지나면 세션이 종료되오니 다시 접속해주시기 바랍니다<br/>
                        동일한 문제가 지속적으로 발생할 경우 헬프 데스크로 문의해주시기 바랍니다<br/>
                </p>                
                <strong>※ 헬프 데스크 : 80700-5325</strong>
                <a href="#" id="closeWin">창닫기</a>
            </div>
        </div>
    </div>
</body>
</html>