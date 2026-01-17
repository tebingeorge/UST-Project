package com.simplemovie.service;

import com.simplemovie.entity.Booking;
import com.simplemovie.entity.Show_details;
import com.simplemovie.repository.BookingRepository;
import com.simplemovie.repository.ShowRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;
    private final ShowRepository showRepo;

    public BookingService(BookingRepository bookingRepo, ShowRepository showRepo) {
        this.bookingRepo = bookingRepo;
        this.showRepo = showRepo;
    }

    public Booking bookTicket(Booking booking) {
    	Show_details show = showRepo.findById(booking.getShow().getShowId()).orElseThrow();

        if (booking.getSeatsBooked() > show.getAvailableSeats()) {
            throw new RuntimeException("Not enough seats available");
        }

        show.setAvailableSeats(show.getAvailableSeats() - booking.getSeatsBooked());
        showRepo.save(show);

        booking.setBookingDate(LocalDate.now());
        return bookingRepo.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow();
        Show_details show = booking.getShow();

        show.setAvailableSeats(show.getAvailableSeats() + booking.getSeatsBooked());
        showRepo.save(show);

        bookingRepo.deleteById(bookingId);
    }
}
