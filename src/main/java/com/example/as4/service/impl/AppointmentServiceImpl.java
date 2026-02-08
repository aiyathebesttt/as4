package com.example.as4.service.impl;

import com.example.as4.model.dto.AppointmentDTO;
import com.example.as4.model.entity.Appointment;
import com.example.as4.repository.IAppointmentRepository; // <-- Новый импорт с буквой I
import com.example.as4.service.IAppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements IAppointmentService {

    // Используем репозиторий с буквой I
    private final IAppointmentRepository repository;

    @Override
    public Appointment create(AppointmentDTO dto) {
        Appointment appointment = new Appointment();
        appointment.setClientName(dto.getClientName());
        appointment.setPhone(dto.getPhone());
        appointment.setService(dto.getService());
        appointment.setPrice(dto.getPrice());
        return repository.save(appointment);
    }

    @Override
    public List<Appointment> getAll() {
        return repository.findAll();
    }

    @Override
    public Appointment getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
    }

    @Override
    public Appointment update(Long id, AppointmentDTO dto) {
        Appointment existing = getById(id);
        existing.setClientName(dto.getClientName());
        existing.setPhone(dto.getPhone());
        existing.setService(dto.getService());
        existing.setPrice(dto.getPrice());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}