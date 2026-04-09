package cn.populartech.popular.mom.enums.materials;

import java.util.Objects;

/**
 * F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用
 */
public enum PartStatusEnum {
    F("F", "入冰库",null),
    W("W", "回温","F"),
    M("M", "搅拌","W"),
    O("O", "开封","M"),
    R("R", "回冰","U"),
    U("U", "上线","O"),
    T("T", "用完","U"),
    S("S", "报废",null),
    P("P", "领用", null),
    ;

    private String code;

    private String desc;

    private String parentStatus;


    PartStatusEnum(String code, String desc,String parentStatus) {
        this.code = code;
        this.desc = desc;
        this.parentStatus = parentStatus;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getParentStatus() {
        return parentStatus;
    }

    public void setParentStatus(String parentStatus) {
        this.parentStatus = parentStatus;
    }

    public static String getPartStatusDesc(String code) {
        for (PartStatusEnum value : PartStatusEnum.values()) {
            if (value.code.equals(code)) {
                return value.desc;
            }
        }
        return null;
    }

    public static PartStatusEnum getPartStatusEnum(String code) {
        for (PartStatusEnum value : PartStatusEnum.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }

    public static PartStatusEnum getParentPartStatusEnum(String code) {
        PartStatusEnum currentStatus = getPartStatusEnum(code);
        if(Objects.isNull(currentStatus)){
            return null;
        }
        return getPartStatusEnum(currentStatus.getParentStatus());
    }
}
