package com.carwash.carwash.repository;

import com.carwash.carwash.models.customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface customerRepo extends JpaRepository<customer,Long> {
}
