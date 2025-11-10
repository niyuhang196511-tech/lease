package com.nyh.lease.web.admin.controller.apartment;

import com.nyh.lease.common.result.Result;
import com.nyh.lease.web.admin.service.FileUploadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author 28304
 * @date 2025/11/5
 * @description
 */
@Tag(name = "文件管理", description = "文件管理相关接口")
@RestController
@RequestMapping("/admin/file")
public class FileUploadController {

    @Autowired
    private FileUploadService fileUploadService;

    // 所有Controller都需要做异常的捕获，太麻烦了，代码重复，所以需要全局的统一异常处理器
    @Operation(summary = "文件上传", description = "上传文件到服务器")
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile multipartFile) throws Exception {
        String url = fileUploadService.upload(multipartFile);
        return Result.ok(url);
    }
}
