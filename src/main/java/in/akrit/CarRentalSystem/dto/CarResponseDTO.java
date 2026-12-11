package in.akrit.CarRentalSystem.dto;


import lombok.Data;

@Data
public class CarResponseDTO {
    private Long id;
    private String brand;
    private String model;
    private double perDayPrice;
}
