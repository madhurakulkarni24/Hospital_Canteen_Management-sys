package com.hospital.canteen.entity;

import com.hospital.canteen.entity.enums.MealTime;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "icu_diets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ICUDiet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MealTime mealTime;

    @Column(nullable = false)
    private String foodItem;
}
