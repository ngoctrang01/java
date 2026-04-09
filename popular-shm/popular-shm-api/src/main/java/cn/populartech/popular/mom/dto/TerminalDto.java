package cn.populartech.popular.mom.dto;


import lombok.Data;

import java.util.List;

@Data
public class TerminalDto {
	private String  pdlineId;

	private List<TerminalChildrenBean> terminalList;
}
