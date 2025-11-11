package com.nyh.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * @author 28304
 * @date 2025/11/11
 * @description 账户状态
 */
public enum BaseStatus implements BaseEnum {
    ENABLE(1, "正常"),

    DISABLE(0, "禁用");

    @EnumValue
    @JsonValue
    private Integer code;
    private String name;

    BaseStatus(Integer code, String name) {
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
