package covid.vaccine.appointment.DTOs;

import lombok.Data;

@Data
public class VaccineDTO {
    private Integer id;
    private String name;
    private String manufacturer;
}