package org.xue.xue_iot.pojo;

import lombok.Getter;

@Getter
public enum ErrorCode {
    SUCCESS(0,      "操作成功"),
    PARAM_INVALID(40001, "参数校验失败"),
    UNAUTHORIZED(40100, "未登录或Token无效"),
    FORBIDDEN(40300, "无权限操作"),
    NOT_FOUND(40400, "资源不存在"),
    INTERNAL_ERROR(50000, "服务器内部错误"),
    ERROR_DATA_BASE(40000, "数据库操作失败");
    private final Integer code;
    private final String message;

    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
