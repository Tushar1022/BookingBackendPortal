package com.booking.BookingBackendPortal.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceRequest {
    // Getters and setters
    @NotBlank
    private String name;
    private String type;
    private String description;
    private Integer capacity;

    public ResourceRequest() {}

}