package com.carwash.carwash.service;

import com.carwash.carwash.exception.ResourceNotFoundException;
import com.carwash.carwash.models.cleaner;
import com.carwash.carwash.repository.cleanerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CleanerService {

    @Autowired
    private cleanerRepo repository;

    public cleaner create(cleaner cleaner) {
        return repository.save(cleaner);
    }

    public List<cleaner> getAll() {
        return repository.findAll();
    }

    public cleaner getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cleaner not found with id " + id));
    }


    public cleaner update(Long id, cleaner updated) {
        cleaner cleaner = getById(id);

        cleaner.name = updated.name;
        cleaner.experience = updated.experience;
        cleaner.salary = updated.salary;
        cleaner.area = updated.area;
        cleaner.available = updated.available;

        return repository.save(cleaner);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public boolean isServiceAvailable(String customerArea) {
        return repository.findAll().stream()
                .anyMatch(cleaner ->
                        cleaner.available &&
                                cleaner.area.equalsIgnoreCase(customerArea)
                );
    }
}
