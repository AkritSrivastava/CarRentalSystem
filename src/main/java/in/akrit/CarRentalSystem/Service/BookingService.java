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
import in.akrit.CarRentalSystem.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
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

        // Step 1: Validate booking dates
        if (dto.getPickupDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Pickup date cannot be in the past"
            );
        }

        // Check 2: Return date must be after pickup date
        if (!dto.getReturnDate().isAfter(dto.getPickupDate())) {
            throw new IllegalArgumentException(
                    "Return date must be after pickup date"
            );
        }

        // Step 2: Find customer
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with ID: " + dto.getCustomerId()
                ));

        // Step 3: Find car
        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new RuntimeException(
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
        boolean alreadyBooked =
                bookingRepository
                        .existsByCarIdAndStatusAndPickupDateLessThanAndReturnDateGreaterThan(
                                car.getId(),
                                "BOOKED",
                                dto.getReturnDate(),
                                dto.getPickupDate()
                        );

        if (alreadyBooked) {
            throw new IllegalArgumentException(
                    "Car is already booked for these dates"
            );
        }
        //step 4
        long rentalDays = ChronoUnit.DAYS.between(
                dto.getPickupDate(),
                dto.getReturnDate()
        );

        // Step 5: Calculate total amount
        BigDecimal totalAmount = BigDecimal.valueOf(car.getPerDayPrice())
                .multiply(BigDecimal.valueOf(rentalDays));


        // Step 6: Create Booking object
        Booking booking = new Booking();

        booking.setCustomer(customer);
        booking.setCar(car);
        booking.setPickupDate(dto.getPickupDate());
        booking.setReturnDate(dto.getReturnDate());
        booking.setTotalAmount(totalAmount);
        booking.setStatus("BOOKED");

        // Step 7: Save booking
        Booking savedBooking = bookingRepository.save(booking);

        // Step 8: Convert Booking entity into Response DTO
        BookingResponseDTO response = new BookingResponseDTO();

        response.setId(savedBooking.getId());

        response.setCustomerId(savedBooking.getCustomer().getId());
        response.setCustomerName(savedBooking.getCustomer().getName());

        response.setCarId(savedBooking.getCar().getId());
        response.setCarBrand(savedBooking.getCar().getBrand());
        response.setCarModel(savedBooking.getCar().getModel());

        response.setPickupDate(savedBooking.getPickupDate());
        response.setReturnDate(savedBooking.getReturnDate());

        response.setTotalAmount(savedBooking.getTotalAmount());
        response.setStatus(savedBooking.getStatus());

        return response;


    }

    public List<BookingResponseDTO> getAllBookings() {

        List<Booking> bookings = bookingRepository.findAll();

        List<BookingResponseDTO> responseList = new ArrayList<>();

        for (int i = 0; i < bookings.size(); i++) {

            Booking booking = bookings.get(i);

            BookingResponseDTO response = new BookingResponseDTO();

            response.setId(booking.getId());

            response.setCustomerId(booking.getCustomer().getId());
            response.setCustomerName(booking.getCustomer().getName());

            response.setCarId(booking.getCar().getId());
            response.setCarBrand(booking.getCar().getBrand());
            response.setCarModel(booking.getCar().getModel());

            response.setPickupDate(booking.getPickupDate());
            response.setReturnDate(booking.getReturnDate());

            response.setTotalAmount(booking.getTotalAmount());
            response.setStatus(booking.getStatus());

            responseList.add(response);
        }

        return responseList;
    }

    public BookingResponseDTO getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(
                        "Booking not found with ID: " + id
                ));

        BookingResponseDTO response = new BookingResponseDTO();

        response.setId(booking.getId());

        response.setCustomerId(booking.getCustomer().getId());
        response.setCustomerName(booking.getCustomer().getName());

        response.setCarId(booking.getCar().getId());
        response.setCarBrand(booking.getCar().getBrand());
        response.setCarModel(booking.getCar().getModel());

        response.setPickupDate(booking.getPickupDate());
        response.setReturnDate(booking.getReturnDate());

        response.setTotalAmount(booking.getTotalAmount());
        response.setStatus(booking.getStatus());

        return response;
    }

    public BookingResponseDTO cancelBooking(Long id) {

        // Step 1: Find booking
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(
                        "Booking not found with ID: " + id
                ));

        // Step 2: Check current status
        if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalArgumentException(
                    "Booking is already cancelled"
            );
        }

        // Step 3: Update status
        booking.setStatus("CANCELLED");

        // Step 4: Save updated booking
        Booking updatedBooking = bookingRepository.save(booking);

        // Step 5: Map entity to DTO
        BookingResponseDTO response = new BookingResponseDTO();

        response.setId(updatedBooking.getId());

        response.setCustomerId(updatedBooking.getCustomer().getId());
        response.setCustomerName(updatedBooking.getCustomer().getName());

        response.setCarId(updatedBooking.getCar().getId());
        response.setCarBrand(updatedBooking.getCar().getBrand());
        response.setCarModel(updatedBooking.getCar().getModel());

        response.setPickupDate(updatedBooking.getPickupDate());
        response.setReturnDate(updatedBooking.getReturnDate());

        response.setTotalAmount(updatedBooking.getTotalAmount());
        response.setStatus(updatedBooking.getStatus());

        return response;
    }






}
