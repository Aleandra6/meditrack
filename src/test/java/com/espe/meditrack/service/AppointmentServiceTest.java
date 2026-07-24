package com.espe.meditrack.service;

import com.espe.meditrack.model.Appointment;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppointmentServiceTest {

    @Test
    void getValidAppointments_cincoCitasConDosInvalidas_emiteTresValidas() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .assertNext(appointment -> {
                    assertEquals("A1", appointment.getId());
                    assertEquals("CARDIOLOGÍA", appointment.getSpecialty());
                    assertTrue(appointment.getCostUsd() > 0);
                    assertFalse(appointment.getNotifyEmails().isEmpty());
                })
                .assertNext(appointment -> {
                    assertEquals("A2", appointment.getId());
                    assertEquals("PEDIATRÍA", appointment.getSpecialty());
                    assertTrue(appointment.getCostUsd() > 0);
                    assertFalse(appointment.getNotifyEmails().isEmpty());
                })
                .assertNext(appointment -> {
                    assertEquals("A3", appointment.getId());
                    assertEquals("DERMATOLOGÍA", appointment.getSpecialty());
                    assertTrue(appointment.getCostUsd() > 0);
                    assertFalse(appointment.getNotifyEmails().isEmpty());
                })
                .verifyComplete();
    }

    @Test
    void getValidAppointments_todasLasCitasInvalidas_emiteCitaDefault() {
        // Arrange
        AppointmentService service = new AppointmentService() {
            @Override
            protected Flux<Appointment> getAppointments() {
                return Flux.just(
                        new Appointment(
                                "I1",
                                "Paciente inválido uno",
                                "Cardiología",
                                0.0,
                                List.of("paciente@gmail.com")
                        ),
                        new Appointment(
                                "I2",
                                "Paciente inválido dos",
                                "Pediatría",
                                30.0,
                                List.of()
                        )
                );
            }
        };

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .assertNext(appointment -> {
                    assertEquals("DEFAULT", appointment.getId());
                    assertEquals("Paciente genérico", appointment.getPatientName());
                    assertEquals("SIN ESPECIALIDAD", appointment.getSpecialty());
                    assertEquals(
                            List.of("notificaciones@meditrack.com"),
                            appointment.getNotifyEmails()
                    );
                })
                .verifyComplete();
    }

    @Test
    void findById_idExistente_emiteCitaEncontrada() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act y Assert
        StepVerifier.create(service.findById("A1"))
                .assertNext(appointment -> {
                    assertEquals("A1", appointment.getId());
                    assertEquals("Ana Rosero", appointment.getPatientName());
                    assertEquals("Cardiología", appointment.getSpecialty());
                })
                .verifyComplete();
    }

    @Test
    void findById_idInexistente_terminaConError() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act y Assert
        StepVerifier.create(service.findById("A100"))
                .expectErrorMatches(error ->
                        error instanceof IllegalArgumentException
                                && error.getMessage().equals(
                                "No existe una cita con el id: A100"
                        )
                )
                .verify();
    }
}