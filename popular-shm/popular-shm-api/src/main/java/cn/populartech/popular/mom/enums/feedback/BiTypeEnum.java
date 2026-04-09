package cn.populartech.popular.mom.enums.feedback;

/**
 * F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用
 */
public enum BiTypeEnum {
    DAY("day", "日"),
    WEEK("week", "周"),
    MONTH("month", "月"),
    SEASON("season", "季"),
    YEAR("year", "年")
    ;

    private String code;

    private String desc;


    BiTypeEnum(String code, String desc) {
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

    public static String getFeederStatusDesc(String code) {
        for (BiTypeEnum value : BiTypeEnum.values()) {
            if (value.code.equals(code)) {
                return value.desc;
            }
        }
        return null;
    }

    public static BiTypeEnum getStatusEnum(String code) {
        for (BiTypeEnum value : BiTypeEnum.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}
