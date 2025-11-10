package com.nyh.lease.web.admin.controller.apartment;

import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.PaymentType;
import com.nyh.lease.web.admin.service.PaymentTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/2
 * @description 接口调用出现错误状态码
 * 路径写错或者资源不存在 404
 * 请求方式错误 405
 * 无权访问 403
 * 参数错误 400
 * 服务器内部异常 500
 * 请求成功 200
 * 接口的主要功能：
 * 接收请求，获取数据（@RequestParam、@PathVariable、@RequestBody、@RequestHeader、@CookieValue、HttpServletRequest）
 * 调用业务层，完成业务处理、处理数据
 * 返回结果给调用者：可能移动端、PC端、第三方、物联网设备，统一结果封装
 */
@Tag(name = "房间支付方式管理", description = "房间支付方式管理相关接口")
@RestController
@RequestMapping("/admin/payment")
public class PaymentTypeController {

    @Autowired
    private PaymentTypeService paymentTypeService;

    @Operation(description = "获取支付方式列表")
    @GetMapping("/list")
    public Result<List<PaymentType>> list() {
        List<PaymentType> paymentTypeList = paymentTypeService.list();
        return Result.ok(paymentTypeList);
    }

    @Operation(description = "根据ID删除支付方式")
    @DeleteMapping("/deleteById")
    public Result<PaymentType> deleteById(@RequestParam Long id) {
        paymentTypeService.removeById(id);
        return Result.ok();
    }

    @Operation(description = "保存或更新支付方式")
    @PostMapping("/saveOrUpdate")
    public Result<PaymentType> saveOrUpdate(@RequestBody PaymentType paymentType) {
        paymentTypeService.saveOrUpdate(paymentType);
        return Result.ok();
    }
}
