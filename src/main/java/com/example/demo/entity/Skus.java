package com.example.demo.entity;


import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class Skus {
    @Schema(description="")
    @TableId(type = IdType.AUTO)
    private Long id;
    @Schema(description="")
    private String skusName;
    @Schema(description="")
    private Long goodId;
//    private String orderNo;
//    @Schema(description="")
    @Schema(description="")
    private Integer stock;
    @Schema(description="")
    private BigDecimal price;
//    @Schema(description="")
//    private Long userId;
    @Schema(description="")
    private String img;
    @Schema(description="")
    private Date createDt;
}
