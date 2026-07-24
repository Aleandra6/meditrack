package com.espe.meditrack.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    @Test
    void getters_datosValidos_devuelvenValoresDelConstructor() {
        // Arrange
        List<String> emails = List.of(
                "anaros5@hotmail.com",
                "alejandrach16@outlook.com"
        );

        Appointment appointment = new Appointment(
                "A1",
                "Ana Rosero",
                "Cardiología",
                45.50,
                emails
        );

        // Act
        String id = appointment.getId();
        String patientName = appointment.getPatientName();
        String specialty = appointment.getSpecialty();
        Double costUsd = appointment.getCostUsd();
        List<String> notifyEmails = appointment.getNotifyEmails();

        // Assert
        assertEquals("A1", id);
        assertEquals("Ana Rosero", patientName);
        assertEquals("Cardiología", specialty);
        assertEquals(45.50, costUsd);
        assertEquals(emails, notifyEmails);
    }

    @Test
    void constructor_listaOriginalModificada_noCambiaEstadoInterno() {
        // Arrange
        List<String> originalEmails = new ArrayList<>();
        originalEmails.add("anaros5@hotmail.com");

        Appointment appointment = new Appointment(
                "A1",
                "Ana Rosero",
                "Cardiología",
                45.50,
                originalEmails
        );

        // Act
        originalEmails.add("correo-nuevo@email.com");
        List<String> internalEmails = appointment.getNotifyEmails();

        // Assert
        assertEquals(1, internalEmails.size());
        assertEquals("anaros5@hotmail.com", internalEmails.get(0));
        assertNotSame(originalEmails, internalEmails);
    }

    @Test
    void getNotifyEmails_listaDevuelta_noExponeListaInterna() {
        // Arrange
        Appointment appointment = new Appointment(
                "A1",
                "Ana Rosero",
                "Cardiología",
                45.50,
                List.of("anaros5@hotmail.com")
        );

        // Act
        List<String> firstResult = appointment.getNotifyEmails();
        List<String> secondResult = appointment.getNotifyEmails();

        // Assert
        assertEquals(firstResult, secondResult);
        assertNotSame(firstResult, secondResult);

        assertThrows(
                UnsupportedOperationException.class,
                () -> firstResult.add("otro@email.com")
        );
    }
}