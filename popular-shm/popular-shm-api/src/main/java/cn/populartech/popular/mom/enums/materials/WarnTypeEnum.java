package cn.populartech.popular.mom.enums.materials;

/**
 * F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用
 */
public enum WarnTypeEnum {
    U("U", "强制执行"),
    W("W", "告警");

    private String code;

    private String desc;


    WarnTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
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

    public static WarnTypeEnum getWarnType(String code) {
        for (WarnTypeEnum value : WarnTypeEnum.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}
