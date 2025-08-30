package com.hotel.management.dto

data class RoomDTO(
    val roomType: String,
    val price: Double,
    val pricingStrategy: String,
    val hotelId: Long
)