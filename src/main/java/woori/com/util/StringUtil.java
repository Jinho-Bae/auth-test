package woori.com.util;

import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;


public class StringUtil {
	public static boolean isNumeric(String str) {
		return _isValid(str, "[0-9]+");
	}
	private static boolean _isValid(String str, String regex) {
		if (null == str) {
			return false;
		}
		// regex
		// 숫자 : [0-9]+
		// 소문자와 숫자 : [a-z0-9]+
		// 영문과 숫자 : [a-zA-Z0-9]+
		return Pattern.matches(regex, str);
	}

	public static String chkNull(String str) {
		if (null == str) {
			return "";
		} 
		return str;
	}
	
	public static String rtnQuot(String str){
		if (null == str) {
			return "";
		} 
		str=str.replaceAll("&quot;", "\"");
		str=str.replaceAll("&apos;", "\'");
		
		return str;
	}

	public static String[] explode(String str, String delim, boolean isTrim) {
		int delimLength = delim.length();

		List<String> list = new LinkedList<String>();
		int sidx = 0;
		int eidx = 0;
		while (true) {
			eidx = str.indexOf(delim, sidx);
			String col = _substring(str, sidx, eidx, isTrim);
			list.add(col);

			if (-1 == eidx) {
				break;
			}

			sidx = eidx + delimLength;
		}

		return list.toArray(new String[list.size()]);
	}	

	private static String _substring(String str, int sidx, int eidx, boolean isTrim) {
		String retval;
		if (eidx < 0) {
			retval = str.substring(sidx);
		} else {
			retval = str.substring(sidx, eidx);
		}

		if (isTrim) {
			return retval.trim();
		} else {
			return retval;
		}
	}
	
	public static String commaNemberStr(String str){
		String val="";
		String str1="";
		String str2="";
		if(str==null){
			return val;
		}
		if(str.indexOf(".")>-1){
			str1 = str.substring(0,str.indexOf("."));
			str2 = str.substring(str.indexOf("."));
			str = str1;
		}
		DecimalFormat df = new DecimalFormat("#,##0");
		if(isNumeric(str)){
			val = df.format(Long.parseLong(str));
		}else{ 
			val= str;
		} 
		if(!"".equals(str2)){
			StringBuffer vsb = new StringBuffer();
			vsb.append(val).append(str2);
			val = vsb.toString();
		}
		return val;
	}
	
	public static String formatDate(String str,String format){
		String val="";
		if(null==str){str="";}
		if(null==format){format="";}
		str.replaceAll("-", "");
		if(str.length()>0 && str.length()<14){
			StringBuffer sb = new StringBuffer();
			sb.append(str).append("00000000000000");
			str = sb.toString().substring(0, 13);
		}
		if("".equals(format)){
			val = str;
		}else if("".equals(str)){
			val = str;
		}else if("yymdhis".equals(format)){
			val= String.format("%s-%s-%s %s:%s:%s", str.substring(0, 4),str.substring(4, 6),str.substring(6, 8),str.substring(8, 10),str.substring(10, 12),str.substring(12, 14))  ;
		}else if("mdhis".equals(format)){
			val=String.format("%s-%s %s:%s:%s", str.substring(4, 6),str.substring(6, 8),str.substring(8, 10),str.substring(10, 12),str.substring(12, 14))  ;	
		}else if("yymdhi".equals(format)){
			val=String.format("%s-%s-%s %s:%s", str.substring(0, 4),str.substring(4, 6),str.substring(6, 8),str.substring(8, 10),str.substring(10, 12))  ;	
		}else if("ymdhi".equals(format)){
			val=String.format("%s-%s-%s %s:%s", str.substring(2, 4),str.substring(4, 6),str.substring(6, 8),str.substring(8, 10),str.substring(10, 12))  ;	
		}else if("mdhi".equals(format)){
			val=String.format("%s-%s %s:%s", str.substring(4, 6),str.substring(6, 8),str.substring(8, 10),str.substring(10, 12))  ;
		}else if("ym".equals(format)){
			val=String.format("%s-%s", str.substring(0, 4),str.substring(4, 6))  ;
		} 
		return val;
	}
	
