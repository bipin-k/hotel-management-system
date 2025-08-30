
package com.hotel.management.controller

import com.hotel.management.model.Hotel
import com.hotel.management.service.HotelService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/hotels")
@CrossOrigin(origins = ["http://localhost:3000"])
class HotelController(private val hotelService: HotelService) {

    @PostMapping
    fun createHotel(@RequestBody hotel: Hotel): Hotel {
        return hotelService.createHotel(hotel)
    }

    @GetMapping("/{id}")
    fun getHotelById(@PathVariable id: Long): Hotel? {
        return hotelService.getHotelById(id)
    }

    @GetMapping
    fun getAllHotels(): List<Hotel> {
        return hotelService.getAllHotels()
    }
}
