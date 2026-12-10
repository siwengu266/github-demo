package com.example.waimai.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public Result<?> handleBusiness(BusinessException e) {
        return Result.fail(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Result<?> handleOther(Exception e) {
        e.printStackTrace(); // 在 IDEA 控制台打印详细的红色错误
        return Result.fail("系统异常: " + e.getMessage()); // 把真正的错误原因返回给网页
    }
}