package com.example.demo.common;

import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import javax.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 放在GlobalExceptionHandler里面
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<?> httpMessageNotReadableException(HttpMessageNotReadableException e) {
        String msg = "JSON解析失败：参数类型错误，请传入合法数字";
        // 可选：提取原始异常信息
        if(e.getCause() instanceof InvalidFormatException){
            InvalidFormatException cause = (InvalidFormatException) e.getCause();
            msg = "参数【" + cause.getPathReference() + "】类型错误，需要传入整数";
        }
        return Result.fail(500, msg);
    }

    // JSON入参校验异常
    @ExceptionHandler(BindException.class)
    public Result<?> bindException(BindException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        // 传 错误码 + 消息，比如 500
        return Result.fail(500, message);
    }

    // @RequestParam 单个参数校验异常
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<?> constraintViolationException(ConstraintViolationException e) {
        return Result.fail(500, e.getMessage());
    }

    // 兜底异常
    @ExceptionHandler(Exception.class)
    public Result<?> exception(Exception e) {
        e.printStackTrace();
        return Result.fail(500, "服务器异常：" + e.getMessage());
    }
}
