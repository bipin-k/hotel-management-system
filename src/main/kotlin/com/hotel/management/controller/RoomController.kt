
package com.hotel.management.controller

import com.hotel.management.dto.RoomDTO
import com.hotel.management.model.Room
import com.hotel.management.service.RoomService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/rooms")
@CrossOrigin(origins = ["http://localhost:3000"])
class RoomController(private val roomService: RoomService) {

    @PostMapping
    fun createRoom(@RequestBody roomDTO: RoomDTO): Room {
        return roomService.createRoomFromDTO(roomDTO)
    }

    @GetMapping("/{id}")
    fun getRoomById(@PathVariable id: Long): Room? {
        return roomService.getRoomById(id)
    }

    @GetMapping
    fun getAllRooms(): List<Room> {
        return roomService.getAllRooms()
    }
}
