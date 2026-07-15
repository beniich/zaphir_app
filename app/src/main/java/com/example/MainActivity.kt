package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.*
import com.example.ui.*
import com.example.ui.theme.*

// Dynamic Translation Database matching the original React app
val uiTranslations = mapOf(
    "EN" to mapOf(
        "app_title" to "Zafir Command",
        "arrivals" to "Arrivals",
        "room_service" to "Room Service",
        "controls" to "Suite Controls",
        "channel_sync" to "Channel Sync",
        "ledger" to "Ledger",
        "vip_arrivals" to "VIP Arrivals & Registrations",
        "dispatch" to "Culinary Dispatch",
        "suite_intel" to "Suite Intelligence & Climate",
        "sync_parity" to "OTA Parity Synchronizer",
        "scholarly" to "Sovereign Academic Registry",
        "add_vip" to "Register VIP Guest",
        "add_order" to "Dispatch Order",
        "add_module" to "Add Academic Block",
        "generate_transcript" to "Verify & Sign Transcript",
        "sync_now" to "Sync Parity Now",
        "theme" to "Theme",
        "dark" to "Obsidian Dark",
        "light" to "Champagne Light",
        "accent" to "Accent Pigment",
        "clearance" to "Node Clearance",
        "operator" to "Operator (L4)",
        "proprietor" to "Proprietor (L5)",
        "gpa" to "CUMULATIVE CGPA",
        "credits" to "TOTAL CREDITS",
        "modules" to "COMPLETED MODULES",
        "blockchain" to "BLOCKCHAIN ROOT",
        "verify_seal" to "VERIFIED OFFICIAL SEAL",
        "transcript_title" to "OFFICIAL REGISTERED TRANSCRIPT",
        "close" to "Close",
        "flight" to "Flight",
        "spend" to "Total Spend",
        "check_in_date" to "Check-in Date",
        "details" to "Order Details",
        "room" to "Room Number",
        "guest" to "Guest Name",
        "module_code" to "Module Code",
        "module_title" to "Module Title",
        "category" to "Category",
        "status" to "Status",
        "sync_active" to "Secure Network Sync Active",
        "syncing" to "Synchronizing...",
        "adjust_temp" to "Adjust Target Temperature",
        "glass_opacity" to "Smart Glass Opacity",
        "room_lights" to "Suite Smart Lights",
        "pricing_parity" to "Pricing Parity Factor",
        "audit_logs" to "Cryptographic Operations Ledger",
        "scholarly_header" to "Deconstructive Scholar Profile"
    ),
    "FR" to mapOf(
        "app_title" to "Contrôle Zafir",
        "arrivals" to "Arrivées",
        "room_service" to "Service Chambre",
        "controls" to "Contrôles",
        "channel_sync" to "Synchro",
        "ledger" to "Registre",
        "vip_arrivals" to "Arrivées VIP & Enregistrements",
        "dispatch" to "Dispatch Culinaire",
        "suite_intel" to "Contrôle & Intelligence des Suites",
        "sync_parity" to "Synchroniseur de Parité OTA",
        "scholarly" to "Registre Académique Souverain",
        "add_vip" to "Enregistrer VIP",
        "add_order" to "Créer Commande",
        "add_module" to "Ajouter Bloc",
        "generate_transcript" to "Générer Certificat",
        "sync_now" to "Synchroniser Maintenant",
        "theme" to "Thème",
        "dark" to "Obsidienne Sombre",
        "light" to "Champagne Clair",
        "accent" to "Pigment d'Accent",
        "clearance" to "Habilitation Nœud",
        "operator" to "Opérateur (L4)",
        "proprietor" to "Propriétaire (L5)",
        "gpa" to "CGPA CUMULATIVE",
        "credits" to "TOTAL CRÉDITS",
        "modules" to "MODULES COMPLÉTÉS",
        "blockchain" to "RACINE BLOCKCHAIN",
        "verify_seal" to "SCEAU OFFICIEL VÉRIFIÉ",
        "transcript_title" to "RELEVÉ DE NOTES OFFICIEL",
        "close" to "Fermer",
        "flight" to "Vol / Provenance",
        "spend" to "Dépense Totale",
        "check_in_date" to "Date d'Arrivée",
        "details" to "Détails de la Commande",
        "room" to "Numéro de Chambre",
        "guest" to "Nom de l'Invité",
        "module_code" to "Code du Module",
        "module_title" to "Titre du Module",
        "category" to "Catégorie",
        "status" to "Statut",
        "sync_active" to "Synchro Réseau Sécurisée Active",
        "syncing" to "Synchronisation...",
        "adjust_temp" to "Ajuster la Température Cible",
        "glass_opacity" to "Opacité du Verre Intelligent",
        "room_lights" to "Lumières Connectées Suites",
        "pricing_parity" to "Facteur de Parité des Tarifs",
        "audit_logs" to "Registre d'Opérations Cryptographiques",
        "scholarly_header" to "Profil de l'Élève Souverain"
    ),
    "RU" to mapOf(
        "app_title" to "Zafir Пульт",
        "arrivals" to "Прибытие",
        "room_service" to "Обслуживание",
        "controls" to "Комнаты",
        "channel_sync" to "Синхро",
        "ledger" to "Реестр",
        "vip_arrivals" to "Прибытие VIP и Регистрация",
        "dispatch" to "Кулинарная Диспетчеризация",
        "suite_intel" to "Управление и Климат Номеров",
        "sync_parity" to "Синхронизатор Тарифов OTA",
        "scholarly" to "Суверенный Академический Реестр",
        "add_vip" to "Зарегистрировать VIP",
        "add_order" to "Создать Заказ",
        "add_module" to "Добавить Блок",
        "generate_transcript" to "Создать Диплом",
        "sync_now" to "Синхронизировать",
        "theme" to "Тема",
        "dark" to "Обсидиановая Тьма",
        "light" to "Светлое Шампанское",
        "accent" to "Цветовой Пигмент",
        "clearance" to "Уровень Доступа",
        "operator" to "Оператор (L4)",
        "proprietor" to "Владелец (L5)",
        "gpa" to "СРЕДНИЙ БАЛЛ CGPA",
        "credits" to "ВСЕГО КРЕДИТОВ",
        "modules" to "ПРОЙДЕННЫЕ МОДУЛИ",
        "blockchain" to "БЛОКЧЕЙН КЛЮЧ",
        "verify_seal" to "ВЕРИФИЦИРОВАННАЯ ПЕЧАТЬ",
        "transcript_title" to "ОФИЦИАЛЬНАЯ АКАДЕМИЧЕСКАЯ ВЫПИСКА",
        "close" to "Закрыть",
        "flight" to "Рейс / Вылет",
        "spend" to "Всего Расходов",
        "check_in_date" to "Дата Заезда",
        "details" to "Детали Заказа",
        "room" to "Номер Комнаты",
        "guest" to "Имя Гостя",
        "module_code" to "Код Модуля",
        "module_title" to "Название Модуля",
        "category" to "Категория",
        "status" to "Статус",
        "sync_active" to "Безопасное соединение активно",
        "syncing" to "Синхронизация...",
        "adjust_temp" to "Настройка Целевой Температуры",
        "glass_opacity" to "Матовость Умного Стекла",
        "room_lights" to "Умный Свет в Номерах",
        "pricing_parity" to "Коэффициент Синхронизации Цен",
        "audit_logs" to "Криптографический Журнал Операций",
        "scholarly_header" to "Профиль Суверенного Студента"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = ZafirDatabase.getDatabase(this)
        val repository = ZafirRepository(database.zafirDao())

        setContent {
            val viewModel: ZafirViewModel = viewModel(factory = ZafirViewModelFactory(repository))
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
            val accentColor = viewModel.getAccentColor()

            ZafirTheme(
                darkTheme = (themeMode == "dark"),
                accentColor = accentColor
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ZafirAppContent(viewModel)
                }
            }
        }
    }
}

