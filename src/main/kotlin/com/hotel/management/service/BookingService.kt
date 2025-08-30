
package com.hotel.management.service

import com.hotel.management.dto.BookingDTO
import com.hotel.management.model.Booking
import com.hotel.management.repository.BookingRepository
import com.hotel.management.service.UserService
import com.hotel.management.service.RoomService
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class BookingService(
    private val bookingRepository: BookingRepository,
    private val userService: UserService,
    private val roomService: RoomService
) {

    fun createBooking(booking: Booking): Booking {
        if (isRoomAvailable(booking.room.id, booking.checkInDate, booking.checkOutDate)) {
            val bookingToSave = booking.copy(bookingStatus = "BOOKED")
            return bookingRepository.save(bookingToSave)
        } else {
            throw Exception("Room not available for the selected dates")
        }
    }

    fun createBookingFromDTO(bookingDTO: BookingDTO): Booking {
        val user = userService.getUserById(bookingDTO.userId) ?: throw Exception("User not found")
        val room = roomService.getRoomById(bookingDTO.roomId) ?: throw Exception("Room not found")
        
        if (isRoomAvailable(bookingDTO.roomId, bookingDTO.checkInDate, bookingDTO.checkOutDate)) {
            val booking = Booking(
                user = user,
                room = room,
                checkInDate = bookingDTO.checkInDate,
                checkOutDate = bookingDTO.checkOutDate,
                bookingStatus = "BOOKED"
            )
            return bookingRepository.save(booking)
        } else {
            throw Exception("Room not available for the selected dates")
        }
    }

    fun isRoomAvailable(roomId: Long, checkInDate: LocalDate, checkOutDate: LocalDate): Boolean {
        val overlappingBookings = bookingRepository.findOverlappingBookings(roomId, checkInDate, checkOutDate)
        return overlappingBookings.isEmpty()
    }

    fun getBookingById(id: Long): Booking? {
        return bookingRepository.findById(id).orElse(null)
    }

    fun getAllBookings(): List<Booking> {
        return bookingRepository.findAll()
    }

    fun getBookingsByDateRange(startDate: LocalDate, endDate: LocalDate): List<Booking> {
        return bookingRepository.findByCheckInDateBetween(startDate, endDate)
    }

    fun getFutureBookings(): List<Booking> {
        return bookingRepository.findByCheckInDateGreaterThanEqual(LocalDate.now())
    }

    fun checkOut(bookingId: Long): Booking {
        val booking = getBookingById(bookingId) ?: throw Exception("Booking not found")
        val updatedBooking = booking.copy(bookingStatus = "CHECKED_OUT")
        return bookingRepository.save(updatedBooking)
    }

    fun getEarnings(startDate: LocalDate, endDate: LocalDate): Double {
        return bookingRepository.getEarningsBetweenDates(startDate, endDate) ?: 0.0
    }
}
