package covid.vaccine.appointment.Repositories;

import covid.vaccine.appointment.Entities.HealthUnit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Repositório para gerenciar as operações de banco de dados para a entidade
 * Patient.
 * Fornece métodos CRUD básicos através do JpaRepository e consultas complexas
 * via JpaSpecificationExecutor.
 */
@Repository
public interface HealthUnitRepository extends JpaRepository<HealthUnit, Integer>, JpaSpecificationExecutor<HealthUnit> {
}