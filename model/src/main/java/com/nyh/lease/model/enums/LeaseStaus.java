package com.nyh.lease.model.enums;


import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * @author 28304
 * @date 2025/11/6
 * @description 租约状态枚举
 */
public enum LeaseStaus implements BaseEnum {
    SIGNING(1, "签约待确认"), SIGNED(2, "已签约"), CANCELED(3, "已取消"), EXPIRED(4, "已到期"), WITHDRAWING(5,
            "退租待确认"), WITHDRAWN(6, "已退租"), RENEWING(7, "续约待确认");;
    @EnumValue
    @JsonValue
    private Integer code;
    private String name;

    LeaseStaus(Integer code, String name) {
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
