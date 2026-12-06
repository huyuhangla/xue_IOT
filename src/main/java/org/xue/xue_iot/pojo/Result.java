package org.xue.xue_iot.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Result<T> {
    private Integer code;
    private String message;
    private T data;
    private Long timestamp;

//    public static <E>Result<E> success(E data) {
//        return new Result(0,"操作成功",data);
//    }
    public static <E>Result<E> success(E data) {
        return new Result<>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(),
                data, System.currentTimeMillis());
    }
    public static Result success() {
        return new Result<>(ErrorCode.SUCCESS.getCode(),
                ErrorCode.SUCCESS.getMessage(),
                null, System.currentTimeMillis());
    }
//失败情况
    public static <E> Result<E> error(ErrorCode errorCode) {
    return new Result<>(
            errorCode.getCode(),
            errorCode.getMessage(),
            null,
            System.currentTimeMillis()
    );
}

    public static <E> Result<E> error(ErrorCode errorCode, String customMessage) {
        return new Result<>(
                errorCode.getCode(),
                customMessage,
                null,
                System.currentTimeMillis()
        );
    }
}
