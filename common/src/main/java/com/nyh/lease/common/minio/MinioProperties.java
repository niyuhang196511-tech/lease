package com.nyh.lease.common.minio;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author 28304
 * @date 2025/11/5
 * @description
 */
@Data
@ConfigurationProperties(prefix = "minio") // 批量注入配置
public class MinioProperties {
    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String bucketName;
}
