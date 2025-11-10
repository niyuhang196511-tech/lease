package com.nyh.lease.common.result;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author 28304
 * @date 2025/11/2
 * @description
 */
@Data
@Builder
public class Result<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Integer code;
    private String message;
    private T data;

    public Result(Integer code, String message) {
        this(code, message, null);
    }

    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public Result(ResultEnum resultEnum, T data) {
        this(resultEnum.getCode(), resultEnum.getMessage(), data);
    }

    public Result(ResultEnum resultEnum) {
        this(resultEnum, null);
    }

    public static <T> Result<T> ok() {
        return new Result<>(ResultEnum.SUCCESS);
    }

    public static <T> Result<T> ok(T data) {
        return new Result<>(ResultEnum.SUCCESS, data);
    }

    public static Result<Object> fail() {
        return new Result<>(ResultEnum.FAIL);
    }

    public static Result<Object> fail(ResultEnum resultEnum) {
        return new Result<>(resultEnum);
    }

    public static Result<Object> fail(Integer code, String message) {
        return new Result<>(code, message);
    }
}
