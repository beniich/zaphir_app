package com.example.ui

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ZafirViewModel(private val repository: ZafirRepository) : ViewModel() {

    // Seeding & initialization
    init {
        viewModelScope.launch {
            repository.prepopulateIfEmpty()
        }
    }

    // Database Streams
    val guests: StateFlow<List<VipGuest>> = repository.guests
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orders: StateFlow<List<RoomOrder>> = repository.orders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val courses: StateFlow<List<AcademicCourse>> = repository.courses
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Aesthetic & Configuration States
    private val _language = MutableStateFlow("EN") // EN, FR, RU
    val language: StateFlow<String> = _language.asStateFlow()

    private val _themeMode = MutableStateFlow("dark") // dark, light
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _colorSchemeName = MutableStateFlow("gold") // gold, sapphire, emerald, sunset
    val colorSchemeName: StateFlow<String> = _colorSchemeName.asStateFlow()

    private val _sessionRole = MutableStateFlow("administrateur") // "administrateur", "hotel", "client"
    val sessionRole: StateFlow<String> = _sessionRole.asStateFlow()

    // Environment Suite Commands
    private val _currentTemp = MutableStateFlow(22f)
    val currentTemp: StateFlow<Float> = _currentTemp.asStateFlow()

    private val _targetTemp = MutableStateFlow(23f)
    val targetTemp: StateFlow<Float> = _targetTemp.asStateFlow()

    private val _glassOpacity = MutableStateFlow(65f)
    val glassOpacity: StateFlow<Float> = _glassOpacity.asStateFlow()

    private val _roomLights = MutableStateFlow(
        mapOf("201" to true, "202" to false, "203" to true, "corridor" to true, "meeting" to false)
    )
    val roomLights: StateFlow<Map<String, Boolean>> = _roomLights.asStateFlow()

    // Channel Synchronizer Pricing
    private val _priceMultiplier = MutableStateFlow(1.0f)
    val priceMultiplier: StateFlow<Float> = _priceMultiplier.asStateFlow()

    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    // Audit logs simulation
    private val _auditLogs = MutableStateFlow<List<AuditLogEntry>>(
        listOf(
            AuditLogEntry("LOG-001", "SYSTEM_BOOT", "Zafir Command Center initialized — production env online", "AUTHORIZED"),
            AuditLogEntry("LOG-002", "CHECK_IN_CONFIRMED", "Suite 1801 — Mr. Chen & party. Verified via passport.", "AUTHORIZED"),
            AuditLogEntry("LOG-003", "SUITE_ACCESS_GRANTED", "Digital key issued — Suite 202 — Ms. Al-Fayed.", "AUTHORIZED")
        )
    )
    val auditLogs: StateFlow<List<AuditLogEntry>> = _auditLogs.asStateFlow()

    // Scholar Details
    private val _studentName = MutableStateFlow("ALBERTO MODOLINI")
    val studentName: StateFlow<String> = _studentName.asStateFlow()

    private val _studentId = MutableStateFlow("ZFR-2026-8809")
    val studentId: StateFlow<String> = _studentId.asStateFlow()

    // PDF generation simulation
    private val _pdfStep = MutableStateFlow("")
    val pdfStep: StateFlow<String> = _pdfStep.asStateFlow()

    private val _isGeneratingPdf = MutableStateFlow(false)
    val isGeneratingPdf: StateFlow<Boolean> = _isGeneratingPdf.asStateFlow()

    // Helper functions for aesthetic config
    fun setLanguage(lang: String) {
        _language.value = lang
        addAuditLog("LANG_CHANGED", "Switched application language framework to $lang.", "AUTHORIZED")
    }

    fun setThemeMode(mode: String) {
        _themeMode.value = mode
        addAuditLog("THEME_CHANGED", "Recalibrated lightwave mode to $mode.", "AUTHORIZED")
    }

    fun setColorSchemeName(scheme: String) {
        _colorSchemeName.value = scheme
        addAuditLog("ACCENT_CHANGED", "Adjusted pigment lightwave color scheme to ${scheme.uppercase()}.", "AUTHORIZED")
    }

    fun setSessionRole(role: String) {
        _sessionRole.value = role
        addAuditLog("CLEARANCE_SHIFT", "Transitioned active session clearance node role to $role.", "AUTHORIZED")
    }

    // Helper functions for env control
    fun adjustTargetTemp(delta: Float) {
        _targetTemp.value = (_targetTemp.value + delta).coerceIn(16f, 30f)
    }

    fun setGlassOpacity(opacity: Float) {
        _glassOpacity.value = opacity.coerceIn(0f, 100f)
    }

    fun toggleRoomLight(room: String) {
        val current = _roomLights.value.toMutableMap()
        current[room] = !(current[room] ?: false)
        _roomLights.value = current
        addAuditLog("ROOM_LIGHTS", "Suite light control toggled for $room.", "AUTHORIZED")
    }

    fun updatePriceMultiplier(multiplier: Float) {
        _priceMultiplier.value = multiplier.coerceIn(0.5f, 2.0f)
    }

    fun triggerChannelSync() {
        viewModelScope.launch {
            _isSyncing.value = true
            addAuditLog("PARITY_SYNC_INIT", "Handshaking OTA channels (Booking, Expedia, Airbnb, Direct).", "AUTHORIZED")
            kotlinx.coroutines.delay(1800)
            _isSyncing.value = false
            addAuditLog("PARITY_SYNC_COMPLETE", "Synchronized parity pricing successfully to all nodes.", "AUTHORIZED")
        }
    }

    // PDF Generation simulator
    fun simulatePdfGeneration(onFinished: () -> Unit) {
        viewModelScope.launch {
            _isGeneratingPdf.value = true
            _pdfStep.value = "Assembling cryptographic block variables..."
            kotlinx.coroutines.delay(800)
            _pdfStep.value = "Aligning authorized seal from Dean Alistair Vance..."
            kotlinx.coroutines.delay(1000)
            _pdfStep.value = "Sealing decentralized ledger hash block..."
            kotlinx.coroutines.delay(800)
            _isGeneratingPdf.value = false
            _pdfStep.value = ""
            addAuditLog("LEDGER_EXPORTED", "Scholarly digital transcript signed and verified.", "AUTHORIZED")
            onFinished()
        }
    }

    // Database additions
    fun addGuest(name: String, flight: String, vipLevel: String, spend: Double, date: String) {
        viewModelScope.launch {
            val shortId = "GST-" + (104 + (guests.value.size)).toString()
            val guest = VipGuest(
                guestId = shortId,
                name = name,
                vip = vipLevel,
                status = "En route",
                info = "Assigned VIP L5 Suite on Arrival",
                flight = flight,
                serviceLevel = when (vipLevel) {
                    "VIP GOLD" -> "VIP"
                    "VIP PLATINUM" -> "ROYAL"
                    else -> "EXECUTIVE"
                },
                totalSpend = spend,
                checkInDate = date
            )
            repository.insertGuest(guest)
            addAuditLog("VIP_GUEST_ARRIVED", "Created custom VIP profile for $name ($vipLevel).", "AUTHORIZED")
        }
    }

    fun removeGuest(id: Int, guestName: String) {
        viewModelScope.launch {
            repository.deleteGuest(id)
            addAuditLog("VIP_GUEST_REMOVED", "VIP dossier checked out or purged: $guestName.", "AUTHORIZED")
        }
    }

    fun addOrder(guest: String, room: String, details: String, dispatchType: String = "Room Service") {
        viewModelScope.launch {
            val shortId = "order-" + (orders.value.size + 1).toString()
            val order = RoomOrder(
                orderId = shortId,
                guest = guest,
                room = room,
                details = details,
                status = "Preparation",
                dispatchType = dispatchType
            )
            repository.insertOrder(order)
            addAuditLog("ORDER_DISPATCH", "Dispatched $dispatchType culinary order for $guest in $room.", "AUTHORIZED")
        }
    }

    fun advanceOrderStatus(id: Int, currentStatus: String, dispatchType: String) {
        viewModelScope.launch {
            val nextStatus = if (dispatchType == "Restaurant") {
                when (currentStatus) {
                    "Preparation" -> "Quality Check"
                    "Quality Check" -> "Ready to Serve"
                    "Ready to Serve" -> "Served"
                    else -> "Preparation"
                }
            } else {
                when (currentStatus) {
                    "Preparation" -> "Quality Check"
                    "Quality Check" -> "Out for Delivery"
                    "Out for Delivery" -> "Delivered"
                    else -> "Preparation"
                }
            }
            repository.updateOrderStatus(id, nextStatus)
            addAuditLog("ORDER_STATUS", "Order #$id ($dispatchType) shifted to state: $nextStatus.", "AUTHORIZED")
        }
    }

    fun removeOrder(id: Int) {
        viewModelScope.launch {
            repository.deleteOrder(id)
            addAuditLog("ORDER_PURGED", "Order item #$id was cleared from dispatcher.", "AUTHORIZED")
        }
    }

    fun addCourse(code: String, title: String, category: String, credits: Double, grade: String) {
        viewModelScope.launch {
            val course = AcademicCourse(
                code = code,
                name = title,
                category = category,
                credits = credits,
                grade = grade,
                completedDate = "2026-07-15"
            )
            repository.insertCourse(course)
            addAuditLog("LEDGER_MODULE_ADD", "Registered module credentials block for $code.", "AUTHORIZED")
        }
    }

    fun removeCourse(id: Int, code: String) {
        viewModelScope.launch {
            repository.deleteCourse(id)
            addAuditLog("LEDGER_MODULE_REMOVE", "Revoked module credentials block for $code.", "AUTHORIZED")
        }
    }

    fun updateStudentDetails(name: String, id: String) {
        _studentName.value = name
        _studentId.value = id
        addAuditLog("STUDENT_RENAME", "Scholar profiles updated dynamically to $name.", "AUTHORIZED")
    }

    private fun addAuditLog(action: String, reason: String, status: String) {
        val nextId = "LOG-" + String.format("%03d", _auditLogs.value.size + 1)
        val entry = AuditLogEntry(nextId, action, reason, status)
        _auditLogs.value = _auditLogs.value + entry
    }

    fun getAccentColor(): Color {
        return when (_colorSchemeName.value) {
            "sapphire" -> ZafirSapphire
            "emerald" -> ZafirEmerald
            "sunset" -> ZafirSunset
            else -> ZafirGold
        }
    }
}

data class AuditLogEntry(
    val id: String,
    val action: String,
    val reason: String,
    val status: String
)

class ZafirViewModelFactory(private val repository: ZafirRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ZafirViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ZafirViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
