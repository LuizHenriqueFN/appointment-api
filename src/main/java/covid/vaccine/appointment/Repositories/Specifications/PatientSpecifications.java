package covid.vaccine.appointment.Repositories.Specifications;

import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import covid.vaccine.appointment.Entities.Appointment;
import covid.vaccine.appointment.Entities.Patient;
import covid.vaccine.appointment.Filters.PatientFilter;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitária para construir Specifications dinâmicas para a entidade
 * Patient.
 * Permite a criação de consultas baseadas em múltiplos critérios de filtro de
 * forma segura e moderna.
 */
@Component
public class PatientSpecifications {

    public Specification<Patient> createSpecification(PatientFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filtros existentes (nome, data nascimento)...
            if (filter.getName() != null && !filter.getName().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")),
                        "%" + filter.getName().toLowerCase() + "%"));
            }

            // ===========================================
            // FILTRO SUBQUERY: Pacientes SEM Agendamento (NOT EXISTS / NOT IN)
            // ===========================================
            if (Boolean.TRUE.equals(filter.getOnlyWithoutAppointments())) {
                // Cria subquery: SELECT a.patient.id FROM Appointment a
                Subquery<Integer> subquery = query.subquery(Integer.class);
                Root<Appointment> subRoot = subquery.from(Appointment.class);
                subquery.select(subRoot.get("patient").get("id"));

                // Aplica: Patient.id NOT IN (Subquery)
                predicates.add(criteriaBuilder.not(root.get("id").in(subquery)));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}