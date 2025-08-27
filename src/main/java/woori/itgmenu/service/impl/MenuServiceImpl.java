package woori.itgmenu.service.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import woori.itgmenu.service.MenuAuthVO;
import woori.itgmenu.service.MenuService;
import woori.itgmenu.service.MenuVO;

@Service("menuService")
@Transactional(rollbackFor = {Exception.class})
public class MenuServiceImpl implements MenuService {

//	private static final Logger LOGGER = LogManager.getLogger();
	private static Logger LOGGER = LoggerFactory.getLogger(MenuServiceImpl.class);
	
	@Resource(name="menuMapper")
	private MenuMapper menuMapper;	
	
	@Override
	public List<HashMap<String, Object>> selectMenuListNew(MenuVO menuVO) throws Exception {
		return menuMapper.selectMenuListNew(menuVO);
	}

	@Override
	public List<HashMap<String, Object>> selectMenuListHierarchyNew(MenuVO menuVO) throws Exception {
		return menuMapper.selectMenuListHierarchyNew(menuVO);
	}

	@Override
	public List<HashMap<String, Object>> selectMenuAuthListWithUserIdGrpIdOuterJoinNew(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.selectMenuAuthListWithUserIdGrpIdOuterJoinNew(menuAuthVO);
	}	
	
	@Override
	public HashMap<String, Object> selectMenuNew(MenuVO menuVO) throws Exception {
		return menuMapper.selectMenuOneNew(menuVO);
	}

	@Override
	public int insertMenuNew(MenuVO menuVO) throws Exception {
		// menuVO.getMenuCd() != "000_000_000_000_000" 인 경우 부모들의 menuCd를 menuVO.menuCdList에 담기
		LOGGER.debug("menuCd : " + menuVO.getMenuCd());
		String[] strArr = menuVO.getMenuCd().split("_");
		// 1. 000이 나오는 시점을 기억
		// 2. 1시점의 값을 낮추면서 strArr의 값을 menuVO.menuCdList에 담기 
		int levelIdx = 0;
		for (int i = 0; i < strArr.length; i++) {
			if (strArr[i].equals("000")) {
				levelIdx = i;
				break;
			}
		}
		LOGGER.debug("levelIdx : " + levelIdx);
		String[] menuCdList = new String[levelIdx];
		for (int i = 0; i < levelIdx; i++) {
			String temp = ""; 
			for (int j = 0; j < 5; j++) {
				if (j < i) {
					temp += strArr[j] + "_";
				} else {
					temp += "000_";
				}
			}
			LOGGER.debug("temp previous : " + temp + " temp.length : " + temp.length());
			temp = temp.substring(0, temp.length()-1);
			LOGGER.debug("temp after : " + temp);
			menuCdList[levelIdx-1-i] = temp;
		}
		menuVO.setMenuCdList(menuCdList);
		LOGGER.debug("menuCdList : " + Arrays.toString(menuCdList));
		return menuMapper.insertMenuNew(menuVO);
	}

	@Override
	public int updateMenuNew(MenuVO menuVO) throws Exception {
		return menuMapper.updateMenuNew(menuVO);
	}

	@Override
	public int useYnUpdate(MenuVO menuVO) throws Exception {
		return menuMapper.useYnUpdate(menuVO);
	}

	@Override
	public int selectMenuCntNew(MenuVO menuVO) throws Exception {
		return menuMapper.selectMenuCntNew(menuVO);
	}

	@Override
	public int mergeAdmYn(MenuAuthVO menuAuthVO) throws Exception {
		if (menuAuthVO.getViewGrayYn() == null || "".equals(menuAuthVO.getViewGrayYn().trim())) {
			menuAuthVO.setViewGrayYn("N");
		}
		if (menuAuthVO.getEditGrayYn() == null || "".equals(menuAuthVO.getEditGrayYn().trim())) {
			menuAuthVO.setEditGrayYn("N");
		}			
		if (menuAuthVO.getViewAuthYn() == null || "".equals(menuAuthVO.getViewAuthYn().trim())) {
			menuAuthVO.setViewAuthYn("N");
		}
		if (menuAuthVO.getEditAuthYn() == null || "".equals(menuAuthVO.getEditAuthYn().trim())) {
			menuAuthVO.setEditAuthYn("N");
		}
		return menuMapper.mergeAdmYn(menuAuthVO);
	}		
	
	@Override
	public int mergeMenuAuthNew(MenuAuthVO menuAuthVO) throws Exception {
		if (menuAuthVO.getViewGrayYn() == null || "".equals(menuAuthVO.getViewGrayYn().trim())) {
			menuAuthVO.setViewGrayYn("N");
		}
		if (menuAuthVO.getEditGrayYn() == null || "".equals(menuAuthVO.getEditGrayYn().trim())) {
			menuAuthVO.setEditGrayYn("N");
		}			
		if (menuAuthVO.getViewAuthYn() == null || "".equals(menuAuthVO.getViewAuthYn().trim())) {
			menuAuthVO.setViewAuthYn("N");
		}
		if (menuAuthVO.getEditAuthYn() == null || "".equals(menuAuthVO.getEditAuthYn().trim())) {
			menuAuthVO.setEditAuthYn("N");
		}		
		return menuMapper.mergeMenuAuthNew(menuAuthVO);
	}

	@Override
	public int selectMenuAuthCntNew(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.selectMenuAuthCntNew(menuAuthVO);
	}

	@Override
	public List<HashMap<String, Object>> selectMenuAuthListNew(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.selectMenuAuthListNew(menuAuthVO);
	}

	@Override
	public List<HashMap<String, Object>> selectMgrMenuAuthListNew(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.selectMgrMenuAuthListNew(menuAuthVO);
	}		
		
	@Override
	public int insertChildMenuAuth(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.insertChildMenuAuth(menuAuthVO);
	}

	@Override
	public int deleteChildMenuAuth(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.deleteChildMenuAuth(menuAuthVO);
	}	
	
	@Override
	public int insertItgAuthmgrForSm(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.insertItgAuthmgrForSm(menuAuthVO);
	}

	@Override
	public int deleteItgAuthmgrForSm(MenuAuthVO menuAuthVO) throws Exception {
		return menuMapper.deleteItgAuthmgrForSm(menuAuthVO);
	}	
	
}
