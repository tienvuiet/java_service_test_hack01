package ra.hack.model.dto.request;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.hack.model.entity.Status;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MedicationDTO {
    @NotBlank(message = "Ten thuoc khong duoc de trong")
    private String name;
    @NotBlank(message = "Ten nha san xuat khong duoc de trong")
    private String manufacturer;
    @NotNull(message = "Gia thuoc khong duoc de trong")
    @DecimalMin(value = "0.0", inclusive = false, message = "Gia thuoc phai lon hon 0")
    private Double price;
    @NotNull(message = "Trang thai thuoc khong duoc de trong")
    private Status status;

}
