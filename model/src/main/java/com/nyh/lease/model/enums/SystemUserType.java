package com.nyh.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
public enum SystemUserType implements BaseEnum {
    ADMIN(0, "管理员"), COMMON(1, "普通用户");

    @EnumValue
    @JsonValue
    private Integer code;
    private String name;

    SystemUserType(Integer code, String name) {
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
