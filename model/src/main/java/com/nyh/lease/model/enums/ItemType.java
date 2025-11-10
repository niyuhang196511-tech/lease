package com.nyh.lease.model.enums;


import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 标签类别
 */
public enum ItemType implements BaseEnum {
    APARTMENT(1, "公寓"), ROOM(2, "房间");

    @EnumValue // MyBatis Plus提供的TypeHandler处理器，可以将数据类型值与实体类枚举属性进行相互转换
    @JsonValue // Jackson提供的注解，可以将枚举属性值转换为JSON数据
    private final Integer code;
    private final String name;

    ItemType(Integer code, String name) {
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
