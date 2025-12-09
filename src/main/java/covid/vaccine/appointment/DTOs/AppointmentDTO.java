package covid.vaccine.appointment.DTOs;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class AppointmentDTO {

    private Integer id;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String statusDescription;
    private LocalDateTime creationDate;

    private Integer patientId;
    private String patientName;

    private VaccineDTO vaccine;
    private HealthUnitDTO healthUnit;
}