package com.simplemovie.service;

import com.simplemovie.entity.Booking;
import com.simplemovie.entity.Show_details;
import com.simplemovie.repository.BookingRepository;
import com.simplemovie.repository.ShowRepository;
import org.springframework.stereotype.Service;
import com.simplemovie.exception.BookingNotFoundException;
import org.springframework.transaction.annotation.Transactional;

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

        // 1️⃣ Fetch FULL show from DB
        Show_details show = showRepo.findById(
                booking.getShow().getShowId()
        ).orElseThrow(() -> new RuntimeException("Show not found"));

        // 2️⃣ Validate seats
        if (booking.getSeatsBooked() > show.getAvailableSeats()) {
            throw new RuntimeException("Not enough seats available");
        }

        // 3️⃣ Reduce available seats
        show.setAvailableSeats(
                show.getAvailableSeats() - booking.getSeatsBooked()
        );
        showRepo.save(show);

        // 4️⃣ 🔥 CRITICAL FIX: attach managed Show to Booking
        booking.setShow(show);

        // 5️⃣ Set booking date
        booking.setBookingDate(LocalDate.now());

        // 6️⃣ Save booking
        return bookingRepo.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

   

    @Transactional
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() ->
                        new BookingNotFoundException("Booking not found with id: " + bookingId)
                );

        Show_details show = booking.getShow();

        // restore seats
        show.setAvailableSeats(
                show.getAvailableSeats() + booking.getSeatsBooked()
        );

        showRepo.save(show);
        bookingRepo.delete(booking);
    }
}
