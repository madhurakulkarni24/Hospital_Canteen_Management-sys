package com.hospital.canteen.controller;

import com.hospital.canteen.dto.ICUDietDtos;
import com.hospital.canteen.entity.ICUDiet;
import com.hospital.canteen.service.ICUDietService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/icu-diet")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ICUDietController {

    private final ICUDietService icuDietService;

    @PostMapping
    public ICUDiet assignDiet(@Valid @RequestBody ICUDietDtos.AssignDietRequest request) {
        return icuDietService.assignDiet(request);
    }

    @GetMapping("/{patientId}")
    public List<ICUDiet> getDietByPatientId(@PathVariable Long patientId) {
        return icuDietService.getDietByPatientId(patientId);
    }
}
