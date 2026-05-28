package ra.hack.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ra.hack.model.dto.request.MedicationDTO;
import ra.hack.model.dto.response.ApiDataResponse;
import ra.hack.model.entity.Medication;
import ra.hack.service.MedicationService;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/v1/medication")
@RequiredArgsConstructor
public class MedicationControlller {
    private final MedicationService medicationService;
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Medication>>> getMedications(){
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Lay danh sach medication thanh cong",
                        medicationService.getMedications(),
                        null,
                        HttpStatus.OK
                ), HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Medication>> insertMedication(
            @Valid @RequestBody MedicationDTO medicationDTO
            ){
            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            true,
                            "them medication thanh cong",
                            medicationService.insertMedication(medicationDTO),
                            null,
                            HttpStatus.CREATED
                    ), HttpStatus.CREATED
            );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Medication>> updateAllMedication(
            @PathVariable Long id,
            @Valid @RequestBody MedicationDTO medicationDTO
    ){
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Cap nhat toan bo medication thanh cong",
                        medicationService.updateAllMedication(id, medicationDTO),
                        null,
                        HttpStatus.OK
                ), HttpStatus.OK
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Medication>> updatePartialMedication(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
            ){
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "cap nhat mot phan medication thanh cong",
                        medicationService.updatePartialMedication(id, updates),
                        null,
                        HttpStatus.OK
                ), HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Boolean>> deleteMedicationById(
            @PathVariable Long id
    ){
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Xoa medication thanh cong",
                        medicationService.deleteMedicationById(id),
                        null,
                        HttpStatus.OK
                ), HttpStatus.OK
        );
    }

}