@Composable
fun ZafirAppContent(viewModel: ZafirViewModel) {
    var activeTab by remember { mutableStateOf("arrivals") } // arrivals, room_service, controls, channel_sync, ledger
    val lang by viewModel.language.collectAsStateWithLifecycle()
    val sessionRole by viewModel.sessionRole.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()

    val t = { key: String ->
        uiTranslations[lang]?.get(key) ?: key
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            ZafirTopBar(viewModel, lang, sessionRole, t)
        },
        bottomBar = {
            ZafirBottomNavigation(activeTab, onTabSelected = { activeTab = it }, accentColor, t)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = activeTab,
                transitionSpec = {
                    fadeIn(animationSpec = tween(250)) togetherWith fadeOut(animationSpec = tween(200))
                },
                label = "TabContent"
            ) { tab ->
                when (tab) {
                    "arrivals" -> VipArrivalsScreen(viewModel, t)
                    "room_service" -> RoomServiceScreen(viewModel, t)
                    "controls" -> {
                        if (sessionRole == "administrateur") {
                            SuiteControlsScreen(viewModel, t)
                        } else {
                            LockScreen(tabName = t("controls"), requiredClearance = t("administrateur"), t)
                        }
                    }
                    "channel_sync" -> {
                        if (sessionRole == "administrateur") {
                            ChannelSyncScreen(viewModel, t)
                        } else {
                            LockScreen(tabName = t("channel_sync"), requiredClearance = t("administrateur"), t)
                        }
                    }
                    "ledger" -> LedgerScreen(viewModel, t)
                }
            }
        }
    }
}

