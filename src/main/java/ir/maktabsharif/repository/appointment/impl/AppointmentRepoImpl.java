package ir.maktabsharif.repository.appointment.impl;

import ir.maktabsharif.model.Appointment;
import ir.maktabsharif.repository.appointment.AppointmentRepo;
import ir.maktabsharif.util.HibernateUtil;

import java.util.List;
import java.util.Optional;

public class AppointmentRepoImpl implements AppointmentRepo {
    @Override
    public void insert(Appointment appointment) {
        HibernateUtil.inTxReturn(
                em -> {
                    em.persist(appointment);
                    return appointment;
                }
        );
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        return Optional.ofNullable(HibernateUtil.inTxReturn(em -> em.find(Appointment.class, id)));
    }

    @Override
    public List<Appointment> findAll() {
        return HibernateUtil.read(em ->
                em.createQuery("from Appointment ", Appointment.class).getResultList()
        );
    }


    @Override
    public boolean delete(Long id) {
        return HibernateUtil.inTxReturn(
                em -> {
                    Appointment existingAppointment = em.find(Appointment.class, id);

                    if (existingAppointment == null) return null;

                    em.remove(existingAppointment);

                    return existingAppointment;
                }
        ) != null;
    }
}
