
package com.hotel.management.controller

import com.hotel.management.dto.BookingDTO
import com.hotel.management.model.Booking
import com.hotel.management.service.BookingService
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.web.bind.annotation.*
import java.time.LocalDate

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = ["http://localhost:3000"])
class BookingController(private val bookingService: BookingService) {

    @PostMapping
    fun createBooking(@RequestBody bookingDTO: BookingDTO): Booking {
        return bookingService.createBookingFromDTO(bookingDTO)
    }

    @GetMapping("/{id}")
    fun getBookingById(@PathVariable id: Long): Booking? {
        return bookingService.getBookingById(id)
    }

    @GetMapping
    fun getAllBookings(): List<Booking> {
        return bookingService.getAllBookings()
    }

    @GetMapping("/future")
    fun getFutureBookings(): List<Booking> {
        return bookingService.getFutureBookings()
    }

    @GetMapping("/range")
    fun getBookingsByDateRange(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) startDate: LocalDate,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) endDate: LocalDate
    ): List<Booking> {
        return bookingService.getBookingsByDateRange(startDate, endDate)
    }

    @PostMapping("/{id}/checkout")
    fun checkOut(@PathVariable id: Long): Booking {
        return bookingService.checkOut(id)
    }

    @GetMapping("/earnings")
    fun getEarnings(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) startDate: LocalDate,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) endDate: LocalDate
    ): Double {
        return bookingService.getEarnings(startDate, endDate)
    }
}
