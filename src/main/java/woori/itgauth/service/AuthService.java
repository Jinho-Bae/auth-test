package woori.itgauth.service;

import java.util.List;

import woori.itgmenu.service.MenuAuthHstVO;
import woori.itgmenu.service.MenuAuthVO;

public interface AuthService {

	public String menuAllAuthJsonListNew(MenuAuthVO menuAuthVO);
	
	public String menuAuthJsonListNew(MenuAuthVO menuAuthVO);
	
	public String mgrMenuAuthJsonListNew(MenuAuthVO menuAuthVO);
	
	public void mergeAuthMultiForCompany(String userComDis, List<MenuAuthHstVO> menuAuthHstList);
	
	public void mergeAuthMultiForPerson(String targetUserIds, List<MenuAuthHstVO> menuAuthHstList);
	
	public String checkSynchronization();
	
	public String setMenuAuth(String ids, String app, String menu, String des, String httpMethod);

	public String getId(String app, String menu, String period);
}
