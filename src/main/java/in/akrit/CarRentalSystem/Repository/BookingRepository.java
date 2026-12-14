package in.akrit.CarRentalSystem.Repository;

import in.akrit.CarRentalSystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByCarIdAndStatusAndPickupDateLessThanAndReturnDateGreaterThan(
            Long carId,
            String status,
            LocalDate returnDate,
            LocalDate pickupDate
    );
    boolean existsByCustomerIdAndStatus(
            Long customerId,
            String status
    );
}
