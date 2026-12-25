package com.appointment.controller;

import com.appointment.PatientClient;
import com.appointment.model.Appointment;
import com.appointment.repository.AppointmentRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final PatientClient patientClient;

    public AppointmentController(
            AppointmentRepository appointmentRepository,
            PatientClient patientClient) {
        this.appointmentRepository = appointmentRepository;
        this.patientClient = patientClient;
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {

        if (!patientClient.patientExists(appointment.getPatientId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Patient not found"
            );
        }

        return appointmentRepository.save(appointment);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }
}