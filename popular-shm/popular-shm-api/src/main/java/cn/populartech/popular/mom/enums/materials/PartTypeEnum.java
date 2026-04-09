package cn.populartech.popular.mom.enums.materials;

/**
 * F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用
 */
public enum PartTypeEnum {
    HJ("HJ","红胶"),
    SOLDER("Solder","锡膏");

    private String code;

    private String desc;


    PartTypeEnum(String code, String desc) {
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

    public static String getPartStatusDesc(String code) {
        for (PartTypeEnum value : PartTypeEnum.values()) {
            if (value.code.equals(code)) {
                return value.desc;
            }
        }
        return null;
    }

    public static PartTypeEnum getPartStatusEnum(String code) {
        for (PartTypeEnum value : PartTypeEnum.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}
