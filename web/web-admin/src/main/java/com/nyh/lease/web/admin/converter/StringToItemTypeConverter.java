package com.nyh.lease.web.admin.converter;

import com.nyh.lease.model.enums.ItemType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 将参数转换为枚举类型
 */
@Component
public class StringToItemTypeConverter implements Converter<String, ItemType> {
    @Override
    public ItemType convert(String source) {
        ItemType[] values = ItemType.values();
        for (ItemType itemType : values) {
            if (itemType.getCode()
                    .equals(Integer.valueOf(source))) {
                return itemType;
            }
        }
        throw new RuntimeException("参数转换为枚举类型失败");
    }
}
