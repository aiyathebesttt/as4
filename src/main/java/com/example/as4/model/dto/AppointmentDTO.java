package com.example.as4.model.dto;

import lombok.Data;

@Data
public class AppointmentDTO {
    private String clientName;
    private String phone;
    private String service;
    private Double price;
}