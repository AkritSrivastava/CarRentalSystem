
package in.akrit.CarRentalSystem.Repository;

import in.akrit.CarRentalSystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByCarIdAndStatusInAndPickupDateTimeLessThanAndReturnDateTimeGreaterThan(
            Long carId,
            java.util.List<String> statuses,
            LocalDateTime newBookingEnd,
            LocalDateTime newBookingStart
    );

    boolean existsByCustomerIdAndStatus(
            Long customerId,
            String status
    );
}
