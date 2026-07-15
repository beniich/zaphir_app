package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vip_guests")
data class VipGuest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val guestId: String,
    val name: String,
    val vip: String,
    val status: String,
    val info: String,
    val flight: String,
    val serviceLevel: String,
    val totalSpend: Double,
    val checkInDate: String
)

@Entity(tableName = "room_orders")
data class RoomOrder(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val orderId: String,
    val guest: String,
    val room: String,
    val details: String,
    val status: String, // "Preparation", "Quality Check", "Out for Delivery", "Delivered"
    val imgUrl: String = "",
    val dispatchType: String = "Room Service"
)

@Entity(tableName = "academic_courses")
data class AcademicCourse(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val code: String,
    val name: String,
    val category: String,
    val credits: Double,
    val grade: String,
    val completedDate: String
)
