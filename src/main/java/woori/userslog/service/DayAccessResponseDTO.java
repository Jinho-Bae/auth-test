package woori.userslog.service;

import java.util.List;

public class DayAccessResponseDTO {
	
	DayAccessCounts counts;
	List<DayAccessData> dataList;
	
	public DayAccessResponseDTO(DayAccessCounts counts, List<DayAccessData> dataList) {
		this.counts = counts;
		this.dataList = dataList;
	}

	public DayAccessCounts getCounts() {
		return counts;
	}

	public List<DayAccessData> getDataList() {
		return dataList;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("DayAccessResponseDTO [counts=");
		builder.append(counts);
		builder.append(", dataList=");
		builder.append(dataList);
		builder.append("]");
		return builder.toString();
	}
	
}
