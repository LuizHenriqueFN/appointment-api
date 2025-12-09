package covid.vaccine.appointment.Entities;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class HealthUnit extends EntityId<Integer> {
    private String name;
    private String district;
}
