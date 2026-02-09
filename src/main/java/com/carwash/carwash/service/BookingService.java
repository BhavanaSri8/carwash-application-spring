package com.carwash.carwash.service;

import com.carwash.carwash.DTO.BookingRequest;
import com.carwash.carwash.exception.ResourceNotFoundException;
import com.carwash.carwash.models.*;
import com.carwash.carwash.models.Package;
import com.carwash.carwash.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private customerRepo customerRepository;

    @Autowired
    private cleanerRepo cleanerRepository;

    @Autowired
    private PackageRepository packageRepository;

    @Autowired
    private CleaningTypeRepository cleaningTypeRepository;

    public Booking createBooking(BookingRequest request) {

        // 1. Get customer
        customer customer = customerRepository.findById(request.customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        // 2. Find available cleaner in same area
        cleaner cleaner = cleanerRepository.findAll().stream()
                .filter(c -> c.available &&
                        c.area.equalsIgnoreCase(customer.area))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Service not available in this area"));

        // 3. Get package
        Package pkg = packageRepository.findById(request.packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found"));

        // 4. Get cleaning type
        CleaningType cleaningType = cleaningTypeRepository.findById(request.cleaningTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Cleaning type not found"));

        // 5. Calculate end date
        LocalDate endDate = request.startDate.plusDays(pkg.durationDays);

        // 6. Create booking
        Booking booking = new Booking();
        booking.customer = customer;
        booking.cleaner = cleaner;
        booking.pkg = pkg;
        booking.cleaningType = cleaningType;
        booking.startDate = request.startDate;
        booking.endDate = endDate;

        // 7. Mark cleaner unavailable
        cleaner.available = false;
        cleanerRepository.save(cleaner);

        return bookingRepository.save(booking);
    }
}
