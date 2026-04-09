package cn.populartech.popular.mom.dto;


import lombok.Data;

import java.util.List;

@Data
public class TerminalChildrenBean {
	private int id ;

	private String label;

	private List<Chileren> children;
}
