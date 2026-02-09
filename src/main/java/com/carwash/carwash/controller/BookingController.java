package com.carwash.carwash.controller;

import com.carwash.carwash.DTO.BookingRequest;
import com.carwash.carwash.models.Booking;
import com.carwash.carwash.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public Booking createBooking(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }
}
