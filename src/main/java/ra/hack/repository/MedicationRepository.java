package ra.hack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.hack.model.entity.Medication;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
}
