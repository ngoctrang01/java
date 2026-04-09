package cn.populartech.popular.mom.enums.materials;

/**
 * F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用
 */
public enum ScraperStatusEnum {
    I("I", "在库"),
    U("U", "下线"),
    C("C", "清洗"),
    P("P", "领用"),
    L("L", "上线"),
    R("R", "归还"),
    M("M", "保养"),
    D("D", "维修"),
    S("S", "报废"),
    ;

    private String code;

    private String desc;


    ScraperStatusEnum(String code, String desc) {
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

    public static String getStatusDesc(String code) {
        for (ScraperStatusEnum value : ScraperStatusEnum.values()) {
            if (value.code.equals(code)) {
                return value.desc;
            }
        }
        return null;
    }

    public static ScraperStatusEnum getStatusEnum(String code) {
        for (ScraperStatusEnum value : ScraperStatusEnum.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}
