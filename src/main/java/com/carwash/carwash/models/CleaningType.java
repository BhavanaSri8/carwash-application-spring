package com.carwash.carwash.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CleaningType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;   // FULL_CLEAN, OUTER_CLEAN_WATERING
}