@Composable
fun ZafirTopBar(
    viewModel: ZafirViewModel,
    lang: String,
    sessionRole: String,
    t: (String) -> String
) {
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val colorSchemeName by viewModel.colorSchemeName.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()

    var showConfigDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "ZAFIR ACADEMY",
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    letterSpacing = 4.sp,
                    color = accentColor
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(Color(0xFF10B981), CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = t("sync_active"),
                        fontSize = 9.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Settings button to open dynamic styling & Node clearance configurations
                IconButton(
                    onClick = { showConfigDialog = true },
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Aesthetic Settings",
                        tint = accentColor
                    )
                }
            }
        }

        if (showConfigDialog) {
            AlertDialog(
                onDismissRequest = { showConfigDialog = false },
                title = {
                    Text(
                        text = t("theme") + " & " + t("clearance"),
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Language Matrix
                        Text(
                            text = "Linguistic Framework",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("EN" to "🇬🇧 EN", "FR" to "🇫🇷 FR", "RU" to "🇷🇺 RU").forEach { (code, label) ->
                                Button(
                                    onClick = { viewModel.setLanguage(code) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (lang == code) accentColor else MaterialTheme.colorScheme.surface
                                    ),
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (lang == code) Color.Black else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }

                        // Theme Mode
                        Text(
                            text = t("theme"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("dark" to t("dark"), "light" to t("light")).forEach { (mode, label) ->
                                Button(
                                    onClick = { viewModel.setThemeMode(mode) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (themeMode == mode) accentColor else MaterialTheme.colorScheme.surface
                                    ),
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (themeMode == mode) Color.Black else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }

                        // Color Accents (Gold, Sapphire, Emerald, Sunset)
                        Text(
                            text = t("accent"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(
                                "gold" to ZafirGold,
                                "sapphire" to ZafirSapphire,
                                "emerald" to ZafirEmerald,
                                "sunset" to ZafirSunset
                            ).forEach { (scheme, color) ->
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .border(
                                            width = if (colorSchemeName == scheme) 3.dp else 1.dp,
                                            color = if (colorSchemeName == scheme) MaterialTheme.colorScheme.onBackground else Color.Transparent,
                                            shape = CircleShape
                                        )
                                        .clickable { viewModel.setColorSchemeName(scheme) }
                                )
                            }
                        }

                        // Security Role Node Clearance
                        Text(
                            text = t("clearance"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("administrateur" to t("proprietor"), "client" to "Scholar (L1)").forEach { (role, label) ->
                                Button(
                                    onClick = { viewModel.setSessionRole(role) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (sessionRole == role) accentColor else MaterialTheme.colorScheme.surface
                                    ),
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (sessionRole == role) Color.Black else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showConfigDialog = false }) {
                        Text(t("close"), color = accentColor, fontWeight = FontWeight.Bold)
                    }
                },
                containerColor = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))
        Divider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
    }
}

@Composable
fun ZafirBottomNavigation(
    activeTab: String,
    onTabSelected: (String) -> Unit,
    accentColor: Color,
    t: (String) -> String
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.background,
        tonalElevation = 8.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        listOf(
            Triple("arrivals", Icons.Default.Person, t("arrivals")),
            Triple("room_service", Icons.Default.Restaurant, t("room_service")),
            Triple("controls", Icons.Default.Tune, t("controls")),
            Triple("channel_sync", Icons.Default.Sync, t("channel_sync")),
            Triple("ledger", Icons.Default.Book, t("ledger"))
        ).forEach { (tabId, icon, label) ->
            NavigationBarItem(
                selected = activeTab == tabId,
                onClick = { onTabSelected(tabId) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = if (activeTab == tabId) Color.Black else accentColor
                    )
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = if (activeTab == tabId) FontWeight.Bold else FontWeight.Normal,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = accentColor,
                    selectedTextColor = accentColor,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}

@Composable
fun LockScreen(tabName: String, requiredClearance: String, t: (String) -> String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(Color(0xFFEF4444).copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Restricted",
                        tint = Color(0xFFEF4444),
                        modifier = Modifier.size(36.dp)
                    )
                }

                Text(
                    text = "Access Restricted: $tabName",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "This terminal node clearance is insufficient. Required authority node: $requiredClearance.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )

                Text(
                    text = "Configure node parameters to 'Proprietor (L5)' in settings top right panel to authorize clearance.",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun VipArrivalsScreen(viewModel: ZafirViewModel, t: (String) -> String) {
    val guests by viewModel.guests.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val isDark = (themeMode == "dark")

    val cardBg = if (isDark) BentoSurfaceDark else BentoSurfaceLight
    val borderCol = if (isDark) BentoBorderDark else BentoBorderLight
    val heroBg = if (isDark) BentoHeroBgDark else BentoHeroBgLight
    val secondaryBg = if (isDark) BentoSecondaryBgDark else BentoSecondaryBgLight
    val textCol = if (isDark) Color.White else MidnightBlue

    var showAddDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = t("vip_arrivals"),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${guests.size} dossiers registered in database",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Button(
                    onClick = { showAddDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = t("add_vip"),
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(t("add_vip"), color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }

        // Stats Row (Bento Grid)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Total registered guests (col-span-1)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = heroBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "TOTAL VIP NODES",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFFD0BCFF) else Color(0xFF381E72),
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "${guests.size}",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D)
                        )
                        Text(
                            text = "Dossiers fully active",
                            fontSize = 11.sp,
                            color = if (isDark) Color(0xFFEADDFF).copy(alpha = 0.6f) else Color(0xFF21005D).copy(alpha = 0.6f)
                        )
                    }
                }

                // Cumulative Spend (col-span-1)
                Card(
                    modifier = Modifier.weight(1.2f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = secondaryBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "CUMULATIVE SPEND",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B),
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "$${String.format("%,.0f", guests.sumOf { it.totalSpend })}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B)
                        )
                        Text(
                            text = "Liquid valuation index",
                            fontSize = 11.sp,
                            color = if (isDark) Color(0xFFE8DEF8).copy(alpha = 0.6f) else Color(0xFF1D192B).copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }

        // Guests List
        items(guests) { guest ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1.0f)) {
                            Text(
                                text = guest.name,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = textCol
                            )
                            Text(
                                text = "ID: ${guest.guestId} • ${guest.serviceLevel} Service Node",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }

                        Box(
                            modifier = Modifier
                                .background(accentColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                                .border(1.dp, accentColor.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = guest.vip,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = accentColor
                            )
                        }
                    }

                    Divider(color = borderCol.copy(alpha = 0.3f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = t("flight"), fontSize = 10.sp, color = Color.Gray)
                            Text(
                                text = guest.flight,
                                fontSize = 13.sp,
                                color = textCol,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(text = t("spend"), fontSize = 10.sp, color = Color.Gray)
                            Text(
                                text = "$${String.format("%,.2f", guest.totalSpend)}",
                                fontSize = 13.sp,
                                color = accentColor,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(
                                        if (guest.status == "Landed") Color(0xFF10B981) else Color(0xFFF59E0B),
                                        CircleShape
                                    )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = guest.status + " • " + guest.info,
                                fontSize = 11.sp,
                                color = textCol.copy(alpha = 0.8f)
                            )
                        }

                        IconButton(
                            onClick = { viewModel.removeGuest(guest.id, guest.name) },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Check Out",
                                tint = Color.Gray.copy(alpha = 0.7f),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var name by remember { mutableStateOf("") }
        var flight by remember { mutableStateOf("") }
        var vipLevel by remember { mutableStateOf("VIP GOLD") }
        var spend by remember { mutableStateOf("") }
        var date by remember { mutableStateOf("2026-07-15") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    t("add_vip"),
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text(t("guest")) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = flight,
                        onValueChange = { flight = it },
                        label = { Text(t("flight")) },
                        placeholder = { Text("e.g. Flight LH430") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = spend,
                        onValueChange = { spend = it },
                        label = { Text(t("spend")) },
                        placeholder = { Text("e.g. 15000") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    // Simple radio selector for VIP levels
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("VIP GOLD", "VIP PLATINUM", "VIP BRONZE").forEach { vip ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { vipLevel = vip },
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (vipLevel == vip) accentColor.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface
                                ),
                                border = BorderStroke(
                                    1.dp,
                                    if (vipLevel == vip) accentColor else MaterialTheme.colorScheme.onBackground.copy(
                                        alpha = 0.1f
                                    )
                                )
                            ) {
                                Box(
                                    modifier = Modifier.padding(8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = vip,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (vipLevel == vip) accentColor else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }

                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text(t("check_in_date")) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (name.isNotBlank()) {
                            val spendVal = spend.toDoubleOrNull() ?: 0.0
                            viewModel.addGuest(name, flight, vipLevel, spendVal, date)
                            showAddDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                ) {
                    Text("Register", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }
}

@Composable
fun RoomServiceScreen(viewModel: ZafirViewModel, t: (String) -> String) {
    val orders by viewModel.orders.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val isDark = (themeMode == "dark")

    val cardBg = if (isDark) BentoSurfaceDark else BentoSurfaceLight
    val borderCol = if (isDark) BentoBorderDark else BentoBorderLight
    val heroBg = if (isDark) BentoHeroBgDark else BentoHeroBgLight
    val secondaryBg = if (isDark) BentoSecondaryBgDark else BentoSecondaryBgLight
    val textCol = if (isDark) Color.White else MidnightBlue

    var activeWorkflow by remember { mutableStateOf("Room Service") } // "Room Service" or "Restaurant"
    var showAddDialog by remember { mutableStateOf(false) }

    val activeOrders = orders.filter { it.dispatchType == activeWorkflow }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Row
        item {
            Column(
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "DINING DISPATCH",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Culinary operations, Room Service, & Restaurant orchestration",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        // Segmented Toggle Button
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Room Service", "Restaurant").forEach { workflow ->
                        val isSelected = activeWorkflow == workflow
                        Button(
                            onClick = { activeWorkflow = workflow },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected) accentColor else Color.Transparent,
                                contentColor = if (isSelected) Color.Black else textCol
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(vertical = 12.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (workflow == "Room Service") Icons.Default.Home else Icons.Default.Restaurant,
                                    contentDescription = workflow,
                                    tint = if (isSelected) Color.Black else accentColor,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = workflow,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bento Stats Grid (Col-Span Layout)
        item {
            val pendingCount = activeOrders.count { it.status == "Preparation" || it.status == "Quality Check" }
            val transitOrReadyCount = if (activeWorkflow == "Room Service") {
                activeOrders.count { it.status == "Out for Delivery" }
            } else {
                activeOrders.count { it.status == "Ready to Serve" }
            }

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Left Bento Card - Active preparation
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = heroBg),
                        border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "IN PREPARATION",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFD0BCFF) else Color(0xFF381E72),
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "$pendingCount",
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D)
                            )
                            Text(
                                text = "Kitchen & QC Queue",
                                fontSize = 11.sp,
                                color = if (isDark) Color(0xFFEADDFF).copy(alpha = 0.6f) else Color(0xFF21005D).copy(alpha = 0.6f)
                            )
                        }
                    }

                    // Right Bento Card - Ready / Transit
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = secondaryBg),
                        border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (activeWorkflow == "Room Service") "IN TRANSIT" else "READY TO SERVE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B),
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "$transitOrReadyCount",
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B)
                            )
                            Text(
                                text = if (activeWorkflow == "Room Service") "En route to suite" else "Server pickup active",
                                fontSize = 11.sp,
                                color = if (isDark) Color(0xFFE8DEF8).copy(alpha = 0.6f) else Color(0xFF1D192B).copy(alpha = 0.6f)
                            )
                        }
                    }
                }

                // Wide Bento Card: Telemetry Spark & Controls
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "DISPATCH METRICS & TELEMETRY",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
                                    letterSpacing = 0.5.sp
                                )
                                Text(
                                    text = "Active Load: Nominal",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textCol
                                )
                            }
                            // Simulated blinking online indicator
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(Color(0xFF10B981), CircleShape)
                                )
                                Text(
                                    text = "LIVE FEED",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF10B981)
                                )
                            }
                        }

                        // Sparkline/telemetry bar chart
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(32.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf(0.4f, 0.6f, 0.85f, 0.5f, 0.3f, 0.9f, 0.75f, 0.6f, 0.45f, 0.8f).forEachIndexed { idx, value ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight(value)
                                        .background(
                                            if (idx == 5) accentColor else accentColor.copy(alpha = 0.4f),
                                            shape = RoundedCornerShape(4.dp)
                                        )
                                        .align(Alignment.Bottom)
                                )
                            }
                        }

                        Divider(color = borderCol.copy(alpha = 0.3f))

                        // Quick Actions Bar inside Bento Grid
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = { showAddDialog = true },
                                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.weight(1.2f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "New Ticket",
                                    tint = Color.Black,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (activeWorkflow == "Room Service") "New Room Ticket" else "New Table Ticket",
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            }

                            // Tactile Rapid Auto-seed button
                            Button(
                                onClick = {
                                    if (activeWorkflow == "Room Service") {
                                        viewModel.addOrder(
                                            guest = "Royal Guest Suite 501",
                                            room = "Suite 501",
                                            details = "Beluga Caviar, French toast, Macallan 18yr neat",
                                            dispatchType = "Room Service"
                                        )
                                    } else {
                                        viewModel.addOrder(
                                            guest = "Sovereign Guest Table 8",
                                            room = "Table 8",
                                            details = "Wagyu Ribeye medium-rare, Truffle reduction sauce, Barolo",
                                            dispatchType = "Restaurant"
                                        )
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = borderCol.copy(alpha = 0.15f)),
                                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.3f)),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Rapid Dispatch",
                                    tint = accentColor,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Rapid Dispatch",
                                    color = textCol,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Active Workflow List Subheader
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${activeWorkflow.uppercase()} QUEUE",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "${activeOrders.size} active tickets",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }

        // Active Orders List
        if (activeOrders.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg.copy(alpha = 0.5f)),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.3f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Restaurant,
                                contentDescription = "Empty Queue",
                                tint = Color.Gray.copy(alpha = 0.5f),
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Queue Clear",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                            Text(
                                text = "No active $activeWorkflow orders currently dispatching.",
                                fontSize = 11.sp,
                                color = Color.Gray.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        } else {
            items(activeOrders) { order ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column {
                                Text(
                                    text = order.guest,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textCol
                                )
                                Text(
                                    text = if (order.dispatchType == "Room Service") "Room: ${order.room}" else "Restaurant Location: ${order.room}",
                                    fontSize = 12.sp,
                                    color = accentColor,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            IconButton(
                                onClick = { viewModel.removeOrder(order.id) },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Cancel Order",
                                    tint = Color.Gray.copy(alpha = 0.6f),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }

                        Text(
                            text = order.details,
                            fontSize = 13.sp,
                            color = textCol.copy(alpha = 0.8f),
                            lineHeight = 18.sp
                        )

                        Divider(color = borderCol.copy(alpha = 0.3f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Status Badge Color Mapping
                            val badgeColor = when (order.status) {
                                "Preparation" -> Color(0xFF3B82F6)
                                "Quality Check" -> Color(0xFFF59E0B)
                                "Out for Delivery", "Ready to Serve" -> Color(0xFF10B981)
                                "Delivered", "Served" -> Color.Gray
                                else -> Color.Gray
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(badgeColor, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = order.status,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeColor
                                )
                            }

                            Button(
                                onClick = { viewModel.advanceOrderStatus(order.id, order.status, order.dispatchType) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = badgeColor.copy(alpha = 0.15f),
                                    contentColor = badgeColor
                                ),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                val isFinalState = order.status == "Delivered" || order.status == "Served"
                                Text(
                                    text = if (isFinalState) "Reset Status" else "Advance State",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeColor
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var guest by remember { mutableStateOf("") }
        var roomOrTable by remember { mutableStateOf("") }
        var details by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    text = if (activeWorkflow == "Room Service") "Dispatch Room Service" else "Dispatch Restaurant Order",
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = guest,
                        onValueChange = { guest = it },
                        label = { Text(t("guest")) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = roomOrTable,
                        onValueChange = { roomOrTable = it },
                        label = {
                            Text(
                                if (activeWorkflow == "Room Service") "Room Number" else "Table Number / Location"
                            )
                        },
                        placeholder = {
                            Text(
                                if (activeWorkflow == "Room Service") "e.g. Suite 201" else "e.g. Table 4"
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = details,
                        onValueChange = { details = it },
                        label = { Text(t("details")) },
                        placeholder = {
                            Text(
                                if (activeWorkflow == "Room Service") "e.g. Traditional Benedict, double espresso" else "e.g. Ribeye medium-rare, French fries, Chianti"
                            )
                        },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (guest.isNotBlank() && roomOrTable.isNotBlank()) {
                            viewModel.addOrder(
                                guest = guest,
                                room = roomOrTable,
                                details = details,
                                dispatchType = activeWorkflow
                            )
                            showAddDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                ) {
                    Text("Dispatch", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }
}

@Composable
fun SuiteControlsScreen(viewModel: ZafirViewModel, t: (String) -> String) {
    val currentTemp by viewModel.currentTemp.collectAsStateWithLifecycle()
    val targetTemp by viewModel.targetTemp.collectAsStateWithLifecycle()
    val glassOpacity by viewModel.glassOpacity.collectAsStateWithLifecycle()
    val roomLights by viewModel.roomLights.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val isDark = (themeMode == "dark")

    val cardBg = if (isDark) BentoSurfaceDark else BentoSurfaceLight
    val borderCol = if (isDark) BentoBorderDark else BentoBorderLight
    val heroBg = if (isDark) BentoHeroBgDark else BentoHeroBgLight
    val secondaryBg = if (isDark) BentoSecondaryBgDark else BentoSecondaryBgLight
    val tertiaryBg = if (isDark) BentoTertiaryBgDark else BentoTertiaryBgLight
    val textCol = if (isDark) Color.White else MidnightBlue
    val heroTextCol = if (isDark) Color(0xFFD0BCFF) else Color(0xFF381E72)
    val heroOnTextCol = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = t("suite_intel"),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Environmental climate and intelligence node controls",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        // Climate Hero Card (col-span-2)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = heroBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "CURRENT ATMOSPHERE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = heroTextCol,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Automated Climate Node",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = heroOnTextCol.copy(alpha = 0.8f)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(heroTextCol.copy(alpha = 0.2f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Air,
                                contentDescription = "Climate Air",
                                tint = heroOnTextCol,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${String.format("%.1f", targetTemp)}°C",
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Black,
                                color = heroOnTextCol
                            )
                            Text(
                                text = "Sensors measuring ${currentTemp}°C",
                                fontSize = 12.sp,
                                color = heroOnTextCol.copy(alpha = 0.6f)
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { viewModel.adjustTargetTemp(-0.5f) },
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(heroOnTextCol.copy(alpha = 0.15f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Remove,
                                    contentDescription = "Decrease Temp",
                                    tint = heroOnTextCol,
                                    modifier = Modifier.size(22.dp)
                                )
                            }

                            IconButton(
                                onClick = { viewModel.adjustTargetTemp(0.5f) },
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(heroOnTextCol.copy(alpha = 0.15f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Increase Temp",
                                    tint = heroOnTextCol,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Two Columns Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Glass Opacity Card (col-span-1)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = t("glass_opacity").uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            letterSpacing = 0.5.sp
                        )

                        Text(
                            text = "${glassOpacity.toInt()}%",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = accentColor
                        )

                        Slider(
                            value = glassOpacity,
                            onValueChange = { viewModel.setGlassOpacity(it) },
                            valueRange = 0f..100f,
                            colors = SliderDefaults.colors(
                                thumbColor = accentColor,
                                activeTrackColor = accentColor,
                                inactiveTrackColor = borderCol.copy(alpha = 0.3f)
                            )
                        )

                        Text(
                            text = if (glassOpacity < 30f) "State: Clear" else if (glassOpacity < 70f) "State: Frosty" else "State: Opaque",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // Boost Card (col-span-1)
                var activeBoost by remember { mutableStateOf(false) }
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            activeBoost = !activeBoost
                            if (activeBoost) {
                                viewModel.adjustTargetTemp(1.5f)
                            } else {
                                viewModel.adjustTargetTemp(-1.5f)
                            }
                        },
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = if (activeBoost) accentColor.copy(alpha = 0.25f) else tertiaryBg),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (activeBoost) accentColor else borderCol.copy(alpha = 0.5f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(
                                        if (activeBoost) accentColor else (if (isDark) Color(0xFF381E72) else Color(0xFFD0BCFF)),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Bolt,
                                    contentDescription = "Boost",
                                    tint = if (activeBoost) Color.Black else (if (isDark) Color(0xFFD0BCFF) else Color(0xFF381E72)),
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .background(
                                        if (activeBoost) Color(0xFF10B981).copy(alpha = 0.15f) else Color.Gray.copy(alpha = 0.15f),
                                        RoundedCornerShape(6.dp)
                                    )
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (activeBoost) "ACTIVE" else "READY",
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (activeBoost) Color(0xFF10B981) else Color.Gray
                                )
                            }
                        }

                        Column {
                            Text(
                                text = "SYSTEM BOOST",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = if (activeBoost) "Running Peak" else "Idle State",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = textCol
                            )
                        }

                        Text(
                            text = "Tap to calibrate node",
                            fontSize = 11.sp,
                            color = Color.Gray.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        // Wide Smart Lights Card (col-span-2)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = secondaryBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = t("room_lights").uppercase(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        letterSpacing = 1.sp
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        roomLights.forEach { (room, isOn) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(
                                                if (isOn) accentColor.copy(alpha = 0.2f) else Color.Gray.copy(alpha = 0.1f),
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = if (isOn) Icons.Default.Lightbulb else Icons.Outlined.Lightbulb,
                                            contentDescription = "Light status",
                                            tint = if (isOn) accentColor else Color.Gray,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = if (room == "corridor") "Suite Main Corridor" else if (room == "meeting") "Board Meeting Room" else "Suite Room $room",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = textCol
                                    )
                                }

                                Switch(
                                    checked = isOn,
                                    onCheckedChange = { viewModel.toggleRoomLight(room) },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.Black,
                                        checkedTrackColor = accentColor,
                                        uncheckedThumbColor = Color.Gray,
                                        uncheckedTrackColor = borderCol.copy(alpha = 0.3f)
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChannelSyncScreen(viewModel: ZafirViewModel, t: (String) -> String) {
    val priceMultiplier by viewModel.priceMultiplier.collectAsStateWithLifecycle()
    val isSyncing by viewModel.isSyncing.collectAsStateWithLifecycle()
    val auditLogs by viewModel.auditLogs.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val isDark = (themeMode == "dark")

    val cardBg = if (isDark) BentoSurfaceDark else BentoSurfaceLight
    val borderCol = if (isDark) BentoBorderDark else BentoBorderLight
    val heroBg = if (isDark) BentoHeroBgDark else BentoHeroBgLight
    val secondaryBg = if (isDark) BentoSecondaryBgDark else BentoSecondaryBgLight
    val textCol = if (isDark) Color.White else MidnightBlue

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Column(
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = t("sync_parity"),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Dynamic pricing multiplier distributed parity sync engine",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        // Stats Row (Bento Grid)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Multiplier Controller Card (col-span-1)
                Card(
                    modifier = Modifier.weight(1.1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = heroBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = t("pricing_parity").uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFFD0BCFF) else Color(0xFF381E72),
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "${String.format("%.2f", priceMultiplier)}x",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D)
                        )
                        Slider(
                            value = priceMultiplier,
                            onValueChange = { viewModel.updatePriceMultiplier(it) },
                            valueRange = 0.5f..2.0f,
                            colors = SliderDefaults.colors(
                                thumbColor = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D),
                                activeTrackColor = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D),
                                inactiveTrackColor = borderCol.copy(alpha = 0.3f)
                            )
                        )
                    }
                }

                // Sync Action Card (col-span-1)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = secondaryBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column {
                            Text(
                                text = "SYNC PARITY",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B),
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = if (isSyncing) "Syncing..." else "In Sync",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B)
                            )
                        }

                        Button(
                            onClick = { viewModel.triggerChannelSync() },
                            enabled = !isSyncing,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            if (isSyncing) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(14.dp),
                                    color = Color.Black,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text(
                                    text = t("sync_now"),
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // OTA Distribution Nodes Card (col-span-2)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "SYNCHRONIZED OTA DISTRIBUTION NODES",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        letterSpacing = 1.sp
                    )

                    listOf(
                        "Booking.com" to "Synced",
                        "Expedia.com" to "Synced",
                        "Airbnb Luxury" to if (isSyncing) "Syncing..." else "Synced",
                        "Direct Zafir Portal" to "Synced"
                    ).forEach { (channel, status) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = channel,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = textCol
                            )

                            Box(
                                modifier = Modifier
                                    .background(
                                        if (status == "Synced") Color(0xFF10B981).copy(alpha = 0.15f) else Color(0xFFF59E0B).copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .border(
                                        1.dp,
                                        if (status == "Synced") Color(0xFF10B981).copy(alpha = 0.3f) else Color(0xFFF59E0B).copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = status,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (status == "Synced") Color(0xFF10B981) else Color(0xFFF59E0B)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Audit Logs Title
        item {
            Text(
                text = t("audit_logs"),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
            )
        }

        // Audit Log list items
        items(auditLogs.reversed().take(10)) { log ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg.copy(alpha = 0.7f)),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = log.action,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentColor
                        )
                        Text(
                            text = log.id,
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            color = Color.Gray
                        )
                    }

                    Text(
                        text = log.reason,
                        fontSize = 12.sp,
                        color = textCol.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
fun LedgerScreen(viewModel: ZafirViewModel, t: (String) -> String) {
    val courses by viewModel.courses.collectAsStateWithLifecycle()
    val scholarName by viewModel.studentName.collectAsStateWithLifecycle()
    val scholarId by viewModel.studentId.collectAsStateWithLifecycle()
    val isGeneratingPdf by viewModel.isGeneratingPdf.collectAsStateWithLifecycle()
    val pdfStep by viewModel.pdfStep.collectAsStateWithLifecycle()
    val accentColor = viewModel.getAccentColor()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val isDark = (themeMode == "dark")

    val cardBg = if (isDark) BentoSurfaceDark else BentoSurfaceLight
    val borderCol = if (isDark) BentoBorderDark else BentoBorderLight
    val heroBg = if (isDark) BentoHeroBgDark else BentoHeroBgLight
    val secondaryBg = if (isDark) BentoSecondaryBgDark else BentoSecondaryBgLight
    val textCol = if (isDark) Color.White else MidnightBlue

    var showAddDialog by remember { mutableStateOf(false) }
    var showEditProfileDialog by remember { mutableStateOf(false) }
    var showTranscriptOverlay by remember { mutableStateOf(false) }

    // Math metrics
    val totalCredits = courses.sumOf { it.credits }
    val averageGPA = remember(courses) {
        val gradePoints = mapOf(
            "A+" to 4.3, "A" to 4.0, "A-" to 3.7,
            "B+" to 3.3, "B" to 3.0, "B-" to 2.7,
            "C+" to 2.3, "C" to 2.0, "F" to 0.0,
            "PAID" to 4.0, "INVOICED" to 4.0, "PENDING" to 4.0
        )
        var scoreSum = 0.0
        var creditSum = 0.0
        courses.forEach {
            val pts = gradePoints[it.grade] ?: 4.0
            scoreSum += pts * it.credits
            creditSum += it.credits
        }
        if (creditSum > 0.0) scoreSum / creditSum else 4.0
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = t("scholarly"),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Scholar decentral credentials & PDF ledger dispatcher",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Button(
                    onClick = { showAddDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = t("add_module"),
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(t("add_module"), color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }

        // Student Profile Node Card (Bento Surface)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = t("scholarly_header"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = scholarName.uppercase(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = accentColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Matriculation: $scholarId",
                            fontSize = 12.sp,
                            color = textCol.copy(alpha = 0.7f)
                        )
                    }

                    IconButton(
                        onClick = { showEditProfileDialog = true },
                        modifier = Modifier
                            .size(44.dp)
                            .background(accentColor.copy(alpha = 0.15f), CircleShape)
                            .border(1.dp, accentColor.copy(alpha = 0.3f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Scholar Profile",
                            tint = accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // Metrics Boards (Bento Grid)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // GPA Board (col-span-1)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = heroBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = t("gpa").uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFFD0BCFF) else Color(0xFF381E72),
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = String.format("%.2f", averageGPA),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isDark) Color(0xFFEADDFF) else Color(0xFF21005D)
                        )
                        Text(
                            text = "Cumulative Ledger Index",
                            fontSize = 11.sp,
                            color = if (isDark) Color(0xFFEADDFF).copy(alpha = 0.6f) else Color(0xFF21005D).copy(alpha = 0.6f)
                        )
                    }
                }

                // Credits Board (col-span-1)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = secondaryBg),
                    border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = t("credits").uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B),
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = String.format("%.1f", totalCredits),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isDark) Color(0xFFE8DEF8) else Color(0xFF1D192B)
                        )
                        Text(
                            text = "Authenticated Blocks",
                            fontSize = 11.sp,
                            color = if (isDark) Color(0xFFE8DEF8).copy(alpha = 0.6f) else Color(0xFF1D192B).copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }

        // Sign Diploma / Transcript Action (Bento Hero Action)
        item {
            Button(
                onClick = {
                    viewModel.simulatePdfGeneration(onFinished = {
                        showTranscriptOverlay = true
                    })
                },
                enabled = !isGeneratingPdf,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                if (isGeneratingPdf) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.Black,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = pdfStep,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = t("generate_transcript"),
                        tint = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = t("generate_transcript"),
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Dynamic Modules List Title
        item {
            Text(
                text = t("modules"),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
            )
        }

        // Dynamic Modules List
        items(courses) { course ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(1.dp, borderCol.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1.0f)) {
                        Text(
                            text = course.name,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = textCol
                        )
                        Text(
                            text = "${course.code} • ${course.category} • ${course.credits} Credits",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(accentColor.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                                .border(1.dp, accentColor.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = course.grade,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = accentColor
                            )
                        }

                        IconButton(
                            onClick = { viewModel.removeCourse(course.id, course.code) },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Purge Module",
                                tint = Color.Gray.copy(alpha = 0.7f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    // Dialogue Overlay: Add Academic Block
    if (showAddDialog) {
        var code by remember { mutableStateOf("") }
        var title by remember { mutableStateOf("") }
        var category by remember { mutableStateOf("Accommodation") }
        var credits by remember { mutableStateOf("1.0") }
        var grade by remember { mutableStateOf("PAID") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    t("add_module"),
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = code,
                        onValueChange = { code = it },
                        label = { Text(t("module_code")) },
                        placeholder = { Text("e.g. INV-0046") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text(t("module_title")) },
                        placeholder = { Text("e.g. Luxury Sommelier Masterclass") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = category,
                        onValueChange = { category = it },
                        label = { Text(t("category")) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = credits,
                        onValueChange = { credits = it },
                        label = { Text(t("credits")) },
                        placeholder = { Text("e.g. 1.0, 3.0") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    // Grade Option Picker
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("PAID", "PENDING", "INVOICED").forEach { g ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { grade = g },
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (grade == g) accentColor.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface
                                ),
                                border = BorderStroke(
                                    1.dp,
                                    if (grade == g) accentColor else MaterialTheme.colorScheme.onBackground.copy(
                                        alpha = 0.1f
                                    )
                                )
                            ) {
                                Box(
                                    modifier = Modifier.padding(8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = g,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (grade == g) accentColor else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (code.isNotBlank() && title.isNotBlank()) {
                            val cr = credits.toDoubleOrNull() ?: 1.0
                            viewModel.addCourse(code, title, category, cr, grade)
                            showAddDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                ) {
                    Text("Register Block", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }

    // Dialogue Overlay: Edit Scholar Profile
    if (showEditProfileDialog) {
        var tempName by remember { mutableStateOf(scholarName) }
        var tempId by remember { mutableStateOf(scholarId) }

        AlertDialog(
            onDismissRequest = { showEditProfileDialog = false },
            title = {
                Text(
                    "Edit Scholar Identity",
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = tempName,
                        onValueChange = { tempName = it },
                        label = { Text("Scholar Full Name") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = tempId,
                        onValueChange = { tempId = it },
                        label = { Text("Matriculation ID") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.updateStudentDetails(tempName, tempId)
                        showEditProfileDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                ) {
                    Text("Authorize Rename", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditProfileDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }

    // Breathtaking Dialog Overlay: Sealed Official Transcript
    if (showTranscriptOverlay) {
        AlertDialog(
            onDismissRequest = { showTranscriptOverlay = false },
            title = null,
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Transcript Document border block mimicking high quality paper outline
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(BorderStroke(2.dp, accentColor), RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(16.dp)
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Heavy Header Box
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(accentColor, RoundedCornerShape(8.dp))
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "ZAFIR COMMAND ACADEMY",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Color.Black,
                                    letterSpacing = 2.sp
                                )
                            }

                            Text(
                                text = t("transcript_title"),
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )

                            // Profile Segment
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.5f))
                                    .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f), RoundedCornerShape(10.dp))
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "SCHOLAR: " + scholarName.uppercase(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "MATRICULATION ID: $scholarId",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = Color.Gray
                                )
                                Text(
                                    text = "ACADEMIC MAJOR: Luxury Operations",
                                    fontSize = 9.sp,
                                    color = Color.Gray
                                )
                                Text(
                                    text = "CGPA CUMULATIVE: " + String.format("%.2f", averageGPA) + " / 4.30",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    color = accentColor
                                )
                            }

                            // Course Ledger list block
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
                                        .padding(4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("CODE", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                    Text("MODULE TITLE", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                    Text("GRADE", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                }

                                courses.forEach { course ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            course.code,
                                            fontSize = 9.sp,
                                            fontFamily = FontFamily.Monospace,
                                            color = accentColor
                                        )
                                        Text(
                                            course.name,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.width(130.dp),
                                            color = MaterialTheme.colorScheme.onBackground
                                        )
                                        Text(
                                            course.grade,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = accentColor
                                        )
                                    }
                                }
                            }

                            Divider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))

                            // Custom Canvas drawing for the Authorized Seal and signature seal
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Sealed Certificate graphics on canvas
                                Canvas(modifier = Modifier.size(56.dp)) {
                                    drawCircle(
                                        color = accentColor,
                                        radius = size.minDimension / 2f,
                                        style = Stroke(width = 2.dp.toPx())
                                    )
                                    drawCircle(
                                        color = accentColor.copy(alpha = 0.3f),
                                        radius = size.minDimension / 2.5f
                                    )
                                    // Custom path representing certified seal lines
                                    val path = Path().apply {
                                        moveTo(size.width * 0.2f, size.height * 0.5f)
                                        lineTo(size.width * 0.4f, size.height * 0.7f)
                                        lineTo(size.width * 0.8f, size.height * 0.3f)
                                    }
                                    drawPath(
                                        path = path,
                                        color = accentColor,
                                        style = Stroke(width = 3.dp.toPx())
                                    )
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "SIGNED OFFICIAL LEDGER",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 8.sp,
                                        color = accentColor
                                    )
                                    Text(
                                        text = "Dean Alistair Vance",
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 9.sp,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                    Text(
                                        text = "SHA-256 Block: 0x89C...D4AF",
                                        fontSize = 7.sp,
                                        fontFamily = FontFamily.Monospace,
                                        color = Color.Gray
                                    )
                                }
                            }

                            // Dynamic stylized Camel QR Code simulated on canvas
                            Canvas(
                                modifier = Modifier
                                    .size(80.dp)
                                    .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                    .padding(8.dp)
                            ) {
                                val size = this.size
                                val blockCount = 8
                                val blockW = size.width / blockCount
                                val blockH = size.height / blockCount

                                for (i in 0 until blockCount) {
                                    for (j in 0 until blockCount) {
                                        // Fake qr distribution
                                        if ((i + j) % 2 == 0 && (i != 3 || j != 4) && (i != 1 || j != 2)) {
                                            drawRect(
                                                color = accentColor,
                                                topLeft = androidx.compose.ui.geometry.Offset(i * blockW, j * blockH),
                                                size = androidx.compose.ui.geometry.Size(blockW - 1.dp.toPx(), blockH - 1.dp.toPx())
                                            )
                                        }
                                    }
                                }
                            }
                            Text(
                                text = "Scan to Verify Decentr Ledger Node",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showTranscriptOverlay = false },
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(t("close"), color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = MaterialTheme.colorScheme.background,
            shape = RoundedCornerShape(24.dp)
        )
    }
}
