
package com.hotel.management.service

import com.hotel.management.model.Hotel
import com.hotel.management.repository.HotelRepository
import org.springframework.stereotype.Service

@Service
class HotelService(private val hotelRepository: HotelRepository) {

    fun createHotel(hotel: Hotel): Hotel {
        return hotelRepository.save(hotel)
    }

    fun getHotelById(id: Long): Hotel? {
        return hotelRepository.findById(id).orElse(null)
    }

    fun getAllHotels(): List<Hotel> {
        return hotelRepository.findAll()
    }
}
