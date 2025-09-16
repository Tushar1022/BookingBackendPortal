package com.booking.BookingBackendPortal.dto;

import jakarta.validation.constraints.NotBlank;

public class ResourceRequest {
    @NotBlank
    private String name;
    private String type;
    private String description;
    private Integer capacity;

    public ResourceRequest() {}

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}