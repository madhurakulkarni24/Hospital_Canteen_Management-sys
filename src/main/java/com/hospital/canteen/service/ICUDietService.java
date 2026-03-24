package com.hospital.canteen.service;

import com.hospital.canteen.dto.ICUDietDtos;
import com.hospital.canteen.entity.ICUDiet;
import com.hospital.canteen.entity.Patient;
import com.hospital.canteen.entity.enums.PatientType;
import com.hospital.canteen.entity.enums.UserRole;
import com.hospital.canteen.exception.InvalidOperationException;
import com.hospital.canteen.exception.ResourceNotFoundException;
import com.hospital.canteen.repository.ICUDietRepository;
import com.hospital.canteen.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ICUDietService {

    private final ICUDietRepository icuDietRepository;
    private final PatientRepository patientRepository;
    private final RoleValidationService roleValidationService;

    public ICUDiet assignDiet(ICUDietDtos.AssignDietRequest request) {
        roleValidationService.requireRole(request.getAdminUserId(), UserRole.ADMIN);

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        if (patient.getType() != PatientType.ICU) {
            throw new InvalidOperationException("ICU diet can only be assigned to ICU patients");
        }

        ICUDiet diet = new ICUDiet();
        diet.setPatient(patient);
        diet.setMealTime(request.getMealTime());
        diet.setFoodItem(request.getFoodItem());
        return icuDietRepository.save(diet);
    }

    public List<ICUDiet> getDietByPatientId(Long patientId) {
        return icuDietRepository.findByPatientId(patientId);
    }
}
