package covid.vaccine.appointment.Repositories;

import covid.vaccine.appointment.Entities.Appointment;
import covid.vaccine.appointment.Entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AcademicReportRepository extends JpaRepository<Appointment, Integer> {

    // ==========================================
    // 1. CONSULTAS COM JUNÇÃO (JOIN)
    // ==========================================

    // Consulta 1: Listagem Geral Completa
    @Query("SELECT a FROM Appointment a JOIN FETCH a.patient JOIN FETCH a.vaccine JOIN FETCH a.healthUnit ORDER BY a.appointmentDate")
    List<Appointment> findAllCompleteReport();

    // Consulta 2: Agendamentos por Fabricante (ex: Pfizer)
    @Query("SELECT a FROM Appointment a JOIN a.vaccine v WHERE v.manufacturer LIKE %:manufacturer% ORDER BY a.appointmentDate")
    List<Appointment> findByVaccineManufacturer(String manufacturer);

    // Consulta 3: Agendamentos de uma Unidade Específica
    @Query("SELECT a FROM Appointment a JOIN a.healthUnit u WHERE u.name LIKE %:unitName% ORDER BY a.appointmentDate")
    List<Appointment> findByHealthUnitName(String unitName);

    // ==========================================
    // 2. GROUP BY / AGREGADAS / HAVING
    // ==========================================

    // Consulta 4: Total de agendamentos por Bairro (DTO projection required or
    // return Object[])
    @Query("SELECT u.district, COUNT(a) FROM Appointment a JOIN a.healthUnit u GROUP BY u.district")
    List<Object[]> countAppointmentsByDistrict();

    // Consulta 5: Vacinas mais utilizadas
    @Query("SELECT v.name, COUNT(a) FROM Appointment a JOIN a.vaccine v GROUP BY v.name")
    List<Object[]> countAppointmentsByVaccine();

    // Consulta 6 (HAVING): Unidades com mais de 2 agendamentos (para teste, num
    // real seria 50)
    @Query("SELECT u.name, COUNT(a) as total FROM Appointment a JOIN a.healthUnit u GROUP BY u.name HAVING COUNT(a) >= 2")
    List<Object[]> findBusyUnits();

    // ==========================================
    // 3. FUNÇÕES DE DATAS
    // ==========================================

    // Consulta 7: Agendamentos do Mês Atual
    @Query("SELECT a FROM Appointment a WHERE MONTH(a.appointmentDate) = MONTH(CURRENT_DATE) AND YEAR(a.appointmentDate) = YEAR(CURRENT_DATE) ORDER BY a.appointmentDate")
    List<Appointment> findCurrentMonthAppointments();

    // Consulta 8: Pacientes que agendaram para daqui a mais de 30 dias
    // (Antecedência)
    // Nota: Usando SQL nativo porque HQL não suporta aritmética de datas com inteiros
    @Query(nativeQuery = true, value = "SELECT * FROM appointment WHERE appointment_date > DATE_ADD(CURDATE(), INTERVAL 30 DAY) ORDER BY appointment_date")
    List<Appointment> findFutureAppointments();

    // Consulta 9: Agendamentos criados nos últimos 7 dias
    @Query(nativeQuery = true, value = "SELECT * FROM appointment WHERE creation_date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) ORDER BY creation_date")
    List<Appointment> findRecentCreations();

    // ==========================================
    // 4. CONSULTAS ANINHADAS (SUBQUERIES)
    // ==========================================

    // Consulta 10: Pacientes SEM agendamentos (NOT IN)
    @Query("SELECT p FROM Patient p WHERE p.id NOT IN (SELECT a.patient.id FROM Appointment a)")
    List<Patient> findPatientsWithoutAppointments();

    // Consulta 11: Agendamentos de Vacinas de Dose Única
    @Query("SELECT a FROM Appointment a WHERE a.vaccine.id IN (SELECT v.id FROM Vaccine v WHERE v.dosesRequired = 1)")
    List<Appointment> findSingleDoseAppointments();

    // Consulta 12: Unidades que NUNCA tiveram agendamento
    // (Precisa retornar Unidade, criar repository de Unidade ou usar Object)
    // Exemplo conceitual retornando Object
    @Query("SELECT u.name FROM HealthUnit u WHERE u.id NOT IN (SELECT a.healthUnit.id FROM Appointment a)")
    List<String> findEmptyUnits();
}