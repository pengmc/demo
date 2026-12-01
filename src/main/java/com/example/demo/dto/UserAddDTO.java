package com.example.demo.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
// ignoreUnknown=false：前端传多余字段直接报错，严格校验；内部接口可以删掉这个注解
@JsonIgnoreProperties(ignoreUnknown = false)
public class UserAddDTO {

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotNull(message = "年龄不能为空")
    @Min(value = 0, message = "年龄不能小于0")
    private Integer age;
}
