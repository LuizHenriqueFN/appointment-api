package covid.vaccine.appointment.Api;

import covid.vaccine.appointment.Entities.Vaccine;
import covid.vaccine.appointment.Repositories.VaccineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vaccines")
@RequiredArgsConstructor
public class VaccineController {

    private final VaccineRepository vaccineRepository;

    @GetMapping
    public ResponseEntity<List<Vaccine>> listAll() {
        return ResponseEntity.ok(vaccineRepository.findAll());
    }
}