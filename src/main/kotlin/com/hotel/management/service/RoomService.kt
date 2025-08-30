
package com.hotel.management.service

import com.hotel.management.dto.RoomDTO
import com.hotel.management.model.Room
import com.hotel.management.model.Hotel
import com.hotel.management.repository.RoomRepository
import com.hotel.management.repository.HotelRepository
import org.springframework.stereotype.Service

@Service
class RoomService(
    private val roomRepository: RoomRepository,
    private val hotelRepository: HotelRepository
) {

    fun createRoom(room: Room): Room {
        return roomRepository.save(room)
    }

    fun createRoomFromDTO(roomDTO: RoomDTO): Room {
        val hotel = hotelRepository.findById(roomDTO.hotelId).orElseThrow { 
            Exception("Hotel not found with id: ${roomDTO.hotelId}") 
        }
        
        val room = Room(
            roomType = roomDTO.roomType,
            price = roomDTO.price,
            pricingStrategy = roomDTO.pricingStrategy,
            hotel = hotel
        )
        
        return roomRepository.save(room)
    }

    fun getRoomById(id: Long): Room? {
        return roomRepository.findById(id).orElse(null)
    }

    fun getAllRooms(): List<Room> {
        return roomRepository.findAll()
    }
}
