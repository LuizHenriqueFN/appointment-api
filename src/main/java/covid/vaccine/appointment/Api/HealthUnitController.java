package covid.vaccine.appointment.Api;

import covid.vaccine.appointment.Entities.HealthUnit;
import covid.vaccine.appointment.Repositories.HealthUnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/health-units")
@RequiredArgsConstructor
public class HealthUnitController {

    private final HealthUnitRepository healthUnitRepository;

    @GetMapping
    public ResponseEntity<List<HealthUnit>> listAll() {
        return ResponseEntity.ok(healthUnitRepository.findAll());
    }
}