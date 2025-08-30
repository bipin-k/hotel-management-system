package com.hotel.management.dto

import java.time.LocalDate

data class BookingDTO(
    val userId: Long,
    val roomId: Long,
    val checkInDate: LocalDate,
    val checkOutDate: LocalDate
)