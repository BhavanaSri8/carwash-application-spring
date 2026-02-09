package com.carwash.carwash.DTO;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequest {

    public Long customerId;
    public Long packageId;
    public Long cleaningTypeId;
    public LocalDate startDate;
}
