package com.carwash.carwash.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "packages")
public class Package {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;          // WEEKLY, MONTHLY, YEARLY

    public int durationDays;     // 7, 30, 365

    public double price;
}
