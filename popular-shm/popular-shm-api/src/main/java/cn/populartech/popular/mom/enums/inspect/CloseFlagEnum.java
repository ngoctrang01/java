package cn.populartech.popular.mom.enums.inspect;

import cn.populartech.popular.common.core.exception.BusinessException;
import lombok.Getter;

@Getter
public enum CloseFlagEnum {
    Y("已满", "Y"),
    N("未满", "N"),
    ;

    private final String name;
    private final String code;

    CloseFlagEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }

    /**
     * 根据对象编号获取枚举实例
     */
    public static CloseFlagEnum getByObjectCode(String code) {
        for (CloseFlagEnum obj : values()) {
            if (obj.getCode().equals(code)) {
                return obj;
            }
        }
        throw new BusinessException("无效的字段类型编码: " + code);
    }

}
