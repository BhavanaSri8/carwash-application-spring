package com.carwash.carwash.repository;

import com.carwash.carwash.models.Package;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PackageRepository extends JpaRepository<Package, Long> {
}
