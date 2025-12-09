package covid.vaccine.appointment.Repositories.Specifications;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import covid.vaccine.appointment.Entities.Appointment;
import covid.vaccine.appointment.Entities.HealthUnit;
import covid.vaccine.appointment.Entities.Patient;
import covid.vaccine.appointment.Entities.Vaccine;
import covid.vaccine.appointment.Filters.AppointmentFilter;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitária para construir Specifications dinâmicas para a entidade
 * Appointment.
 * Suporta filtros nos campos de Appointment e também nos campos da entidade
 * Patient associada.
 */
@Component
public class AppointmentSpecifications {

    public Specification<Appointment> createSpecification(AppointmentFilter filter) {
        return (root, query, criteriaBuilder) -> {

            // =================================================================
            // CORREÇÃO: FORÇAR O CARREGAMENTO DOS DADOS (FETCH)
            // =================================================================
            // Isso evita que o Paciente, Vacina ou Unidade venham nulos na busca
            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                root.fetch("patient", JoinType.LEFT);
                root.fetch("vaccine", JoinType.LEFT);
                root.fetch("healthUnit", JoinType.LEFT);
            }
            // =================================================================

            List<Predicate> predicates = new ArrayList<>();

            // 1. FILTROS BÁSICOS E DE DATAS
            if (filter.getAppointmentDate() != null) {
                predicates.add(criteriaBuilder.equal(root.get("appointmentDate"), filter.getAppointmentDate()));
            }
            if (filter.getStartDate() != null) {
                predicates
                        .add(criteriaBuilder.greaterThanOrEqualTo(root.get("appointmentDate"), filter.getStartDate()));
            }
            if (filter.getEndDate() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("appointmentDate"), filter.getEndDate()));
            }
            if (filter.getAppointmentTime() != null) {
                predicates.add(criteriaBuilder.equal(root.get("appointmentTime"), filter.getAppointmentTime()));
            }
            if (filter.getStatusDescription() != null && !filter.getStatusDescription().isEmpty()) {
                predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get("statusDescription")),
                        filter.getStatusDescription().toLowerCase()));
            }

            // 2. FILTROS COM JUNÇÃO (JOINS)
            if (filter.getVaccineId() != null) {
                Join<Appointment, Vaccine> vaccineJoin = root.join("vaccine", JoinType.INNER);
                predicates.add(criteriaBuilder.equal(vaccineJoin.get("id"), filter.getVaccineId()));
            }

            if (Boolean.TRUE.equals(filter.getOnlySingleDose())) {
                Join<Appointment, Vaccine> vaccineJoin = root.join("vaccine", JoinType.INNER);
                predicates.add(criteriaBuilder.equal(vaccineJoin.get("dosesRequired"), 1));
            }

            if (filter.getHealthUnitId() != null) {
                Join<Appointment, HealthUnit> unitJoin = root.join("healthUnit", JoinType.INNER);
                predicates.add(criteriaBuilder.equal(unitJoin.get("id"), filter.getHealthUnitId()));
            }

            // 3. FILTRO DE PACIENTE
            if (filter.getPatientFilter() != null) {
                Join<Appointment, Patient> patientJoin = root.join("patient", JoinType.INNER);

                if (filter.getPatientFilter().getId() != null) {
                    predicates.add(criteriaBuilder.equal(patientJoin.get("id"), filter.getPatientFilter().getId()));
                }
                if (filter.getPatientFilter().getName() != null && !filter.getPatientFilter().getName().isEmpty()) {
                    predicates.add(criteriaBuilder.like(criteriaBuilder.lower(patientJoin.get("name")),
                            "%" + filter.getPatientFilter().getName().toLowerCase() + "%"));
                }
            }

            // Ordenação
            query.orderBy(criteriaBuilder.desc(root.get("appointmentDate")),
                    criteriaBuilder.desc(root.get("appointmentTime")));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}