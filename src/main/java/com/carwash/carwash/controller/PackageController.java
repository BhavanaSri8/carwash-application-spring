package com.carwash.carwash.controller;

import com.carwash.carwash.models.Package;
import com.carwash.carwash.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages")
public class PackageController {

    @Autowired
    private PackageRepository repository;

    @PostMapping
    public Package create(@RequestBody Package pkg) {
        pkg.id = null;
        return repository.save(pkg);
    }

    @GetMapping
    public List<Package> getAll() {
        return repository.findAll();
    }
}
