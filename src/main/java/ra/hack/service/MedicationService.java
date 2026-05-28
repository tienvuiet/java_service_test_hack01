package ra.hack.service;

import ra.hack.model.dto.request.MedicationDTO;
import ra.hack.model.entity.Medication;

import java.util.List;
import java.util.Map;

public interface MedicationService {
    List<Medication> getMedications();
    Medication insertMedication(MedicationDTO medicationDTO);
    Medication updateAllMedication(Long medicationId, MedicationDTO medicationDTO);
    Medication updatePartialMedication(Long medicationId, Map<String, Object> updates);
    Boolean deleteMedicationById(Long medicationId);
}
