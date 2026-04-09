package cn.populartech.popular.mom.remoteEntity;

import lombok.Data;

@Data
public class MslEntity {
	private String woSequence;
	private String workOrder;
	private String side;
	private String partNo;
	private String partId;
	private String machine;
	private String sTrev;
	private String status;
	private String pdlineId;
}
