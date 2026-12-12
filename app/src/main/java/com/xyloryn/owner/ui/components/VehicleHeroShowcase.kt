package com.xyloryn.owner.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xyloryn.owner.R
import com.xyloryn.owner.model.EngineStartState
import com.xyloryn.owner.model.LightingEnvironment
import com.xyloryn.owner.model.LightingState
import com.xyloryn.owner.model.PresentationMode
import com.xyloryn.owner.model.VehicleGalleryView
import com.xyloryn.owner.ui.theme.BloodRed
import com.xyloryn.owner.ui.theme.DarkCrimson
import com.xyloryn.owner.ui.theme.EmeraldOptimal
import com.xyloryn.owner.ui.theme.LocalXylorynPalette
import com.xyloryn.owner.ui.theme.ObsidianBlack
import com.xyloryn.owner.ui.theme.PureBlack
import com.xyloryn.owner.ui.theme.TitaniumSilver
import com.xyloryn.owner.ui.theme.TitaniumWhite

/**
 * Layered 3D-style showroom presentation of XYLORYN SUPER EDITION SP.
 * Renders simulated front headlight beams, red rear beam, ambient glow,
 * engine pulse synchronization, day/night studio atmosphere, and subtle ambient particles.
 */
@Composable
fun VehicleHeroShowcase(
    isConnected: Boolean,
    healthPercent: Int,
    lightsActive: Boolean,
    beaconActive: Boolean,
    lightingState: LightingState,
    engineState: EngineStartState,
    onOpenGarage: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalXylorynPalette.current
    var appeared by remember { mutableStateOf(false) }
    var activeAngle by remember { mutableStateOf(VehicleGalleryView.FRONT) }
    LaunchedEffect(Unit) { appeared = true }

    val isNight = lightingState.environment == LightingEnvironment.NIGHT
    val isPerformance = lightingState.presentationMode == PresentationMode.PERFORMANCE
    val isShowroom = lightingState.presentationMode == PresentationMode.SHOWROOM

    val headlightAlpha by animateFloatAsState(
        targetValue = if (lightingState.frontHeadlightsOn || lightsActive) (0.72f * lightingState.intensity) else 0f,
        animationSpec = tween(550, easing = FastOutSlowInEasing),
        label = "headlight_beam_alpha"
    )
    val rearBeamAlpha by animateFloatAsState(
        targetValue = if (lightingState.rearLightsOn && lightingState.rearBeamOn) (0.85f * lightingState.intensity) else 0f,
        animationSpec = tween(550, easing = FastOutSlowInEasing),
        label = "rear_beam_alpha"
    )
    val ambientAlpha by animateFloatAsState(
        targetValue = if (lightingState.ambientLightingOn) {
            (if (isPerformance) 0.55f else 0.36f) * lightingState.intensity
        } else 0.08f,
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "ambient_glow_alpha"
    )
    val ambientColor by animateColorAsState(
        targetValue = Color(lightingState.colorOption.colorHex),
        animationSpec = tween(500),
        label = "ambient_color_anim"
    )

    val engineActive = engineState == EngineStartState.ENGINE_STARTING || engineState == EngineStartState.ENGINE_RUNNING
    val infiniteTransition = rememberInfiniteTransition(label = "showroom_effects")
    val enginePulse by infiniteTransition.animateFloat(
        initialValue = 0.75f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (engineState == EngineStartState.ENGINE_STARTING) 450 else 1350, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "engine_pulse_anim"
    )
    val particleDrift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(7500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle_drift_anim"
    )

    val effectivePulse = if (engineActive) enginePulse else 1f
    val borderColor = if (isPerformance || beaconActive) {
        BloodRed.copy(alpha = 0.78f)
    } else if (lightingState.frontHeadlightsOn || lightsActive) {
        ambientColor.copy(alpha = 0.55f)
    } else {
        palette.border
    }

    val studioTopColor = if (isNight) PureBlack else Color(0xFF232830)
    val studioBottomColor = if (isNight) palette.surface else Color(0xFF181C22)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(Brush.verticalGradient(colors = listOf(studioTopColor, palette.background, studioBottomColor)))
            .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(26.dp))
            .clickable(onClick = onOpenGarage)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 14.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.vehicle_model),
                        style = MaterialTheme.typography.titleMedium.copy(
                            letterSpacing = 1.6.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = TitaniumWhite
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${stringResource(R.string.vehicle_edition)} • ${stringResource(lightingState.presentationMode.labelRes)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TitaniumSilver
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DarkCrimson.copy(alpha = 0.48f))
                            .border(1.dp, palette.accent.copy(alpha = 0.65f), RoundedCornerShape(50))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.demo_data_badge),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = TitaniumWhite
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(if (isConnected) EmeraldOptimal else BloodRed)
                        )
                        Text(
                            text = if (isConnected) {
                                "${stringResource(R.string.health_summary_label)} $healthPercent%"
                            } else {
                                stringResource(R.string.status_disconnected)
                            },
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = TitaniumSilver
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            AnimatedVisibility(
                visible = appeared,
                enter = fadeIn(tween(650, easing = FastOutSlowInEasing))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f),
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedContent(
                        targetState = activeAngle,
                        transitionSpec = { fadeIn(tween(350)) togetherWith fadeOut(tween(250)) },
                        label = "hero_angle_switch"
                    ) { angle ->
                        Image(
                            painter = painterResource(id = angle.drawableRes),
                            contentDescription = stringResource(R.string.vehicle_model),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    // Layered 3D-style lighting, beams, engine pulse, and ambient particles
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height

                        // Studio vignette / Day-Showroom contrast
                        val topAlpha = if (isNight) 0.52f else 0.16f
                        val bottomAlpha = if (isNight) 0.88f else 0.65f
                        drawRect(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    ObsidianBlack.copy(alpha = topAlpha),
                                    if (isShowroom) TitaniumWhite.copy(alpha = 0.06f) else Color.Transparent,
                                    Color.Transparent,
                                    palette.surface.copy(alpha = bottomAlpha)
                                )
                            )
                        )

                        // Ambient floor reflection + Engine Pulse
                        val glowColor = if (isPerformance) BloodRed else ambientColor
                        drawOval(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    glowColor.copy(alpha = (ambientAlpha * effectivePulse).coerceIn(0f, 0.85f)),
                                    DarkCrimson.copy(alpha = (ambientAlpha * 0.45f * effectivePulse).coerceIn(0f, 0.5f)),
                                    Color.Transparent
                                ),
                                center = Offset(w * 0.50f, h * 0.88f),
                                radius = w * 0.48f
                            ),
                            topLeft = Offset(w * 0.04f, h * 0.70f),
                            size = Size(w * 0.92f, h * 0.32f)
                        )

                        // Simulated Front Headlight Volumetric Beams (Front or Aero angle)
                        if (headlightAlpha > 0.02f && (activeAngle == VehicleGalleryView.FRONT || activeAngle == VehicleGalleryView.SIDE)) {
                            val beamCenters = if (activeAngle == VehicleGalleryView.FRONT) {
                                listOf(Offset(w * 0.27f, h * 0.58f), Offset(w * 0.71f, h * 0.58f))
                            } else {
                                listOf(Offset(w * 0.22f, h * 0.62f))
                            }
                            beamCenters.forEach { origin ->
                                val beamPath = Path().apply {
                                    moveTo(origin.x - w * 0.02f, origin.y)
                                    lineTo(origin.x + w * 0.02f, origin.y)
                                    lineTo(origin.x + w * 0.13f, h * 0.98f)
                                    lineTo(origin.x - w * 0.13f, h * 0.98f)
                                    close()
                                }
                                drawPath(
                                    path = beamPath,
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            TitaniumWhite.copy(alpha = 0.38f * headlightAlpha),
                                            Color.Transparent
                                        ),
                                        startY = origin.y,
                                        endY = h * 0.98f
                                    )
                                )
                            }
                        }

                        // Simulated Red Rear Light Beam (Rear angle or subtle rear horizon glow)
                        if (rearBeamAlpha > 0.02f && activeAngle == VehicleGalleryView.REAR) {
                            drawRect(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color(0xFFFF1A35).copy(alpha = 0.55f * rearBeamAlpha),
                                        Color(0xFFFF1A35).copy(alpha = 0.55f * rearBeamAlpha),
                                        Color.Transparent
                                    )
                                ),
                                topLeft = Offset(w * 0.16f, h * 0.42f),
                                size = Size(w * 0.68f, h * 0.05f)
                            )
                        }

                        // Subtle Ambient Floating Particles (10 deterministic motes)
                        for (i in 0 until 10) {
                            val px = w * (((i * 0.137f + particleDrift * (0.08f + (i % 3) * 0.03f)) % 1f))
                            val py = h * (0.18f + ((i * 0.19f + particleDrift * 0.25f) % 0.65f))
                            val pAlpha = (0.14f + (i % 4) * 0.05f) * (if (isNight) 1f else 0.55f)
                            drawCircle(
                                color = if (i % 3 == 0) BloodRed.copy(alpha = pAlpha) else TitaniumWhite.copy(alpha = pAlpha),
                                radius = (1.2f + (i % 2) * 0.9f).dp.toPx(),
                                center = Offset(px, py)
                            )
                        }

                        if (beaconActive) {
                            drawCircle(
                                color = BloodRed.copy(alpha = 0.78f),
                                radius = w * 0.15f,
                                center = Offset(w * 0.50f, h * 0.54f),
                                style = Stroke(width = 3.5f)
                            )
                        }
                    }
                }
            }

            // Quick angle selector pills right on the 3D-style showroom card
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    VehicleGalleryView.FRONT,
                    VehicleGalleryView.REAR,
                    VehicleGalleryView.SIDE
                ).forEach { angle ->
                    val selected = activeAngle == angle
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (selected) palette.accent else palette.background.copy(alpha = 0.75f))
                            .border(1.dp, if (selected) palette.accent else palette.border, RoundedCornerShape(50))
                            .clickable { activeAngle = angle }
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = stringResource(angle.labelRes),
                            style = MaterialTheme.typography.labelSmall,
                            color = TitaniumWhite
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.demo_disclaimer),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = TitaniumSilver.copy(alpha = 0.78f)
                )

                if (engineActive) {
                    Text(
                        text = stringResource(R.string.engine_pulse_active),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = TitaniumWhite
                    )
                }
            }
        }
    }
}
