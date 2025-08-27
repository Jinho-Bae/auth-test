package woori.userslog.service.DTO;

public class IntervalRequestDTO {

	String date;
	String appCd;
	int interval;
	
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getAppCd() {
		return appCd;
	}
	public void setAppCd(String appCd) {
		this.appCd = appCd;
	}
	public int getInterval() {
		return interval;
	}
	public void setInterval(int interval) {
		this.interval = interval;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("IntervalRequestDTO [date=");
		builder.append(date);
		builder.append(", appCd=");
		builder.append(appCd);
		builder.append(", interval=");
		builder.append(interval);
		builder.append("]");
		return builder.toString();
	}
	
}
