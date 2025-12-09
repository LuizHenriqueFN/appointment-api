package covid.vaccine.appointment.Api;

import covid.vaccine.appointment.DTOs.AppointmentDTO;
import covid.vaccine.appointment.DTOs.PatientDTO;
import covid.vaccine.appointment.Entities.Appointment;
import covid.vaccine.appointment.Entities.Patient;
import covid.vaccine.appointment.Mappers.AppointmentMapper;
import covid.vaccine.appointment.Mappers.PatientMapper;
import covid.vaccine.appointment.Repositories.AcademicReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final AcademicReportRepository reportRepository;
    private final AppointmentMapper appointmentMapper;
    private final PatientMapper patientMapper;

    // ==========================================
    // 1. RELATÓRIOS DE JOIN
    // ==========================================

    @GetMapping("/general-list")
    public ResponseEntity<List<AppointmentDTO>> getGeneralReport() {
        // Retorna DTO completo com vacina e unidade
        List<Appointment> list = reportRepository.findAllCompleteReport();
        return ResponseEntity.ok(appointmentMapper.toDTOList(list));
    }

    @GetMapping("/by-manufacturer/{manufacturer}")
    public ResponseEntity<List<AppointmentDTO>> getByManufacturer(@PathVariable String manufacturer) {
        return ResponseEntity.ok(appointmentMapper.toDTOList(
                reportRepository.findByVaccineManufacturer(manufacturer)));
    }
    // ADICIONAR NO ReportController:
    @GetMapping("/by-unit/{unitName}")
    public ResponseEntity<List<AppointmentDTO>> getByHealthUnit(@PathVariable String unitName) {
        return ResponseEntity.ok(appointmentMapper.toDTOList(
                reportRepository.findByHealthUnitName(unitName)));
    }

    // ==========================================
    // 2. RELATÓRIOS ESTATÍSTICOS (GROUP BY)
    // ==========================================

    @GetMapping("/stats/by-district")
    public ResponseEntity<List<Map<String, Object>>> getStatsByDistrict() {
        List<Object[]> data = reportRepository.countAppointmentsByDistrict();
        return ResponseEntity.ok(formatChartData(data, "district", "count"));
    }

    @GetMapping("/stats/by-vaccine")
    public ResponseEntity<List<Map<String, Object>>> getStatsByVaccine() {
        List<Object[]> data = reportRepository.countAppointmentsByVaccine();
        return ResponseEntity.ok(formatChartData(data, "vaccine", "total_applications"));
    }

    @GetMapping("/stats/busy-units")
    public ResponseEntity<List<Map<String, Object>>> getBusyUnits() {
        List<Object[]> data = reportRepository.findBusyUnits();
        return ResponseEntity.ok(formatChartData(data, "unit_name", "total_appointments"));
    }

    // ==========================================
    // 3. RELATÓRIOS DE DATA
    // ==========================================

    @GetMapping("/dates/current-month")
    public ResponseEntity<List<AppointmentDTO>> getCurrentMonth() {
        return ResponseEntity.ok(appointmentMapper.toDTOList(
                reportRepository.findCurrentMonthAppointments()));
    }

    @GetMapping("/dates/future")
    public ResponseEntity<List<AppointmentDTO>> getFutureAppointments() {
        return ResponseEntity.ok(appointmentMapper.toDTOList(
                reportRepository.findFutureAppointments()));
    }

    @GetMapping("/dates/recent-creations")
    public ResponseEntity<List<AppointmentDTO>> getRecentCreations() {
        return ResponseEntity.ok(appointmentMapper.toDTOList(
                reportRepository.findRecentCreations()));
    }

    // DEBUG: Endpoint para verificar se a entidade tem creationDate
    @GetMapping("/debug/recent-creations-raw")
    public ResponseEntity<List<Appointment>> getRecentCreationsRaw() {
        return ResponseEntity.ok(reportRepository.findRecentCreations());
    }


    // ==========================================
    // 4. RELATÓRIOS DE SUBQUERIES
    // ==========================================

    @GetMapping("/analysis/patients-without-appointment")
    public ResponseEntity<List<PatientDTO>> getPatientsIdle() {
        List<Patient> patients = reportRepository.findPatientsWithoutAppointments();
        return ResponseEntity.ok(patientMapper.toDTOList(patients));
    }

    @GetMapping("/analysis/single-dose")
    public ResponseEntity<List<AppointmentDTO>> getSingleDose() {
        return ResponseEntity.ok(appointmentMapper.toDTOList(
                reportRepository.findSingleDoseAppointments()));
    }

    @GetMapping("/analysis/empty-units")
    public ResponseEntity<List<String>> getEmptyUnits() {
        return ResponseEntity.ok(reportRepository.findEmptyUnits());
    }

    /**
     * Auxiliar para formatar Object[] (do Group By) em JSON amigável:
     * Ex: [{"district": "Centro", "count": 10}, ...]
     */
    private List<Map<String, Object>> formatChartData(List<Object[]> rawData, String keyLabel, String valueLabel) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] row : rawData) {
            Map<String, Object> map = new HashMap<>();
            map.put(keyLabel, row[0]);
            map.put(valueLabel, row[1]);
            result.add(map);
        }
        return result;
    }
}