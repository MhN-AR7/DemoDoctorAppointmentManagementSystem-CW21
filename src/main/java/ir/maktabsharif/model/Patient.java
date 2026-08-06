package ir.maktabsharif.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Patient {
    @Column(name = "patient_name", nullable = false)
    private String patientName;

    @Column(name = "patient_national_code", nullable = false)
    private String patientNationalCode;

    @Column(name = "patient_phone_number")
    private String patientPhoneNumber;

    public Patient(String patientName, String patientNationalCode, String patientPhoneNumber) {
        this.patientName = patientName;
        this.patientNationalCode = patientNationalCode;
        this.patientPhoneNumber = patientPhoneNumber;
    }

    public Patient() {
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientNationalCode() {
        return patientNationalCode;
    }

    public void setPatientNationalCode(String patientNationalCode) {
        this.patientNationalCode = patientNationalCode;
    }

    public String getPatientPhoneNumber() {
        return patientPhoneNumber;
    }

    public void setPatientPhoneNumber(String patientPhoneNumber) {
        this.patientPhoneNumber = patientPhoneNumber;
    }

    @Override
    public String toString() {
        return String.format("{ Patient Name: %s | Patient National Code: %s | Patient Phone: %s }",
                patientName, patientNationalCode, patientPhoneNumber);
    }
}
