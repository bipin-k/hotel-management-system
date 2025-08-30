
package com.hotel.management.controller

import com.hotel.management.model.User
import com.hotel.management.service.UserService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = ["http://localhost:3000"])
class UserController(private val userService: UserService) {

    @PostMapping
    fun createUser(@RequestBody user: User): User {
        return userService.createUser(user)
    }

    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: Long): User? {
        return userService.getUserById(id)
    }

    @GetMapping
    fun getAllUsers(): List<User> {
        return userService.getAllUsers()
    }

    @GetMapping("/email/{email}")
    fun getUserByEmail(@PathVariable email: String): User {
        val user = userService.getUserByEmail(email)
        if (user == null) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with email: $email")
        }
        return user
    }
}
