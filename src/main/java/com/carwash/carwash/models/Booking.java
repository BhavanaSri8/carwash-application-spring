package com.carwash.carwash.models;

import com.carwash.carwash.models.CleaningType;
import com.carwash.carwash.models.cleaner;
import com.carwash.carwash.models.customer;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @JsonIgnoreProperties("bookings")

    @ManyToOne
    public customer customer;

    @JsonIgnoreProperties("bookings")

    @ManyToOne
    public cleaner cleaner;

    @ManyToOne
    public Package pkg;

    @ManyToOne
    public CleaningType cleaningType;

    public LocalDate startDate;
    public LocalDate endDate;
}
