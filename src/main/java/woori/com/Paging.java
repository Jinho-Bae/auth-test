package woori.com;


public class Paging{
	
	private int pageSize;
	private int firstPageNo;	//첫번째 페이지번호
	private int prevPageNo;		//이전 페이지번호
	private int startPageNo;	//시작페이지
	private int pageNo;			//페이지번호
	private int endPageNo;		//끝 페이지
	private int nextPageNo;		//다음 페이지번호
	private int finalPageNo;	//마지막 페이지번호
	private int totalCnt;		//리스트 전체수
	
	
	
	
	
	public int getPageSize() {
		return pageSize;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
	public int getFirstPageNo() {
		return firstPageNo;
	}
	public void setFirstPageNo(int firstPageNo) {
		this.firstPageNo = firstPageNo;
	}
	public int getPrevPageNo() {
		return prevPageNo;
	}
	public void setPrevPageNo(int prevPageNo) {
		this.prevPageNo = prevPageNo;
	}
	public int getStartPageNo() {
		return startPageNo;
	}
	public void setStartPageNo(int startPageNo) {
		this.startPageNo = startPageNo;
	}
	public int getPageNo() {
		return pageNo;
	}
	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}
	public int getEndPageNo() {
		return endPageNo;
	}
	public void setEndPageNo(int endPageNo) {
		this.endPageNo = endPageNo;
	}
	public int getNextPageNo() {
		return nextPageNo;
	}
	public void setNextPageNo(int nextPageNo) {
		this.nextPageNo = nextPageNo;
	}
	public int getFinalPageNo() {
		return finalPageNo;
	}
	public void setFinalPageNo(int finalPageNo) {
		this.finalPageNo = finalPageNo;
	}
	public int getTotalCnt() {
		return totalCnt;
	}
	public void setTotalCnt(int totalCnt) {
		this.totalCnt = totalCnt;
		this.makePaging();
	}
	
	private void makePaging(){
		
		if(this.totalCnt == 0)	return;					//목록 전체 수가 없는 경우
		if(this.pageNo == 0) this.setPageNo(1);			//기본값 설정
		if(this.pageSize == 0) 	this.setPageSize(10);	//기본값 설정
		
		int finalPage = (totalCnt + (pageSize - 1)) / pageSize;		//마지막 페이지
		if(this.pageNo > finalPage) this.setPageNo(finalPage);		//기본값 설정
		
		if(this.pageNo < 0 || this.pageNo > finalPage) this.pageNo = 1;		//현재 페이지 유효성 체크
		
		boolean isNowFirst = pageNo == 1 ? true:false;			//시작 페이지(전체)
		boolean isNowFinal = pageNo == finalPage ? true:false;	//마지막 페이지(전체)
		
		int startPage = ((pageNo - 1) / 10) * 10 + 1;	//시작 페이지(페이징 네비 기준)
		int endPage = startPage + 10 - 1;				//끝 페이지(페이지 네비 기준)
		
		if(endPage > finalPage){	//[마지막 페이지(페이징 네비 기준) > 마지막 페이지] 
			endPage = finalPage;
		}
		
		this.setFirstPageNo(1);	//첫번째 페이지 번호
		
		if(isNowFirst){
			this.setPrevPageNo(1);	//이전 페이지 번호
		}else{
			this.setPrevPageNo(((startPage - 1) < 1 ? 1:(startPage - 1)));	//이전 페이지 번호
		}
		
		this.setStartPageNo(startPage);		//시작 페이지(페이징 네비 기준)
		this.setEndPageNo(endPage);			//끝 페이지(페이지 네비 기준)
		
		if(isNowFinal){
			this.setNextPageNo(finalPage);	//다음 페이지 번호
		}else{
			this.setNextPageNo(((endPage + 1) > finalPage ? finalPage : (endPage + 1)));	//다음 페이지 번호
		}
		
		this.setFinalPageNo(finalPage);		//마지막 페이지 번호
		
	}
	
	
	/*//현재 페이지가 속한 block의 시작번호, 끝번호 계산
	public void makeBlock(int curPage){
		
		int blockNum = 0;
		
		blockNum = (int)Math.floor((curPage-1)/pageCount);
		blockStartNo = (pageCount * blockNum) + 1;
		blockLastNo = blockStartNo + (pageCount - 1);
		
	}
	
	//총 페이지의 마지막 번호
	public void makeLastPageNo(int totCnt){
		
		if(totCnt % pageCount == 0){
			lastPageNo = (int)Math.floor(totCnt/pageCount);
		}else{
			lastPageNo = (int)Math.floor(totCnt/pageCount) + 1;
		}
		
	}*/
	
}
