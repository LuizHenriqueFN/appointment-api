package covid.vaccine.appointment.Filters;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Filtro para pesquisa de Agendamentos.
 * Permite filtrar por dados do agendamento e também aninhar um filtro de
 * paciente.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentFilter {

    private Integer id;

    // Filtros de Data (Atende: "3 consultas com funções de datas")
    private LocalDate appointmentDate; // Data exata
    private LocalDate startDate; // Início do período
    private LocalDate endDate; // Fim do período

    private LocalTime appointmentTime;
    private String statusDescription;

    // Filtros de Relacionamento (Atende: "3 consultas com junção")
    private Integer vaccineId; // Filtra por Fabricante/Vacina
    private Integer healthUnitId; // Filtra por Unidade de Saúde

    // Filtros Especiais (Atende: "Consultas aninhadas" ou lógicas complexas)
    private Boolean onlySingleDose; // Ex: Trazer apenas vacinas de dose única

    private PatientFilter patientFilter;
}