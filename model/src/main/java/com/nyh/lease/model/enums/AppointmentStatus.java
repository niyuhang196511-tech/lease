package com.nyh.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
public enum AppointmentStatus implements BaseEnum {
    WAITING(1, "待看房"),

    CANCELED(2, "已取消"),

    VIEWED(3, "已看房");

    @EnumValue
    @JsonValue
    private Integer code;
    private String name;

    AppointmentStatus(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * 获取枚举的值
     *
     * @return Integer
     */
    @Override
    public Integer getCode() {
        return this.code;
    }

    /**
     * 获取枚举的名称
     *
     * @return String
     */
    @Override
    public String getName() {
        return this.name;
    }
}