	public static String formatTag(String str){
		str= str.replaceAll("<", "&lt;" );
		str= str.replaceAll(">", "&gt;");
		str= str.replaceAll("\\(", "&#40;");
		str= str.replaceAll("\\)", "&#41;");
		str= str.replaceAll("-", "");
		str= str.replaceAll("\r", "").replaceAll("\n", ""); 
		return str;
	}
	
	public static String formatTagRegular(String str){
		str = str.replaceAll("&lt;", "<");
		str = str.replaceAll("&gt;", ">");
		str = str.replaceAll("&#40;", "\\(");
		str = str.replaceAll("&#41;", "\\)");
		return str;
	}
	
	public static String formatRegularChange(String str){
		str = str.replaceAll("&lt;", "<");
		str = str.replaceAll("&gt;", ">");
		str = str.replaceAll("&#40;", "\\(");
		str = str.replaceAll("&#41;", "\\)");
		str = str.replaceAll("&amp;", "\\&");
		str = str.replaceAll("&apos;", "\\'");
		str = str.replaceAll("&quot;", "\"");
		return str;
	}
	
	public static String escapeChange(String str){
		str = str.replaceAll("%", "\\\\%");
		str = str.replaceAll("_", "\\\\_");
		str = str.replaceAll("'", "\''");
		return str;
	}
	
	public static String filterXSS(String value) {
		if (value != null && !"".equals(value)) {
			//remove <script>...</script>
			Pattern pattern = Pattern.compile("<script>(.*?)</script>", Pattern.CASE_INSENSITIVE);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove src='....'
			pattern = Pattern.compile("src[\r\n]*=[\r\n]*\\\'(.*?)\\\'", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove </script>
			pattern = Pattern.compile("</script>", Pattern.CASE_INSENSITIVE);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove <script...>
			pattern = Pattern.compile("<script(.*?)>", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove eval(...)
			pattern = Pattern.compile("eval[\\s]*\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove expression(...)
			pattern = Pattern.compile("expression[\\s]*\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove javascript:
			pattern = Pattern.compile("javascript:", Pattern.CASE_INSENSITIVE);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}
			
			//remove vbscript:
			pattern = Pattern.compile("vbscript:", Pattern.CASE_INSENSITIVE);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}
			
			//remove <body> , <embed> , <frame> ... <div>
			pattern = Pattern.compile("<(body|svg|embed|frame|script|link|iframe|object|style|frameset|meta|img|div)[\\s]*[^>]*[\\s]*>", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}

			//remove html event handler
			//remove on...=...
			pattern = Pattern.compile("on[a-z]+[^\\S\n]*=", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
			while (pattern.matcher(value).find()) {
				value = pattern.matcher(value).replaceAll("");
			}
		} else {
			value = "";
		}
		return value;
	}
	
	//SQL Injection 필터 예제
	public static String filterSqlInjection(String value) {
		if (value != null && !"".equals(value)) {
			Pattern sqlPattern = Pattern.compile("['\"\\-#()@;=*/+]");
			value = sqlPattern.matcher(value).replaceAll("");
			sqlPattern = Pattern.compile("(drop|delete|update|select|insert|create|from|where|and|or|union)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE);
			while (sqlPattern.matcher(value).find()) {
				value = sqlPattern.matcher(value).replaceAll("");
			}
		} else {
			value = "";
		}
		return value;
	}
	
	//Header Manipulation 필터 예제
	public static String removeCRLF(String value) {
		if (value != null && !"".equals(value)) {
			value = value.replaceAll("\r", "").replaceAll("\n", "");
		} else {
			value = "";
		}
		return value;
	}
	
	//경로조작 취약점 필터 예제
	public static String filePathBlackList(String value) {
		if (value != null && !"".equals(value)) {
			Pattern pmPattern = Pattern.compile("(\\.\\./|\\.\\.\\\\)");
			while (pmPattern.matcher(value).find()) {
				value = pmPattern.matcher(value).replaceAll("");
			}
		} else {
			value = "";
		}
		return value;
	}	

}
