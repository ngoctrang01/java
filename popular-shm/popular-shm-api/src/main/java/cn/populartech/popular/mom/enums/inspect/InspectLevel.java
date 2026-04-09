package cn.populartech.popular.mom.enums.inspect;

import lombok.Getter;

/**
 * 抽验计划等级枚举
 */

@Getter
public enum InspectLevel {
    NORMAL("0", "正常"),
    STRICT("1", "加严"),
    REDUCED("2", "减量"),
    EXEMPT("3", "免检");

    private final String code;
    private final String desc;

    InspectLevel(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 根据code获取枚举
     */
    public static InspectLevel getByCode(String code) {
        for (InspectLevel level : values()) {
            if (level.code.equals(code)) {
                return level;
            }
        }
        return null;
    }
}
