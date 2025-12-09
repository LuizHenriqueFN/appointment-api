package covid.vaccine.appointment.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import covid.vaccine.appointment.DTOs.AppointmentDTO;
import covid.vaccine.appointment.DTOs.HealthUnitDTO;
import covid.vaccine.appointment.DTOs.VaccineDTO;
import covid.vaccine.appointment.Entities.Appointment;
import covid.vaccine.appointment.Entities.HealthUnit;
import covid.vaccine.appointment.Entities.Vaccine;

import java.util.List;

/**
 * Mapper para conversão entre a entidade Appointment e seus DTOs.
 * Utiliza MapStruct para gerar a implementação em tempo de compilação.
 */
@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    VaccineDTO toVaccineDTO(Vaccine vaccine);

    HealthUnitDTO toHealthUnitDTO(HealthUnit healthUnit);

    /**
     * Converte uma entidade Appointment para um AppointmentDTO.
     *
     * @param appointment A entidade a ser convertida.
     * @return O DTO correspondente.
     */
    @Mapping(target = "id", source = "id")
    @Mapping(target = "appointmentDate", source = "appointmentDate")
    @Mapping(target = "appointmentTime", source = "appointmentTime")
    @Mapping(target = "statusDescription", source = "statusDescription")
    @Mapping(target = "creationDate", source = "creationDate")
    @Mapping(target = "patientId", source = "patient.id")
    @Mapping(target = "patientName", source = "patient.name")
    @Mapping(target = "vaccine", source = "vaccine")
    @Mapping(target = "healthUnit", source = "healthUnit")
    AppointmentDTO toDTO(Appointment appointment);

    /**
     * Converte uma lista de entidades Appointment para uma lista de
     * AppointmentDTOs.
     *
     * @param appointments A lista de entidades.
     * @return A lista de DTOs.
     */
    List<AppointmentDTO> toDTOList(List<Appointment> appointments);
}