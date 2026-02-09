package com.carwash.carwash.controller;

import com.carwash.carwash.models.cleaner;
import com.carwash.carwash.service.CleanerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
        @RequestMapping("/cleaners")
        public class cleanerController {

            @Autowired
            private CleanerService service;

            @PostMapping
            public cleaner create(@RequestBody cleaner cleaner) {
                return service.create(cleaner);
            }

            @GetMapping
            public List<cleaner> getAll() {
                return service.getAll();
            }

            @GetMapping("/{id}")
            public cleaner getById(@PathVariable Long id) {
                return service.getById(id);
            }

            @PutMapping("/{id}")
            public cleaner update(@PathVariable Long id,
                                  @RequestBody cleaner cleaner) {
                return service.update(id, cleaner);
            }

            @DeleteMapping("/{id}")
            public String delete(@PathVariable Long id) {
                service.delete(id);
                return "Cleaner deleted successfully";
            }


            @GetMapping("/check/{area}")
            public String checkService(@PathVariable String area) {

                boolean available = service.isServiceAvailable(area);

                if (available) {
                    return "Service available in " + area;
                } else {
                    return "Service not available in " + area;
                }
            }

}
