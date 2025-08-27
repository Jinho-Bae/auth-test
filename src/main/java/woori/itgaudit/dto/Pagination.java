package woori.itgaudit.dto;

public class Pagination {
	
	private int pageSize;
	private int firstPageNo;	//첫번째 페이지번호
	private int prevPageNo;		//이전 페이지번호
	private int startPageNo;	//시작페이지
	private int pageNo;			//현재페이지번호
	private int endPageNo;		//끝 페이지
	private int nextPageNo;		//다음 페이지번호
	private int finalPageNo;	//마지막 페이지번호
	private int totalCnt;		//리스트 전체수
	
	public int getPageSize() {
		return pageSize;
	}
	public int getFirstPageNo() {
		return firstPageNo;
	}
	public int getPrevPageNo() {
		return prevPageNo;
	}
	public int getStartPageNo() {
		return startPageNo;
	}
	public int getPageNo() {
		return pageNo;
	}
	public int getEndPageNo() {
		return endPageNo;
	}
	public int getNextPageNo() {
		return nextPageNo;
	}
	public int getFinalPageNo() {
		return finalPageNo;
	}
	public int getTotalCnt() {
		return totalCnt;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
	public void setFirstPageNo(int firstPageNo) {
		this.firstPageNo = firstPageNo;
	}
	public void setPrevPageNo(int prevPageNo) {
		this.prevPageNo = prevPageNo;
	}
	public void setStartPageNo(int startPageNo) {
		this.startPageNo = startPageNo;
	}
	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}
	public void setEndPageNo(int endPageNo) {
		this.endPageNo = endPageNo;
	}
	public void setNextPageNo(int nextPageNo) {
		this.nextPageNo = nextPageNo;
	}
	public void setFinalPageNo(int finalPageNo) {
		this.finalPageNo = finalPageNo;
	}
	public void setTotalCnt(int totalCnt) {
		this.totalCnt = totalCnt;
	}
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Pagination [pageSize=");
		builder.append(pageSize);
		builder.append(", firstPageNo=");
		builder.append(firstPageNo);
		builder.append(", prevPageNo=");
		builder.append(prevPageNo);
		builder.append(", startPageNo=");
		builder.append(startPageNo);
		builder.append(", pageNo=");
		builder.append(pageNo);
		builder.append(", endPageNo=");
		builder.append(endPageNo);
		builder.append(", nextPageNo=");
		builder.append(nextPageNo);
		builder.append(", finalPageNo=");
		builder.append(finalPageNo);
		builder.append(", totalCnt=");
		builder.append(totalCnt);
		builder.append("]");
		return builder.toString();
	}
	
}
