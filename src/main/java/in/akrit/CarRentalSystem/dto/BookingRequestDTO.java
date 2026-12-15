package in.akrit.CarRentalSystem.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class BookingRequestDTO {
    @NotNull(message = "Customer ID is required")
    @Positive(message = "Customer ID must be positive")
    private Long customerId;

    @NotNull(message = "Car ID is required")
    @Positive(message = "Car ID must be positive")
    private Long carId;

    @NotNull(message = "Pickup date is required")
    private LocalDateTime pickupDateTime;

    @NotNull(message = "Rental duration is required")
    @Positive(message = "Rental days must be positive")
    private Integer rentalDays;
}
