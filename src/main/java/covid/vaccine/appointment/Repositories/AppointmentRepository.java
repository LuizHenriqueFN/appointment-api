package covid.vaccine.appointment.Repositories;

import covid.vaccine.appointment.Entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository
                extends JpaRepository<Appointment, Integer>, JpaSpecificationExecutor<Appointment> {

        /**
         * Busca todos os agendamentos carregando Paciente, Vacina e Unidade de Saúde na
         * mesma consulta (Eager Loading).
         * Substitui a antiga projeção de DTO via construtor.
         */
        @Query("SELECT a FROM Appointment a " +
                        "JOIN FETCH a.patient " +
                        "LEFT JOIN FETCH a.vaccine " +
                        "LEFT JOIN FETCH a.healthUnit")
        List<Appointment> findAllFull();

        /**
         * Busca um agendamento específico carregando todos os seus relacionamentos.
         */
        @Query("SELECT a FROM Appointment a " +
                        "JOIN FETCH a.patient " +
                        "LEFT JOIN FETCH a.vaccine " +
                        "LEFT JOIN FETCH a.healthUnit " +
                        "WHERE a.id = :id")
        Optional<Appointment> findByIdFull(@Param("id") Integer id);
}