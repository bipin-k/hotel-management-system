
package com.hotel.management.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn

@Entity
data class Room(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val roomType: String,
    val price: Double,
    val pricingStrategy: String = "fixed", // fixed, dynamic, seasonal, discount
    @ManyToOne
    @JoinColumn(name = "hotel_id")
    val hotel: Hotel
)
