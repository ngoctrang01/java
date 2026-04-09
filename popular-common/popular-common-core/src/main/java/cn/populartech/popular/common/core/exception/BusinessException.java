package cn.populartech.popular.common.core.exception;


import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final Integer code;

    // 仅传入错误消息的构造方法
    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    // 传入错误码和消息的构造方法
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

}
