package com.nyh.lease.web.admin.service.impl;

import com.nyh.lease.common.minio.MinioProperties;
import com.nyh.lease.web.admin.service.FileUploadService;
import io.minio.*;
import io.minio.errors.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * @author 28304
 * @date 2025/11/5
 * @description
 */
@Service
public class FileUploadServiceImpl implements FileUploadService {

    @Autowired
    private MinioProperties minioProperties;

    @Autowired
    private MinioClient minioClient;

    /**
     * 确保存储桶存在，如果不存在则创建
     */
    private void ensureBucketExists() throws Exception {
        boolean bucketExists = minioClient.bucketExists(BucketExistsArgs.builder()
                .bucket(minioProperties.getBucketName())
                .build());
        if (!bucketExists) {
            // 创建存储桶
            minioClient.makeBucket(MakeBucketArgs.builder()
                    .bucket(minioProperties.getBucketName())
                    .build());
            // 设置存储桶策略为公共读取
            minioClient.setBucketPolicy(SetBucketPolicyArgs.builder()
                    .bucket(minioProperties.getBucketName())
                    .config(createBucketPolicyConfig(minioProperties.getBucketName()))
                    .build());
        }

    }

    /**
     * 创建存储桶策略配置
     * 允许所有人访问这个桶的所有资源
     *
     * @param bucketName 存储桶名称
     * @return 存储桶策略配置JSON字符串
     */
    private String createBucketPolicyConfig(String bucketName) {
        // JDK13提供的新特性 文本块
        return """
                {
                  "Statement" : [ {
                    "Action" : "s3:GetObject",
                    "Effect" : "Allow",
                    "Principal" : "*",
                    "Resource" : "arn:aws:s3:::%s/*"
                  } ],
                  "Version" : "2012-10-17"
                }
                """.formatted(bucketName); // 使用formatted方法替换%s占位符
    }

    /**
     * 文件上传
     *
     * @param multipartFile 上传的文件
     * @return 文件访问URL
     */
    @Override
    public String upload(MultipartFile multipartFile) throws Exception {
        // 确保存储桶存在
        ensureBucketExists();


        String fileName = "%s/%s-%s".formatted(new SimpleDateFormat("yyyyMMdd").format(new Date()), UUID.randomUUID(),
                multipartFile.getOriginalFilename());
        minioClient.putObject(PutObjectArgs.builder()
                .bucket(minioProperties.getBucketName())
                .object(fileName)
                .stream(multipartFile.getInputStream(), multipartFile.getSize(), -1)
                .contentType(multipartFile.getContentType())
                .build());
        return String.join("/", minioProperties.getEndpoint(), minioProperties.getBucketName(), fileName);

    }
}
