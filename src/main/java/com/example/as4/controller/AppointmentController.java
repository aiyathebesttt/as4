package com.example.as4.controller;

import com.example.as4.model.dto.AppointmentDTO;
import com.example.as4.model.entity.Appointment;
import com.example.as4.service.IAppointmentService; // Импорт изменился
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    // Используем интерфейс с буквой I
    private final IAppointmentService service;

    @PostMapping
    public Appointment create(@RequestBody AppointmentDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Appointment getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Appointment update(@PathVariable Long id, @RequestBody AppointmentDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}