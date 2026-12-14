package in.akrit.CarRentalSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CarUpdateDTO {
    @Pattern(regexp = ".*\\S.*", message = "Brand cannot be blank")
    private String brand;
    @Pattern(regexp = ".*\\S.*", message = "Brand cannot be blank")
    private String model;
    @Positive(message = "Fill price")
    private Double perDayPrice;
}
