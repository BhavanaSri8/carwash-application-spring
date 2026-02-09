package com.carwash.carwash.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;
    public String phone;
    public String area;

    @OneToMany(mappedBy = "customer")
    public List<Booking> bookings;
}
