package org.example.java_web_service_session08_bai1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequest {

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Số lượng không được âm")
    private Integer quantity;
}