package com.nyh.lease.web.admin.service;

import io.minio.errors.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 文件上传服务
 */
public interface FileUploadService {
    /**
     * 文件上传
     *
     * @param multipartFile 上传的文件
     * @return 文件访问URL
     */
    String upload(MultipartFile multipartFile) throws Exception;
}
