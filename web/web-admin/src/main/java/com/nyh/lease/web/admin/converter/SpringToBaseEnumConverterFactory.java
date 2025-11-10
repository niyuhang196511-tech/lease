package com.nyh.lease.web.admin.converter;

import com.nyh.lease.model.enums.BaseEnum;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 通用枚举转换器工厂
 */
@Component
public class SpringToBaseEnumConverterFactory implements ConverterFactory<String, BaseEnum> {
    @Override
    public <T extends BaseEnum> Converter<String, T> getConverter(Class<T> targetType) {
        return source -> {

            if (source == null || source.isBlank()) {
                return null;
            }

            T[] enumConstants = targetType.getEnumConstants();

            if (enumConstants == null) {
                throw new IllegalArgumentException("类型 " + targetType.getName() + " 不是枚举类型");
            }

            return Arrays.stream(enumConstants)
                    .filter(en -> en.getCode()
                            .equals(Integer.valueOf(source)))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException(
                            "无法将 " + source + " 转换为 " + targetType.getName() + " 枚举类型"));
        };
    }
}
