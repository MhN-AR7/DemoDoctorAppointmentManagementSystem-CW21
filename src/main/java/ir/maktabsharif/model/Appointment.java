package ir.maktabsharif.model;

import ir.maktabsharif.enums.AppointmentStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "appointments")
public class Appointment extends BaseModel<Long> {
    @Embedded
    private Patient patient;

    @Column(name = "doctor_name", nullable = false)
    private String doctorName;

    @Column(name = "appointment_date", nullable = false)
    private LocalDate appointmentDate;

    @Column(name = "appointment_time", nullable = false)
    private LocalTime appointmentTime;

    @Column(name = "visit_price", nullable = false)
    private BigDecimal visitPrice;

    @Column(name = "tracking_code", nullable = false, unique = true)
    private UUID trackingCode;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;


    @PrePersist
    public void setCodeAndStatusAndCreatedAt() {
        this.trackingCode = UUID.randomUUID();
        this.status = AppointmentStatus.RESERVED;
        this.createdAt = LocalDateTime.now();
    }

    public Appointment(Patient patient, String doctorName, LocalDate appointmentDate, LocalTime appointmentTime, BigDecimal visitPrice) {
        this.patient = patient;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.visitPrice = visitPrice;
    }

    public Appointment() {
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public BigDecimal getVisitPrice() {
        return visitPrice;
    }

    public void setVisitPrice(BigDecimal visitPrice) {
        this.visitPrice = visitPrice;
    }

    public UUID getTrackingCode() {
        return trackingCode;
    }

    public void setTrackingCode(UUID trackingCode) {
        this.trackingCode = trackingCode;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return String.format("""
                ID: %d
                Patient: %s
                Doctor Name: %s | Appointment Date and Time: %s %s
                Visit Price: %s | Tracking Code: %s
                Status: %s | Created At: %s
                """, this.getId(), patient, doctorName, appointmentDate.toString(), appointmentTime.toString(),
                visitPrice.toString(), trackingCode.toString(), status.toString(), createdAt.toString());
    }
}
