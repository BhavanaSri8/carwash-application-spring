package com.carwash.carwash.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class cleaner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;
    public int experience;
    public double salary;
    public String area;
    public boolean available = true;

    @JsonIgnoreProperties({"bookings"})

    @OneToMany(mappedBy = "cleaner")
    public List<Booking> bookings;
}
