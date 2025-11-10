package com.nyh.lease.common.exception.handler;

import com.nyh.lease.common.exception.LeaseException;
import com.nyh.lease.common.result.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = Exception.class)
    public Result<Object> handleException(Exception e) {
        // 这里可以根据不同的异常类型返回不同的错误码和信息
        e.printStackTrace();
        return Result.fail();
    }

    @ExceptionHandler(value = LeaseException.class)
    public Result<Object> handleLeaseException(LeaseException e) {
        // 处理自定义的 LeaseException 异常
        e.printStackTrace();
        return Result.fail(e.getCode(), e.getMessage());
    }
}
