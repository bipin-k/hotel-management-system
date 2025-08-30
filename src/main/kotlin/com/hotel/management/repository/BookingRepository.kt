
package com.hotel.management.repository

import com.hotel.management.model.Booking
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDate

interface BookingRepository : JpaRepository<Booking, Long> {

    fun findByCheckInDateBetween(startDate: LocalDate, endDate: LocalDate): List<Booking>

    fun findByCheckOutDateBetween(startDate: LocalDate, endDate: LocalDate): List<Booking>

    fun findByCheckInDateGreaterThanEqual(date: LocalDate): List<Booking>

    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId AND b.checkInDate <= :checkOutDate AND b.checkOutDate >= :checkInDate")
    fun findOverlappingBookings(@Param("roomId") roomId: Long, @Param("checkInDate") checkInDate: LocalDate, @Param("checkOutDate") checkOutDate: LocalDate): List<Booking>

    @Query("SELECT SUM(b.room.price) FROM Booking b WHERE b.checkOutDate BETWEEN :startDate AND :endDate AND b.bookingStatus = 'CHECKED_OUT'")
    fun getEarningsBetweenDates(@Param("startDate") startDate: LocalDate, @Param("endDate") endDate: LocalDate): Double?
}
