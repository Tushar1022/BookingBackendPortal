package com.booking.BookingBackendPortal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Setter
@Getter
public class ReservationRequest {
    // Getters and setters
    @NotNull
    private Long resourceId;

    @NotNull
    private BigDecimal price;

    @NotNull
    private Instant startTime;

    @NotNull
    private Instant endTime;

    public ReservationRequest() {}

}