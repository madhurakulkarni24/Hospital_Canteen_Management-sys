package com.hospital.canteen.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

public class MenuDtos {
    @Data
    public static class FoodMenuRequest {
        @NotBlank
        private String name;
        @NotBlank
        private String category;
        @NotNull
        @DecimalMin("0.0")
        private BigDecimal price;
    }
}
