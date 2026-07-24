package com.espe.meditrack.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Appointment {
    private final String id;
    private final String patientName;
    private final String specialty;
    private final Double costUsd;
    private final List<String> notifyEmails;

    public Appointment(
            String id,
            String patientName,
            String specialty,
            Double costUsd,
            List<String> notifyEmails
    ) {
        this.id = id;
        this.patientName = patientName;
        this.specialty = specialty;
        this.costUsd = costUsd;

        /*
         * Copia defensiva en el constructor:
         * evita que una modificación realizada sobre la lista original
         * cambie el estado interno del objeto Appointment.
         */
        this.notifyEmails = notifyEmails == null
                ? Collections.emptyList()
                : Collections.unmodifiableList(new ArrayList<>(notifyEmails));
    }

    public String getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Double getCostUsd() {
        return costUsd;
    }

    public List<String> getNotifyEmails() {
        /*
         * Se devuelve una nueva lista de solo lectura para evitar
         * que el código externo modifique la lista interna.
         */
        return Collections.unmodifiableList(new ArrayList<>(notifyEmails));
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Appointment that)) {
            return false;
        }

        return Objects.equals(id, that.id)
                && Objects.equals(patientName, that.patientName)
                && Objects.equals(specialty, that.specialty)
                && Objects.equals(costUsd, that.costUsd)
                && Objects.equals(notifyEmails, that.notifyEmails);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, patientName, specialty, costUsd, notifyEmails);
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id='" + id + '\'' +
                ", patientName='" + patientName + '\'' +
                ", specialty='" + specialty + '\'' +
                ", costUsd=" + costUsd +
                ", notifyEmails=" + notifyEmails +
                '}';
    }
}
