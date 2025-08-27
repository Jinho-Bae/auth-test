package woori.itgauth.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import woori.com.util.PropertiesUtil;
import woori.itgmenu.service.MenuAuthHstVO;
import woori.itgmenu.service.MenuAuthVO;
import woori.itguser.service.UserVO;

@Repository
public class AuthMapper {
	
	private static final String menuCdLevel1 = "000_000_000_000_000";

	@Autowired
    @Resource(name="sqlSessionTemplateForBdsauth")
	private SqlSessionTemplate sqlSessionBdsauth;
	
	public int mergeAuthMultiForPerson(MenuAuthHstVO menuAuthHstVO) throws Exception {
		return sqlSessionBdsauth.insert("AuthMapper.mergeAuthMultiForPerson", menuAuthHstVO);
	}	
	
	public List<String> selectNewEmployeeList(HashMap<String, Object> map) throws Exception {
		return sqlSessionBdsauth.selectList("AuthMapper.selectNewEmployeeList", map);
	}

	public List<String> selectDeptMovedEmployeeList(HashMap<String, Object> map) throws Exception {
		return sqlSessionBdsauth.selectList("AuthMapper.selectDeptMovedEmployeeList", map);
	}

	public List<String> selectNotLoggedinEmployeeList(HashMap<String, Object> map) {
		List<String> result = new ArrayList<String>();
		String appCd = (String) map.get("app");
		// A.I 서비스들에 대해서 프로퍼티에서 관리
		Properties prop = PropertiesUtil.getProperties();
		String AIServices = prop.getProperty("AIServices");
		String[] AIServiceArr = AIServices.trim().split(",");
		Boolean isSelected = false;
		for (String AIService : AIServiceArr) {
			if (appCd.equalsIgnoreCase(AIService)) {
				result = sqlSessionBdsauth.selectList("AuthMapper.selectNotLoggedinEmployeeListInAIServices", map);
				isSelected = true;
			}
		}
		if (!isSelected) {
			result = sqlSessionBdsauth.selectList("AuthMapper.selectNotLoggedinEmployeeList", map);
		}
		
		return result;
	}
	
	public List<String> selectMenuList(String app) {
		return sqlSessionBdsauth.selectList("AuthMapper.selectMenuList", app);
	}
	
	public int selectMenuAuthListCount(MenuAuthVO menuAuthVO) {
		return sqlSessionBdsauth.selectOne("AuthMapper.selectMenuAuthListCount", menuAuthVO);
	}
	
	public int selectMenuAuthListCountUnderLevel1(MenuAuthVO menuAuthVO) {
		return sqlSessionBdsauth.selectOne("AuthMapper.selectMenuAuthListCountUnderLevel1", menuAuthVO);
	}
	
	public int selectMenuAuthListCountLevel1(MenuAuthVO menuAuthVO) {
		return sqlSessionBdsauth.selectOne("AuthMapper.selectMenuAuthListCountLevel1", menuAuthVO);
	}

	public int insertMenuAuthLevel1(MenuAuthVO menuAuthVO) {
		MenuAuthVO tmpMAVO = new MenuAuthVO();
		tmpMAVO.setAppCd(menuAuthVO.getAppCd());
		tmpMAVO.setMenuCd(menuCdLevel1);
		tmpMAVO.setUserId(menuAuthVO.getUserId());
		tmpMAVO.setFstCreId(convertAppCd(menuAuthVO.getAppCd()));
		tmpMAVO.setLstChgId(convertAppCd(menuAuthVO.getAppCd()));
		return sqlSessionBdsauth.insert("AuthMapper.insertMenuAuth", tmpMAVO);
	}
	
	public int insertMenuAuth(MenuAuthVO menuAuthVO) {
		menuAuthVO.setFstCreId(convertAppCd(menuAuthVO.getAppCd()));
		menuAuthVO.setLstChgId(convertAppCd(menuAuthVO.getAppCd()));
		return sqlSessionBdsauth.insert("AuthMapper.insertMenuAuth", menuAuthVO);
	}
	
	public int insertMenuAuthLevel1HistCreate(MenuAuthVO menuAuthVO) {
		MenuAuthVO tmpMAVO = new MenuAuthVO();
		tmpMAVO.setAppCd(menuAuthVO.getAppCd());
		tmpMAVO.setMenuCd(menuCdLevel1);
		tmpMAVO.setUserId(menuAuthVO.getUserId());
		tmpMAVO.setFstCreId(convertAppCd(menuAuthVO.getAppCd()));
		tmpMAVO.setSrDes(menuAuthVO.getSrDes());
		return sqlSessionBdsauth.insert("AuthMapper.insertMenuAuthHistCreate", tmpMAVO);
	}
	
	public int insertMenuAuthHistCreate(MenuAuthVO menuAuthVO) {
		menuAuthVO.setFstCreId(convertAppCd(menuAuthVO.getAppCd()));
		return sqlSessionBdsauth.insert("AuthMapper.insertMenuAuthHistCreate", menuAuthVO);
	}
	
	public int deleteMenuAuthLevel1(MenuAuthVO menuAuthVO) {
		menuAuthVO.setMenuCd(menuCdLevel1);
		return sqlSessionBdsauth.delete("AuthMapper.deleteMenuAuth", menuAuthVO);
	}
	
	public int deleteMenuAuth(MenuAuthVO menuAuthVO) {
		return sqlSessionBdsauth.delete("AuthMapper.deleteMenuAuth", menuAuthVO);
	}
	
	public int insertMenuAuthLevel1HistDelete(MenuAuthVO menuAuthVO) {
		menuAuthVO.setMenuCd(menuCdLevel1);
		menuAuthVO.setFstCreId(convertAppCd(menuAuthVO.getAppCd()));
		return sqlSessionBdsauth.insert("AuthMapper.insertMenuAuthHistDelete", menuAuthVO);
	}
	
	public int insertMenuAuthHistDelete(MenuAuthVO menuAuthVO) {
		menuAuthVO.setFstCreId(convertAppCd(menuAuthVO.getAppCd()));
		return sqlSessionBdsauth.insert("AuthMapper.insertMenuAuthHistDelete", menuAuthVO);
	}
	
	public int checkMenuExistence(MenuAuthVO menuAuthVO) {
		return sqlSessionBdsauth.selectOne("AuthMapper.checkMenuExistence", menuAuthVO);
	}
	
	public UserVO selectUnsynchronizedUser() {
		return sqlSessionBdsauth.selectOne("AuthMapper.selectUnsynchronizedUser");
	}
	
	public String convertAppCd(String appCd) {
		String[] tmpArr = appCd.split("_");
		String convertedAppCd = "";
		if (tmpArr.length == 1) {
			appCd = appCd.length() > 10 ? appCd.substring(0, 10) : appCd;
			return appCd;
		}
		for (String string : tmpArr) {
			convertedAppCd += string.substring(0, 1);
		}
		return convertedAppCd; 
	}
}
