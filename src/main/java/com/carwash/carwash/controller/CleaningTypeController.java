package com.carwash.carwash.controller;

import com.carwash.carwash.models.CleaningType;
import com.carwash.carwash.repository.CleaningTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cleaning-types")
public class CleaningTypeController {

    @Autowired
    private CleaningTypeRepository repository;

    @PostMapping
    public CleaningType create(@RequestBody CleaningType type) {
        type.id = null;
        return repository.save(type);
    }

    @GetMapping
    public List<CleaningType> getAll() {
        return repository.findAll();
    }
}
