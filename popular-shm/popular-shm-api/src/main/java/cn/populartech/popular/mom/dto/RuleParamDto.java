package cn.populartech.popular.mom.dto;


import lombok.Data;

import java.util.List;

@Data
public class RuleParamDto {

	private String  ruleName;

	private int  ruleId;

	private  String composition;

	private String productNumber;

	private String monthCode;

	private String dayCode;

	private String weekCode;

	private  String  weekDayCode;

	private String barcodedCode;

	private String sequenceMode;

	private boolean checked;

	private String dayType;

	private List fieldlist;

	private List sequenceList;

	private String codeText;
}
