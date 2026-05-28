package ra.hack.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.hack.model.dto.request.MedicationDTO;
import ra.hack.model.entity.Medication;
import ra.hack.model.entity.Status;
import ra.hack.repository.MedicationRepository;
import ra.hack.service.MedicationService;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor

public class MedicationServiceImpl implements MedicationService {
    private final MedicationRepository medicationRepository;
    @Override
    public List<Medication> getMedications() {
        return medicationRepository.findAll();
    }

    @Override
    public Medication insertMedication(MedicationDTO medicationDTO) {
        Medication medication = Medication.builder()
                .name(medicationDTO.getName())
                .manufacturer(medicationDTO.getManufacturer())
                .price(medicationDTO.getPrice())
                .status(medicationDTO.getStatus())
                .build();
        return medicationRepository.save(medication);
    }

    @Override
    public Medication updateAllMedication(Long medicationId, MedicationDTO medicationDTO) {
        medicationRepository.findById(medicationId).orElseThrow(() -> new NoSuchElementException("Khong tim thay thuoc co id: "+ medicationId));
        Medication medication = Medication.builder()
                .name(medicationDTO.getName())
                .manufacturer(medicationDTO.getManufacturer())
                .price(medicationDTO.getPrice())
                .status(medicationDTO.getStatus())
                .build();
        medication.setId(medicationId);
        return medicationRepository.save(medication);

    }

    @Override
    public Medication updatePartialMedication(Long medicationId, Map<String, Object> updates) {
        Medication existingMedication = medicationRepository.findById(medicationId).orElseThrow(() -> new NoSuchElementException("Khong tim thay thuoc co id "+ medicationId));
        if (updates.containsKey("name")){
            String name = updates.get("name").toString().trim();
            if (name.isEmpty()){
                throw new IllegalArgumentException("Ten thuoc khong duoc de trong");
            }

            existingMedication.setName(name);
        }
        if (updates.containsKey("manufacturer")){
            String manufacturer = updates.get("manufacturer").toString().trim();
            if (manufacturer.isEmpty()){
                throw  new IllegalArgumentException("Ten nha san xuat khong duoc de trong");
            }
            existingMedication.setManufacturer(manufacturer);
        }
        if (updates.containsKey("price")){
            Double price = Double.valueOf(updates.get("price").toString());
            if (price < 0){
                throw new IllegalArgumentException("Gia thuoc phai lon hon 0");
            }
            existingMedication.setPrice(price);
        }
        if (updates.containsKey("status")){
            existingMedication.setStatus(Status.valueOf(updates.get("status").toString()));
        }

        return medicationRepository.save(existingMedication);

    }

    @Override
    public Boolean deleteMedicationById(Long medicationId) {
        medicationRepository.findById(medicationId).orElseThrow(() -> new NoSuchElementException("Khong tim thay thuoc co id "+ medicationId));
        medicationRepository.deleteById(medicationId);
        return true;
    }
}
