package cn.populartech.popular.mom.enums.inspect;

import cn.populartech.popular.common.core.exception.BusinessException;
import lombok.Getter;

@Getter
public enum ValueTypeEnum {
    number("数字", "0"),
    text("文字", "1"),
            ;

    private final String name;
    private final String code;

    ValueTypeEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }

    /**
     * 根据对象编号获取枚举实例
     */
    public static ValueTypeEnum getByObjectCode(String code) {
        for (ValueTypeEnum obj : values()) {
            if (obj.getCode().equals(code)) {
                return obj;
            }
        }
        throw new BusinessException("无效的字段类型编码: " + code);
    }
}
