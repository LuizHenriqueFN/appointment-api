package covid.vaccine.appointment.Entities;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Vaccine extends EntityId<Integer> {
    private String name;
    private String manufacturer;
    private Integer dosesRequired;
}
