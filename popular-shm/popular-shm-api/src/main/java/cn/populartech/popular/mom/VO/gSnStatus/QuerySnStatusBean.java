package cn.populartech.popular.mom.VO.gSnStatus;


import lombok.Data;

@Data
public class QuerySnStatusBean {
	public String queryTypeValue;

	public String queryType;

	public String pdlineId;

	public String processId;

	public String reworkNo;

	public String reProcessId;

	public String nextProcessId;

	public String packagingType; //1栈板 2 栈板外箱 3 栈板 外箱 彩盒

	public String macFlag;

	public String qcFlag;

	public String keypartFlag;

}
