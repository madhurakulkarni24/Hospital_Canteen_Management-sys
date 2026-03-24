package com.hospital.canteen.controller;

import com.hospital.canteen.dto.MenuDtos;
import com.hospital.canteen.entity.FoodMenu;
import com.hospital.canteen.service.MenuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @GetMapping
    public List<FoodMenu> getAllFoodItems() {
        return menuService.getAllFoodItems();
    }

    @PostMapping
    public FoodMenu addFoodItem(@RequestParam Long adminUserId, @Valid @RequestBody MenuDtos.FoodMenuRequest request) {
        return menuService.addFoodItem(adminUserId, request);
    }

    @DeleteMapping("/{id}")
    public void deleteFoodItem(@RequestParam Long adminUserId, @PathVariable Long id) {
        menuService.deleteFoodItem(adminUserId, id);
    }
}
