package ir.maktabsharif.service.appointment.impl;

import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.model.Appointment;
import ir.maktabsharif.repository.appointment.AppointmentRepo;
import ir.maktabsharif.repository.appointment.impl.AppointmentRepoImpl;
import ir.maktabsharif.service.appointment.AppointmentService;
import ir.maktabsharif.util.Rule;

import java.util.List;
import java.util.function.Predicate;

public class AppointmentServiceImpl implements AppointmentService {
    AppointmentRepo appointmentRepo = new AppointmentRepoImpl();

    @Override
    public Appointment register(Appointment appointment) throws BusinessException {
        validate(appointment);

        appointmentRepo.insert(appointment);

        return appointment;
    }

    @Override
    public Appointment getById(Long id) throws BusinessException {
        Rule.check(
                id <= 0,
                BusinessException::new,
                "ID Must be Positive!"
        );

        return appointmentRepo.findById(id)
                .orElseThrow(() -> new BusinessException("Appointment Not Found!"));
    }

    @Override
    public List<Appointment> getAll() {
        return appointmentRepo.findAll();
    }

    @Override
    public void delete(Long id) throws BusinessException {
        Rule.check(
                id <= 0,
                BusinessException::new,
                "ID Must be Positive!"
        );

        Rule.check(
                !appointmentRepo.delete(id),
                BusinessException::new,
                "Book Not Found!"
        );
    }

    @Override
    public void validate(Appointment appointment) throws BusinessException {
        if (appointment.getDoctorName().isBlank()) throw new BusinessException("your doctor name is empty");
        if (appointment.getPatient().getPatientName().isBlank()) throw new BusinessException("your Patient Name is empty");

        List<Appointment> appointmentList = appointmentRepo.findAll();

        Predicate<Appointment> checkPatient = a ->
             appointment.getPatient().getPatientName().equals(a.getPatient().getPatientName()) &&
                    appointment.getAppointmentTime().equals(a.getAppointmentTime()) &&
                    appointment.getAppointmentDate().equals(a.getAppointmentDate());

        if (appointmentList.stream().anyMatch(checkPatient))
            throw new BusinessException("patient cannot have multiple appointments at the same date and time");

        Predicate<Appointment> checkDoctor =a ->
            appointment.getDoctorName().equals(a.getDoctorName()) &&
                    appointment.getAppointmentTime().equals(a.getAppointmentTime()) &&
                    appointment.getAppointmentDate().equals(a.getAppointmentDate());

        if (appointmentList.stream().anyMatch(checkDoctor))
            throw new BusinessException("doctor cannot have more than one appointment at the same date and time");
    }
}
