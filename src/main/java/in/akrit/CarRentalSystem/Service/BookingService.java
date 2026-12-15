package in.akrit.CarRentalSystem.Service;

import in.akrit.CarRentalSystem.Repository.BookingRepository;
import in.akrit.CarRentalSystem.Repository.CarRepository;
import in.akrit.CarRentalSystem.Repository.CustomerRepository;
import in.akrit.CarRentalSystem.dto.BookingRequestDTO;
import in.akrit.CarRentalSystem.dto.BookingResponseDTO;
import in.akrit.CarRentalSystem.entity.Booking;
import in.akrit.CarRentalSystem.entity.Car;
import in.akrit.CarRentalSystem.entity.Customer;
import in.akrit.CarRentalSystem.exception.BookingNotFoundException;
import in.akrit.CarRentalSystem.exception.CarNotFoundException;
import in.akrit.CarRentalSystem.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final CarRepository carRepository;

    public BookingService(BookingRepository bookingRepository,
                          CustomerRepository customerRepository,
                          CarRepository carRepository){
        this.bookingRepository=bookingRepository;
        this.customerRepository=customerRepository;
        this.carRepository=carRepository;
    }
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {


        // Step 1: Validate pickup date and time
        LocalDateTime pickupDateTime = dto.getPickupDateTime();

        if (pickupDateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Pickup date and time cannot be in the past"
            );
        }

        // Step 2: Validate rental duration
        if (dto.getRentalDays() == null || dto.getRentalDays() <= 0) {
            throw new IllegalArgumentException(
                    "Rental days must be positive"
            );
        }

        // Step 3: Calculate return date and time
        LocalDateTime returnDateTime =
                pickupDateTime.plusDays(dto.getRentalDays());

        // Step 2: Find customer
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with ID: " + dto.getCustomerId()
                ));

        // Step 3: Find car
        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new CarNotFoundException(
                        "Car not found with ID: " + dto.getCarId()
                ));


// Check whether customer already has an active booking
        boolean customerAlreadyBooked =
                bookingRepository.existsByCustomerIdAndStatus(
                        customer.getId(),
                        "BOOKED"
                );

        if (customerAlreadyBooked) {
            throw new IllegalArgumentException(
                    "Customer already has an active booking"
            );
        }

        //check availibility
        // Step 4: Check car availability with 2-hour buffer

        LocalDateTime newBookingEndWithBuffer =
                returnDateTime.plusHours(2);

        LocalDateTime newBookingStartWithBuffer =
                pickupDateTime.minusHours(2);

        boolean carUnavailable =
                bookingRepository.existsByCarIdAndStatusInAndPickupDateTimeLessThanAndReturnDateTimeGreaterThan(
                        dto.getCarId(),
                        List.of("BOOKED", "COMPLETED"),
                        newBookingEndWithBuffer,
                        newBookingStartWithBuffer
                );

        if (carUnavailable) {
            throw new IllegalArgumentException(
                    "Car is not available for the selected dates and time"
            );
        }

        // Step 5: Calculate total amount
        BigDecimal totalAmount = BigDecimal.valueOf(car.getPerDayPrice())
                .multiply(BigDecimal.valueOf(dto.getRentalDays()));


        // Step 6: Create Booking object
        Booking booking = new Booking();

        booking.setCustomer(customer);
        booking.setCar(car);
        booking.setPickupDateTime(pickupDateTime);
        booking.setReturnDateTime(returnDateTime);
        booking.setTotalAmount(totalAmount);
        booking.setStatus("BOOKED");

        // Step 7: Save booking
        Booking savedBooking = bookingRepository.save(booking);

        // Step 8: Convert Booking entity into Response DTO


        return mapToResponseDTO(savedBooking);




    }

    public List<BookingResponseDTO> getAllBookings() {

        List<Booking> bookings = bookingRepository.findAll();

        List<BookingResponseDTO> responseList = new ArrayList<>();

        for (int i = 0; i < bookings.size(); i++) {

            Booking booking = bookings.get(i);
            responseList.add(mapToResponseDTO(booking));
        }

        return responseList;
    }

    public BookingResponseDTO getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(
                        "Booking not found with ID: " + id
                ));

        return mapToResponseDTO(booking);
    }

    public BookingResponseDTO cancelBooking(Long id) {

        // Step 1: Find booking
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(
                        "Booking not found with ID: " + id
                ));

        // Step 2: Check current status
        if (!booking.getStatus().equals("BOOKED")) {
            throw new IllegalArgumentException(
                    "Only active bookings can be cancelled"
            );
        }

        // Step 3: Update status
        booking.setStatus("CANCELLED");

        // Step 4: Save updated booking
        Booking updatedBooking = bookingRepository.save(booking);

        // Step 5: Map entity to DTO
        return mapToResponseDTO(updatedBooking);
    }


    public BookingResponseDTO completeBooking(Long id) {

        // Step 1: Find booking
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(
                        "Booking not found with ID: " + id
                ));

        // Step 2: Check booking status
        if (!booking.getStatus().equals("BOOKED")) {
            throw new IllegalArgumentException(
                    "Only active bookings can be completed"
            );
        }

        // Step 3: Update booking status
        booking.setStatus("COMPLETED");

        // Step 4: Save updated booking
        Booking updatedBooking = bookingRepository.save(booking);

        // Step 5: Convert Entity into DTO
        return mapToResponseDTO(updatedBooking);
    }

    private BookingResponseDTO mapToResponseDTO(Booking booking) {

        BookingResponseDTO response = new BookingResponseDTO();

        response.setId(booking.getId());

        response.setCustomerId(booking.getCustomer().getId());
        response.setCustomerName(booking.getCustomer().getName());

        response.setCarId(booking.getCar().getId());
        response.setCarBrand(booking.getCar().getBrand());
        response.setCarModel(booking.getCar().getModel());

        response.setPickupDateTime(booking.getPickupDateTime());
        response.setReturnDateTime(booking.getReturnDateTime());

        response.setRentalDays((int) ChronoUnit.DAYS.between(
                booking.getPickupDateTime(),
                booking.getReturnDateTime()
        ));

        response.setTotalAmount(booking.getTotalAmount());
        response.setStatus(booking.getStatus());

        return response;
    }






}
