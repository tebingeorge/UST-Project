package com.simplemovie.controller;

import com.simplemovie.entity.Booking;
import com.simplemovie.service.BookingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping("/createBooking")
    public Booking bookTicket(@RequestBody Booking booking) {
        return service.bookTicket(booking);
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return service.getAllBookings();
    }

    @DeleteMapping("deleteBooking/{id}")
    public String cancelBooking(@PathVariable Long id) {
        service.cancelBooking(id);
        return "Booking cancelled successfully";
    }
}
