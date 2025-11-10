package com.nyh.lease.common.exception;

import com.nyh.lease.common.result.ResultEnum;
import lombok.Data;

/**
 * @author 28304
 * @date 2025/11/7
 * @description 自定义异常推荐继承 RuntimeException
 * 因为：业务层运行期异常，事务会自动回滚，而编译异常不会回滚
 */
@Data
public class LeaseException extends RuntimeException {
    private Integer code;

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public LeaseException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public LeaseException(ResultEnum resultEnum) {
        this(resultEnum.getCode(), resultEnum.getMessage());
    }

    @Override
    public String toString() {
        return "LeaseException{" + "code=" + code + "message=" + super.getMessage() + '}';
    }
}
