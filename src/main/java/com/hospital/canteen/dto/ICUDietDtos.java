package com.hospital.canteen.dto;

import com.hospital.canteen.entity.enums.MealTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class ICUDietDtos {

    @Data
    public static class AssignDietRequest {
        @NotNull
        private Long adminUserId;
        @NotNull
        private Long patientId;
        @NotNull
        private MealTime mealTime;
        @NotBlank
        private String foodItem;
    }
}
