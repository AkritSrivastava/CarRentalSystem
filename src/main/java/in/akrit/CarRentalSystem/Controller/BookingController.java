package in.akrit.CarRentalSystem.Controller;

import in.akrit.CarRentalSystem.Service.BookingService;
import in.akrit.CarRentalSystem.dto.BookingRequestDTO;
import in.akrit.CarRentalSystem.dto.BookingResponseDTO;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponseDTO createBooking(
            @Valid @RequestBody BookingRequestDTO dto) {

        return bookingService.createBooking(dto);
    }

    @GetMapping
    public List<BookingResponseDTO> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingResponseDTO getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }


    @PutMapping("/{id}/cancel")
    public BookingResponseDTO cancelBooking(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }


    @PutMapping("/{id}/complete")
    public ResponseEntity<BookingResponseDTO> completeBooking(
            @PathVariable Long id) {

        BookingResponseDTO response = bookingService.completeBooking(id);

        return ResponseEntity.ok(response);
    }





}