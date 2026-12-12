package com.xyloryn.owner.model

import androidx.annotation.StringRes
import com.xyloryn.owner.R

enum class AppLanguage(val tag: String, val isRtl: Boolean) {
    ENGLISH("en", false),
    ARABIC("ar", true)
}

enum class XylorynThemeMode(@StringRes val labelRes: Int) {
    OBSIDIAN(R.string.theme_obsidian),
    BLOOD_RED(R.string.theme_blood_red),
    TITANIUM(R.string.theme_titanium)
}

enum class OwnerTab(@StringRes val labelRes: Int) {
    HOME(R.string.nav_home),
    VEHICLE(R.string.nav_vehicle),
    CONTROLS(R.string.nav_controls),
    SERVICES(R.string.nav_services),
    PROFILE(R.string.nav_profile)
}

enum class VehicleSubTab(@StringRes val labelRes: Int) {
    GARAGE(R.string.tab_garage),
    INTELLIGENCE(R.string.tab_intelligence),
    TRIPS_NAV(R.string.tab_trips_nav),
    TRACK_AERO(R.string.tab_track_aero)
}

enum class ControlsSubTab(@StringRes val labelRes: Int) {
    REMOTE(R.string.tab_remote),
    CLIMATE(R.string.tab_climate),
    SECURITY(R.string.tab_security),
    LIGHTING(R.string.tab_lighting),
    MEDIA(R.string.tab_media)
}

enum class ServicesSubTab(@StringRes val labelRes: Int) {
    MAINTENANCE(R.string.tab_maintenance),
    OTA(R.string.tab_ota),
    ASSISTANCE(R.string.tab_assistance)
}

enum class TelemetryLoadState {
    LOADING,
    READY,
    ERROR
}

enum class BiometricGateState {
    LOCKED,
    AUTHENTICATED
}

enum class EngineStartState(@StringRes val labelRes: Int) {
    ENGINE_OFF(R.string.engine_state_off),
    IGNITION(R.string.engine_state_ignition),
    ENGINE_STARTING(R.string.engine_state_starting),
    ENGINE_RUNNING(R.string.engine_state_running)
}

enum class QuickActionType {
    LOCK,
    UNLOCK,
    LIGHTS,
    CLIMATE,
    TRUNK,
    FIND_VEHICLE
}

enum class DriveMode(@StringRes val labelRes: Int) {
    SILENCE(R.string.mode_silence),
    CONTROL(R.string.mode_control),
    POWER(R.string.mode_power)
}

enum class VehicleGalleryView(@StringRes val labelRes: Int, val drawableRes: Int) {
    FRONT(R.string.view_front, R.drawable.xyloryn_front),
    REAR(R.string.view_rear, R.drawable.xyloryn_rear),
    SIDE(R.string.view_side, R.drawable.xyloryn_aero),
    INTERIOR(R.string.view_interior, R.drawable.xyloryn_interior),
    ENGINE(R.string.view_engine, R.drawable.xyloryn_engine)
}

enum class VirtualPaintFinish(@StringRes val labelRes: Int, val tintHex: Long) {
    OBSIDIAN_CARBON(R.string.paint_obsidian, 0x00000000),
    CRIMSON_STEALTH(R.string.paint_crimson, 0x26A00018),
    TITANIUM_FROST(R.string.paint_titanium, 0x22A7ADB4)
}

enum class AlertSeverity(@StringRes val labelRes: Int) {
    INFO(R.string.notif_severity_info),
    ADVISORY(R.string.notif_severity_advisory),
    PRIORITY(R.string.notif_severity_priority)
}

data class VehicleAlert(
    val id: Long,
    @StringRes val messageRes: Int,
    val timestampLabel: String,
    val severity: AlertSeverity,
    val isUnread: Boolean = true
)

data class ActionConfirmation(
    val action: QuickActionType,
    val message: String,
    val eventId: Long = System.currentTimeMillis()
)

