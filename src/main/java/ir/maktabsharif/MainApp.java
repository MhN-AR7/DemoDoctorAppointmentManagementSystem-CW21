package ir.maktabsharif;

import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.model.Appointment;
import ir.maktabsharif.model.Patient;
import ir.maktabsharif.service.appointment.AppointmentService;
import ir.maktabsharif.service.appointment.impl.AppointmentServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class MainApp {
    static void main() throws BusinessException {
        AppointmentService appointmentService = new AppointmentServiceImpl();

        Patient patient1 = new Patient("Ali Ahmadi", "0012345678", "09121234567");
        Patient patient2 = new Patient("Sara Mohammadi", "0098765432", "09351234567");
        Patient patient3 = new Patient("Reza Karimi", "0055512345", "09193334455");
        Patient patient4 = new Patient("Sara Mohammadi", "0098765432", "09351234567");
        Patient patient5 = new Patient("Niloofar Hosseini", "0077788899", "09214445566");

        Appointment appointment1 = new Appointment(
                patient1,
                "Dr. Ahmadi",
                LocalDate.of(2026, 8, 10),
                LocalTime.of(9, 0),
                new BigDecimal("450000")
        );

        Appointment appointment2 = new Appointment(
                patient2,
                "Dr. Ahmadi",
                LocalDate.of(2026, 8, 10),
                LocalTime.of(9, 30),
                new BigDecimal("450000")
        );

        Appointment appointment3 = new Appointment(
                patient3,
                "Dr. Ahmadi",
                LocalDate.of(2026, 8, 10),
                LocalTime.of(10, 0),
                new BigDecimal("450000")
        );

        Appointment appointment4 = new Appointment(
                patient4,
                "Dr. Mohammadi",
                LocalDate.of(2026, 8, 10),
                LocalTime.of(9, 0),
                new BigDecimal("500000")
        );

        Appointment appointment5 = new Appointment(
                patient5,
                "Dr. Mohammadi",
                LocalDate.of(2026, 8, 10),
                LocalTime.of(9, 30),
                new BigDecimal("500000")
        );

        appointmentService.register(appointment1);
        appointmentService.register(appointment2);
        appointmentService.register(appointment3);
        appointmentService.register(appointment4);
        appointmentService.register(appointment5);
    }
}
