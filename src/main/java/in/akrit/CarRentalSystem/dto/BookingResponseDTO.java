package in.akrit.CarRentalSystem.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class BookingResponseDTO {
    private Long id;

    private Long customerId;
    private String customerName;

    private Long carId;
    private String carBrand;
    private String carModel;

    private LocalDateTime pickupDateTime;
    private LocalDateTime returnDateTime;

    private Integer rentalDays;

    private BigDecimal totalAmount;

    private String status;
}
