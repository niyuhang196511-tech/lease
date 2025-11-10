package com.nyh.lease.web.admin.config;

import com.nyh.lease.web.admin.converter.SpringToBaseEnumConverterFactory;
import com.nyh.lease.web.admin.converter.StringToItemTypeConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author 28304
 * @date 2025/11/3
 * @description
 */
@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

//    @Autowired
//    private StringToItemTypeConverter stringToItemTypeConverter;
//
//    @Override
//    public void addFormatters(FormatterRegistry registry) {
//        registry.addConverter(stringToItemTypeConverter);
//    }

    @Autowired
    private SpringToBaseEnumConverterFactory springToBaseEnumConverterFactory;

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverterFactory(springToBaseEnumConverterFactory);
    }
}
