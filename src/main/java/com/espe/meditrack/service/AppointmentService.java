package com.espe.meditrack.service;

import com.espe.meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Locale;

@Service
public class AppointmentService {
    private final List<Appointment> appointments = List.of(
            new Appointment(
                    "A1",
                    "Ana Rosero",
                    "Cardiología",
                    45.50,
                    List.of("anaros5@hotmail.com")
            ),
            new Appointment(
                    "A2",
                    "Carlos Chiluisa",
                    "Pediatría",
                    30.00,
                    List.of("carloschi@gmail.com", "alejandrachi6@outlook.com")
            ),
            new Appointment(
                    "A3",
                    "María Martillo",
                    "Dermatología",
                    55.75,
                    List.of("mmartillo@gmail.com")
            ),
            new Appointment(
                    "A4",
                    "Luis Gómez",
                    "Neurología",
                    0.00,
                    List.of("lgomez@gmail.com")
            ),
            new Appointment(
                    "A5",
                    "Sofía Martínez",
                    "Odontología",
                    25.00,
                    List.of()
            )
    );

    /**
     * Devuelve únicamente las citas válidas.

     */
    public Flux<Appointment> getValidAppointments() {
        return getAppointments()
                /*
                 * filter se utiliza para permitir únicamente las citas que cumple la regla del negocio

                 */
                .filter(this::isValid)

                /*
                 * map transforma cada cita válida.

                 */
                .map(this::convertSpecialtyToUppercase)

                /*
                 * defaultIfEmpty emite una cita genérica si, despues del filtro no queda ningun elemento

                 */
                .defaultIfEmpty(createDefaultAppointment());
    }

    /**
     * Busca una cita por su identificador.
     */
    public Mono<Appointment> findById(String id) {
        return getAppointments()
                /*
                 * filter conserva únicamente la cita cuyo id

                 */
                .filter(appointment ->
                        appointment.getId().equalsIgnoreCase(id)
                )
                .next()

                /*
                 * switchIfEmpty cambia a un Mono de error cuando no existe una cita con el identificador solicitado

                 */
                .switchIfEmpty(
                        Mono.error(
                                new IllegalArgumentException(
                                        "No existe una cita con el id: " + id
                                )
                        )
                );
    }

    /**
     * Crea el flujo base de citas almacenadas en memoria.
     */
    protected Flux<Appointment> getAppointments() {
        return Flux.fromIterable(appointments);
    }

    /**
     * Valida la regla de negocio de la cita.
     */
    private boolean isValid(Appointment appointment) {
        return appointment.getCostUsd() != null
                && appointment.getCostUsd() > 0
                && appointment.getNotifyEmails() != null
                && !appointment.getNotifyEmails().isEmpty();
    }

    /**
     * Transforma la especialidad a mayúsculas

     */
    private Appointment convertSpecialtyToUppercase(Appointment appointment) {
        String uppercaseSpecialty = appointment.getSpecialty() == null
                ? ""
                : appointment.getSpecialty().toUpperCase(Locale.ROOT);

        return new Appointment(
                appointment.getId(),
                appointment.getPatientName(),
                uppercaseSpecialty,
                appointment.getCostUsd(),
                appointment.getNotifyEmails()
        );
    }

    /**
     * Cita emitida cuando el filtro no deja ningún elemento.
     */
    private Appointment createDefaultAppointment() {
        return new Appointment(
                "DEFAULT",
                "Paciente genérico",
                "SIN ESPECIALIDAD",
                1.00,
                List.of("notificaciones@meditrack.com")
        );
    }
}