data class VehicleStatusData(
    val isConnected: Boolean = true,
    val isLocked: Boolean = true,
    val isTrunkOpen: Boolean = false,
    val windowsVented: Boolean = false,
    val engineState: EngineStartState = EngineStartState.ENGINE_OFF,
    val rpm: Int = 0,
    val batteryPercent: Int = 94,
    val fuelPercent: Int = 78,
    val tireFrontPsi: Int = 34,
    val tireRearPsi: Int = 36,
    val engineTempCelsius: Int = 36,
    val coolingTempCelsius: Int = 78,
    val maintenanceRemainingKm: Int = 3570,
    val healthPercent: Int = 98,
    val lightsActive: Boolean = false,
    val climateActive: Boolean = false,
    val beaconActive: Boolean = false
)

data class ClimateSchedule(
    val id: String,
    val label: String,
    val timeLabel: String,
    val targetTemp: Int,
    val enabled: Boolean
)

data class TripRecord(
    val id: String,
    val routeName: String,
    val distanceKm: Double,
    val durationMin: Int,
    val avgConsumption: Double,
    val dateLabel: String
)

data class TimelineEvent(
    val id: String,
    val title: String,
    val detail: String,
    val dateLabel: String,
    val isHighlight: Boolean = false
)

data class MediaTrack(
    val id: String,
    val title: String,
    val artist: String,
    val playlist: String,
    val durationSec: Int
)

data class DriverProfile(
    val id: String,
    val name: String,
    val roleLabel: String,
    val preferredMode: DriveMode,
    val preferredTemp: Int
)


enum class ActiveWingAngle(@StringRes val labelRes: Int, val degrees: Int) {
    STEALTH_0(R.string.wing_stealth, 0),
    TOURING_8(R.string.wing_touring, 8),
    TRACK_18(R.string.wing_track, 18),
    AIRBRAKE_32(R.string.wing_airbrake, 32)
}

enum class ExhaustValveMode(@StringRes val labelRes: Int) {
    QUIET(R.string.exhaust_quiet),
    SPORT(R.string.exhaust_sport),
    TRACK_UNFILTERED(R.string.exhaust_track)
}

enum class CarExperienceTemplate(
    @StringRes val labelRes: Int,
    val driveMode: DriveMode,
    val targetTemp: Int,
    val ambientGlow: Float,
    val wingAngle: ActiveWingAngle,
    val exhaustMode: ExhaustValveMode,
    val lightsActive: Boolean,
    val valetEnabled: Boolean = false
) {
    MIDNIGHT_STEALTH(R.string.template_midnight, DriveMode.SILENCE, 19, 0.35f, ActiveWingAngle.STEALTH_0, ExhaustValveMode.QUIET, true),
    CRIMSON_TRACK(R.string.template_crimson, DriveMode.POWER, 18, 1.0f, ActiveWingAngle.TRACK_18, ExhaustValveMode.TRACK_UNFILTERED, true),
    DESERT_TOUR(R.string.template_desert, DriveMode.CONTROL, 21, 0.65f, ActiveWingAngle.TOURING_8, ExhaustValveMode.SPORT, false),
    EXECUTIVE_VALET(R.string.template_valet, DriveMode.SILENCE, 22, 0.50f, ActiveWingAngle.STEALTH_0, ExhaustValveMode.QUIET, false, true)
}

data class ServiceTemplate(
    val id: String,
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int
)

data class TrackPreset(
    val id: String,
    val name: String,
    val lengthKm: Double,
    val bestLapFormatted: String
)

data class TrackTelemetryState(
    val activeTrackId: String = "yas",
    val isLapRunning: Boolean = false,
    val elapsedMillis: Long = 0L,
    val lastLapFormatted: String = "01:54.3",
    val boostBar: Double = 1.42,
    val oilPressureBar: Double = 5.2,
    val exhaustTempC: Int = 740,
    val lateralG: Double = 0.0
)


enum class LightingColorOption(@StringRes val labelRes: Int, val colorHex: Long) {
    BLOOD_RED(R.string.light_color_blood_red, 0xFFA00018),
    TITANIUM_WHITE(R.string.light_color_titanium, 0xFFECEFF2),
    CRIMSON_AMBER(R.string.light_color_amber, 0xFFE04819),
    ICE_SILVER(R.string.light_color_ice, 0xFFB8D4E8)
}

