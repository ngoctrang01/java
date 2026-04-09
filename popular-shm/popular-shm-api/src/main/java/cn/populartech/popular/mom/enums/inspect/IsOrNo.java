package cn.populartech.popular.mom.enums.inspect;

import cn.populartech.popular.common.core.exception.BusinessException;
import lombok.Getter;

@Getter
public enum IsOrNo {
    NO("否", 0),
    YES("是", 1),
    ;

    private final String name;
    private final Integer code;

    IsOrNo(String name, Integer code) {
        this.name = name;
        this.code = code;
    }

    /**
     * 根据对象编号获取枚举实例
     */
    public static IsOrNo getByObjectCode(Integer code) {
        for (IsOrNo obj : values()) {
            if (obj.getCode().equals(code)) {
                return obj;
            }
        }
        throw new BusinessException("无效的字段类型编码: " + code);
    }
}
