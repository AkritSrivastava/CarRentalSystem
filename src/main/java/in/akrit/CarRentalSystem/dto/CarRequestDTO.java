package in.akrit.CarRentalSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CarRequestDTO {
    @NotBlank(message = "Brand name must required")
    private String brand;

    @NotBlank(message = "Model name must required")
    private String model;

    @Positive(message = "Price must be greater than 0")
    private double perDayPrice;
}