enum class LightingEnvironment(@StringRes val labelRes: Int) {
    NIGHT(R.string.env_night),
    DAY(R.string.env_day)
}

enum class PresentationMode(@StringRes val labelRes: Int) {
    CINEMATIC(R.string.pres_cinematic),
    PERFORMANCE(R.string.pres_performance),
    SHOWROOM(R.string.pres_showroom)
}

enum class LightingPreset(
    @StringRes val labelRes: Int,
    val frontHeadlights: Boolean,
    val rearLights: Boolean,
    val rearBeam: Boolean,
    val ambient: Boolean,
    val intensity: Float,
    val color: LightingColorOption,
    val environment: LightingEnvironment,
    val presentation: PresentationMode
) {
    CINEMATIC_NOCTURNE(R.string.preset_nocturne, true, true, true, true, 0.85f, LightingColorOption.BLOOD_RED, LightingEnvironment.NIGHT, PresentationMode.CINEMATIC),
    PERFORMANCE_TRACK(R.string.preset_perf, true, true, true, true, 1.0f, LightingColorOption.BLOOD_RED, LightingEnvironment.NIGHT, PresentationMode.PERFORMANCE),
    SHOWROOM_TITANIUM(R.string.preset_showroom, true, true, false, true, 0.78f, LightingColorOption.TITANIUM_WHITE, LightingEnvironment.DAY, PresentationMode.SHOWROOM),
    STEALTH_STANDBY(R.string.preset_stealth, false, false, false, true, 0.35f, LightingColorOption.BLOOD_RED, LightingEnvironment.NIGHT, PresentationMode.CINEMATIC)
}

data class LightingState(
    val frontHeadlightsOn: Boolean = true,
    val rearLightsOn: Boolean = true,
    val rearBeamOn: Boolean = true,
    val ambientLightingOn: Boolean = true,
    val intensity: Float = 0.85f,
    val colorOption: LightingColorOption = LightingColorOption.BLOOD_RED,
    val environment: LightingEnvironment = LightingEnvironment.NIGHT,
    val presentationMode: PresentationMode = PresentationMode.CINEMATIC,
    val selectedPreset: LightingPreset? = LightingPreset.CINEMATIC_NOCTURNE
)

