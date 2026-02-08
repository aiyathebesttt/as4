package com.example.as4.service;

import com.example.as4.model.dto.AppointmentDTO;
import com.example.as4.model.entity.Appointment;
import java.util.List;

// Добавили букву I в название
public interface IAppointmentService {
    Appointment create(AppointmentDTO dto);
    List<Appointment> getAll();
    Appointment getById(Long id);
    Appointment update(Long id, AppointmentDTO dto);
    void delete(Long id);
}