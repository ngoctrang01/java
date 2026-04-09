package cn.populartech.popular.mom.enums.inspect;

import cn.populartech.popular.common.core.exception.BusinessException;
import lombok.Getter;

@Getter
public enum DefectLevelEnum {
    CRITICAL("0", "重缺"),
    MAJOR("1", "主缺"),
    MINOR("2", "次缺");

    private final String code;
    private final String description;

    DefectLevelEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举实例
     */
    public static DefectLevelEnum getByCode(String code) {
        for (DefectLevelEnum level : values()) {
            if (level.code.equals(code)) {
                return level;
            }
        }
        throw new BusinessException("无效的字段类型编码: " + code);
    }
}