data class OwnerUiState(
    val showSplash: Boolean = true,
    val biometricState: BiometricGateState = BiometricGateState.LOCKED,
    val biometricErrorMessage: String? = null,
    val selectedTab: OwnerTab = OwnerTab.HOME,
    val vehicleSubTab: VehicleSubTab = VehicleSubTab.GARAGE,
    val controlsSubTab: ControlsSubTab = ControlsSubTab.REMOTE,
    val servicesSubTab: ServicesSubTab = ServicesSubTab.MAINTENANCE,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val themeMode: XylorynThemeMode = XylorynThemeMode.OBSIDIAN,
    val telemetryState: TelemetryLoadState = TelemetryLoadState.READY,
    val vehicleStatus: VehicleStatusData = VehicleStatusData(),
    val lastConfirmation: ActionConfirmation? = null,
    val demoNotificationsEnabled: Boolean = true,
    val alerts: List<VehicleAlert> = listOf(
        VehicleAlert(1L, R.string.sim_alert_systems, "Just now", AlertSeverity.INFO),
        VehicleAlert(2L, R.string.sim_alert_cooling, "2m ago", AlertSeverity.INFO),
        VehicleAlert(3L, R.string.sim_alert_maint, "18m ago", AlertSeverity.ADVISORY),
        VehicleAlert(4L, R.string.sim_alert_tires, "1h ago", AlertSeverity.PRIORITY, isUnread = false)
    ),
    val selectedAlertSeverity: AlertSeverity? = null,
    val showNotificationsSheet: Boolean = false,
    val showEmergencySheet: Boolean = false,
    val emergencyDispatchedDemo: Boolean = false,
    val selectedGalleryView: VehicleGalleryView = VehicleGalleryView.FRONT,
    val selectedPaintFinish: VirtualPaintFinish = VirtualPaintFinish.OBSIDIAN_CARBON,
    val driveMode: DriveMode = DriveMode.CONTROL,
    val targetCabinTemp: Int = 20,
    val ambientGlowPercent: Float = 0.72f,
    val valetModeEnabled: Boolean = false,
    val privacyModeEnabled: Boolean = false,
    val digitalKeyActive: Boolean = true,
    val climateSchedules: List<ClimateSchedule> = listOf(
        ClimateSchedule("cs1", "Morning Departure", "07:30 AM", 20, true),
        ClimateSchedule("cs2", "Evening Lounge", "06:15 PM", 19, false)
    ),
    val savedLocations: List<String> = listOf(
        "Kareem Private Atelier • Bay B2",
        "Yas Marina Circuit (42.6 km • 31 min)",
        "XYLORYN Flagship Lounge (18.4 km • 19 min)"
    ),
    val tripReports: List<TripRecord> = listOf(
        TripRecord("t1", "Yas Marina Circuit", 42.6, 31, 14.2, "Dec 09"),
        TripRecord("t2", "Coastal Highway Run", 68.4, 48, 12.9, "Dec 05"),
        TripRecord("t3", "Downtown Atelier", 18.4, 19, 13.8, "Dec 02")
    ),
    val timelineEvents: List<TimelineEvent> = listOf(
        TimelineEvent("e1", "XYLORYN OS 3.0.0 Verified", "3-Rotor thermal telemetry calibration active", "Dec 11", true),
        TimelineEvent("e2", "Pirelli Trofeo RS Balance Check", "All 4 corners calibrated (34/36 PSI)", "Dec 04"),
        TimelineEvent("e3", "1,000 km Rotary Break-In Inspection", "Apex seal & fluid verification passed", "Nov 18"),
        TimelineEvent("e4", "Founders Circle Delivery", "XYLORYN SUPER EDITION SP delivered to Kareem", "Oct 12", true)
    ),
    val mediaTracks: List<MediaTrack> = listOf(
        MediaTrack("m1", "Midnight Rotary", "XYLORYN Soundscapes", "Silent Autobahn", 214),
        MediaTrack("m2", "Crimson Horizon", "Atelier Sessions", "Night Drive", 192),
        MediaTrack("m3", "Apex Telemetry", "Studio Analog", "Track Focus", 246)
    ),
    val currentTrackIndex: Int = 0,
    val isMediaPlaying: Boolean = false,
    val mediaProgress: Float = 0.34f,
    val driverProfiles: List<DriverProfile> = listOf(
        DriverProfile("d1", "Kareem", "Primary Owner", DriveMode.CONTROL, 20),
        DriverProfile("d2", "Track Guest", "Restricted", DriveMode.SILENCE, 19)
    ),
    val activeDriverId: String = "d1",
    val conciergeRequested: Boolean = false,
    val otaUpdateStaged: Boolean = false,
    val activeWingAngle: ActiveWingAngle = ActiveWingAngle.TOURING_8,
    val exhaustValveMode: ExhaustValveMode = ExhaustValveMode.SPORT,
    val selectedCarTemplate: CarExperienceTemplate? = null,
    val launchControlArmed: Boolean = false,
    val trackPresets: List<TrackPreset> = listOf(
        TrackPreset("yas", "Yas Marina Night", 5.28, "01:54.3"),
        TrackPreset("borg", "Borg El Arab Circuit", 4.10, "01:31.8"),
        TrackPreset("monza", "Monza GP", 5.79, "01:47.6")
    ),
    val trackTelemetry: TrackTelemetryState = TrackTelemetryState(),
    val serviceTemplates: List<ServiceTemplate> = listOf(
        ServiceTemplate("apex", R.string.service_tpl_apex, R.string.service_tpl_apex_sub),
        ServiceTemplate("track_prep", R.string.service_tpl_track, R.string.service_tpl_track_sub),
        ServiceTemplate("ceramic", R.string.service_tpl_ceramic, R.string.service_tpl_ceramic_sub)
    ),
    val bookedServiceTemplateId: String? = null,
    val lightingState: LightingState = LightingState()
)
