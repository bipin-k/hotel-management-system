
package com.hotel.management.repository

import com.hotel.management.model.Hotel
import org.springframework.data.jpa.repository.JpaRepository

interface HotelRepository : JpaRepository<Hotel, Long>
