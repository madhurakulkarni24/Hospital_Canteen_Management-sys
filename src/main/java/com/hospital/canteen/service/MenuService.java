package com.hospital.canteen.service;

import com.hospital.canteen.dto.MenuDtos;
import com.hospital.canteen.entity.FoodMenu;
import com.hospital.canteen.entity.enums.UserRole;
import com.hospital.canteen.exception.ResourceNotFoundException;
import com.hospital.canteen.repository.FoodMenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final FoodMenuRepository foodMenuRepository;
    private final RoleValidationService roleValidationService;

    public FoodMenu addFoodItem(Long adminUserId, MenuDtos.FoodMenuRequest request) {
        roleValidationService.requireRole(adminUserId, UserRole.ADMIN);

        FoodMenu menu = new FoodMenu();
        menu.setName(request.getName());
        menu.setCategory(request.getCategory());
        menu.setPrice(request.getPrice());
        return foodMenuRepository.save(menu);
    }

    public List<FoodMenu> getAllFoodItems() {
        return foodMenuRepository.findAll();
    }

    public void deleteFoodItem(Long adminUserId, Long id) {
        roleValidationService.requireRole(adminUserId, UserRole.ADMIN);
        FoodMenu menu = foodMenuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with id: " + id));
        foodMenuRepository.delete(menu);
    }
}
