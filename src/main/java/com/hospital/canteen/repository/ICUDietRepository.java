package com.hospital.canteen.repository;

import com.hospital.canteen.entity.ICUDiet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICUDietRepository extends JpaRepository<ICUDiet, Long> {
    List<ICUDiet> findByPatientId(Long patientId);
}
