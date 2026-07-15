package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ZafirDao {
    // VIP Guests Queries
    @Query("SELECT * FROM vip_guests ORDER BY id DESC")
    fun getAllGuests(): Flow<List<VipGuest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGuest(guest: VipGuest)

    @Query("DELETE FROM vip_guests WHERE id = :id")
    suspend fun deleteGuestById(id: Int)

    // Room Service Orders Queries
    @Query("SELECT * FROM room_orders ORDER BY id DESC")
    fun getAllOrders(): Flow<List<RoomOrder>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: RoomOrder)

    @Query("UPDATE room_orders SET status = :newStatus WHERE id = :id")
    suspend fun updateOrderStatus(id: Int, newStatus: String)

    @Query("DELETE FROM room_orders WHERE id = :id")
    suspend fun deleteOrderById(id: Int)

    // Academic Courses Queries
    @Query("SELECT * FROM academic_courses ORDER BY id DESC")
    fun getAllCourses(): Flow<List<AcademicCourse>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(course: AcademicCourse)

    @Query("DELETE FROM academic_courses WHERE id = :id")
    suspend fun deleteCourseById(id: Int)
}
