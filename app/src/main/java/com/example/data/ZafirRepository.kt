package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class ZafirRepository(private val dao: ZafirDao) {
    val guests: Flow<List<VipGuest>> = dao.getAllGuests()
    val orders: Flow<List<RoomOrder>> = dao.getAllOrders()
    val courses: Flow<List<AcademicCourse>> = dao.getAllCourses()

    suspend fun insertGuest(guest: VipGuest) = dao.insertGuest(guest)
    suspend fun deleteGuest(id: Int) = dao.deleteGuestById(id)

    suspend fun insertOrder(order: RoomOrder) = dao.insertOrder(order)
    suspend fun updateOrderStatus(id: Int, status: String) = dao.updateOrderStatus(id, status)
    suspend fun deleteOrder(id: Int) = dao.deleteOrderById(id)

    suspend fun insertCourse(course: AcademicCourse) = dao.insertCourse(course)
    suspend fun deleteCourse(id: Int) = dao.deleteCourseById(id)

    suspend fun prepopulateIfEmpty() {
        val currentGuests = guests.first()
        if (currentGuests.isEmpty()) {
            val initialGuests = listOf(
                VipGuest(guestId = "GST-101", name = "Mr. Chen & Family", vip = "VIP GOLD", status = "En route", info = "Limo Pickup in 20m", flight = "Flight BA245 / LHR-JFK", serviceLevel = "VIP", totalSpend = 15400.0, checkInDate = "2026-06-18"),
                VipGuest(guestId = "GST-102", name = "Ms. Al-Fayed", vip = "VIP PLATINUM", status = "Landed", info = "Arrived Terminal 4 / Chauffeur active", flight = "Flight Emirates EM5 / DXB-JFK", serviceLevel = "ROYAL", totalSpend = 28500.0, checkInDate = "2026-06-19"),
                VipGuest(guestId = "GST-103", name = "Dr. Rossi", vip = "VIP BRONZE", status = "In-flight", info = "Estimated arrival 2h 15m", flight = "Flight AF112 / CDG-JFK", serviceLevel = "EXECUTIVE", totalSpend = 7900.0, checkInDate = "2026-06-20")
            )
            initialGuests.forEach { dao.insertGuest(it) }
        }

        val currentOrders = orders.first()
        if (currentOrders.isEmpty()) {
            val initialOrders = listOf(
                RoomOrder(orderId = "order-1", guest = "Mr. Chen & Family", room = "Suite 201", details = "Gourmet French Breakfast platter, freshly pressed organic orange juice", status = "Quality Check", dispatchType = "Room Service"),
                RoomOrder(orderId = "order-2", guest = "Ms. Al-Fayed", room = "Suite 202", details = "Chef Selection Premium Sushi platter, Wagyu Beef skewers", status = "Preparation", dispatchType = "Room Service"),
                RoomOrder(orderId = "order-3", guest = "Dr. Rossi", room = "Suite 203", details = "Dry Aged Ribeye Steak, Truffle fries, Barolo Reserve wine", status = "Quality Check", dispatchType = "Room Service"),
                RoomOrder(orderId = "order-4", guest = "Mr. Chen & Family", room = "Table 4", details = "Pan-Seared Foie Gras, Roasted Duck Breast, Chocolate Soufflé", status = "Preparation", dispatchType = "Restaurant"),
                RoomOrder(orderId = "order-5", guest = "Ms. Al-Fayed", room = "Terrace Table 12", details = "Beluga Caviar, Dom Pérignon Champagne, Truffle Pasta", status = "Ready to Serve", dispatchType = "Restaurant"),
                RoomOrder(orderId = "order-6", guest = "Dr. Rossi", room = "Chef's Table", details = "10-Course Gastronomy Tasting Menu with Wine Pairing", status = "Served", dispatchType = "Restaurant")
            )
            initialOrders.forEach { dao.insertOrder(it) }
        }

        val currentCourses = courses.first()
        if (currentCourses.isEmpty()) {
            val initialCourses = listOf(
                AcademicCourse(code = "INV-0041", name = "Royal Suite — 3 nights", category = "Accommodation", credits = 3.0, grade = "PAID", completedDate = "2026-06-28"),
                AcademicCourse(code = "INV-0042", name = "Sommelier Dinner — Cave des Souverains", category = "F&B", credits = 1.0, grade = "PAID", completedDate = "2026-06-29"),
                AcademicCourse(code = "INV-0043", name = "Spa Prestige Package", category = "Wellness", credits = 1.0, grade = "PENDING", completedDate = "2026-06-30"),
                AcademicCourse(code = "INV-0044", name = "Airport Private Transfer — Bentley", category = "Conciergerie", credits = 1.0, grade = "PAID", completedDate = "2026-06-30"),
                AcademicCourse(code = "INV-0045", name = "Imperial Suite — 5 nights", category = "Accommodation", credits = 5.0, grade = "INVOICED", completedDate = "2026-07-01")
            )
            initialCourses.forEach { dao.insertCourse(it) }
        }
    }
}
