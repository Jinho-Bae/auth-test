package woori.itgmenu.service;

public class MenuAuthHstVO extends MenuAuthVO {

	private String hstTimeKind;		//데이터 생성(변경)시점 구분 : BEFORE 또는 AFTER)
	private String hstCud;			//액션구분(최초저장:C, 변경:U, 삭제:D)
	private String hstId;			//이력생성ID
	private String hstDtm;			//이력저장일시
	
	public String getHstTimeKind() {
		return hstTimeKind;
	}
	public void setHstTimeKind(String hstTimeKind) {
		this.hstTimeKind = hstTimeKind;
	}
	public String getHstCud() {
		return hstCud;
	}
	public void setHstCud(String hstCud) {
		this.hstCud = hstCud;
	}
	public String getHstId() {
		return hstId;
	}
	public void setHstId(String hstId) {
		this.hstId = hstId;
	}
	public String getHstDtm() {
		return hstDtm;
	}
	public void setHstDtm(String hstDtm) {
		this.hstDtm = hstDtm;
	}
	
	
}
