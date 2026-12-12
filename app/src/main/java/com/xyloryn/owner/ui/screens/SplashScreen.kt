package com.xyloryn.owner.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xyloryn.owner.R
import com.xyloryn.owner.ui.components.XylorynEmblem
import com.xyloryn.owner.ui.theme.BloodRed
import com.xyloryn.owner.ui.theme.DarkCrimson
import com.xyloryn.owner.ui.theme.ObsidianBlack
import com.xyloryn.owner.ui.theme.TitaniumSilver
import com.xyloryn.owner.ui.theme.TitaniumWhite
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Ultimate Cinematic V4+ Startup Experience:
 * 1. Deep Obsidian Black background
 * 2. Gradual metallic titanium XYLORYN logo reveal
 * 3. Two thin Blood Red luminous lines tracing continuously around the screen borders
 * 4. XYLORYN SUPER EDITION SP silhouette/studio reveal
 * 5. Optional Skip pill after main logo animation completes
 */
@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.90f) }
    val redIllumination = remember { Animatable(0f) }
    var showPerimeterTrails by remember { mutableStateOf(false) }
    var showVehicleReveal by remember { mutableStateOf(false) }
    var showSkipOption by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }

    val finishOnce: () -> Unit = {
        if (!finished) {
            finished = true
            onFinished()
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "splash_border_trails")
    val trailProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "border_trail_progress"
    )

    LaunchedEffect(Unit) {
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(900, easing = FastOutSlowInEasing))
        }
        launch {
            logoScale.animateTo(1f, animationSpec = tween(1200, easing = FastOutSlowInEasing))
        }
        delay(420L)
        showPerimeterTrails = true
        redIllumination.animateTo(0.90f, animationSpec = tween(900, easing = FastOutSlowInEasing))
        showVehicleReveal = true
        showSkipOption = true
        delay(1850L)
        finishOnce()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .statusBarsPadding()
    ) {
        // Two thin Blood Red luminous lines moving continuously around the screen borders
        Canvas(modifier = Modifier.fillMaxSize()) {
            val glow = redIllumination.value
            if (glow > 0.01f) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            BloodRed.copy(alpha = 0.22f * glow),
                            DarkCrimson.copy(alpha = 0.09f * glow),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.5f, size.height * 0.36f),
                        radius = size.minDimension * 0.65f
                    ),
                    center = Offset(size.width * 0.5f, size.height * 0.36f),
                    radius = size.minDimension * 0.65f
                )
            }

            if (showPerimeterTrails && glow > 0.05f) {
                val inset = 10.dp.toPx()
                val corner = 26.dp.toPx()
                val borderPath = Path().apply {
                    addRoundRect(
                        RoundRect(
                            left = inset,
                            top = inset,
                            right = size.width - inset,
                            bottom = size.height - inset,
                            cornerRadius = CornerRadius(corner, corner)
                        )
                    )
                }
                val measure = PathMeasure().apply { setPath(borderPath, false) }
                val totalLen = measure.length
                if (totalLen > 0f) {
                    val segLen = totalLen * 0.14f
                    val starts = listOf(trailProgress * totalLen, ((trailProgress + 0.5f) % 1f) * totalLen)
                    starts.forEach { start ->
                        val end = start + segLen
                        val segment = Path()
                        if (end <= totalLen) {
                            measure.getSegment(start, end, segment, true)
                        } else {
                            measure.getSegment(start, totalLen, segment, true)
                            measure.getSegment(0f, end - totalLen, segment, true)
                        }
                        // Soft outer red glow
                        drawPath(
                            path = segment,
                            color = BloodRed.copy(alpha = 0.28f * glow),
                            style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                        )
                        // Crisp thin luminous red core
                        drawPath(
                            path = segment,
                            color = Color(0xFFFF1E38).copy(alpha = 0.88f * glow),
                            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                }
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 28.dp)
                .graphicsLayer {
                    alpha = logoAlpha.value
                    scaleX = logoScale.value
                    scaleY = logoScale.value
                }
        ) {
            XylorynEmblem(
                size = 106.dp,
                redIllumination = redIllumination.value
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = stringResource(R.string.brand_name),
                color = TitaniumWhite,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 9.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(R.string.vehicle_model),
                color = TitaniumSilver,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.6.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.brand_slogan),
                color = TitaniumSilver.copy(alpha = 0.68f),
                fontSize = 10.sp,
                letterSpacing = 2.4.sp
            )

            Spacer(modifier = Modifier.height(26.dp))

            AnimatedVisibility(
                visible = showVehicleReveal,
                enter = fadeIn(tween(850, easing = FastOutSlowInEasing))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(22.dp))
                        .border(1.dp, BloodRed.copy(alpha = 0.35f), RoundedCornerShape(22.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.xyloryn_front),
                        contentDescription = stringResource(R.string.vehicle_model),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        ObsidianBlack.copy(alpha = 0.35f),
                                        Color.Transparent,
                                        ObsidianBlack.copy(alpha = 0.80f)
                                    )
                                )
                            )
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = showSkipOption,
            enter = fadeIn(tween(400)),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 36.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xAA151719))
                    .border(1.dp, TitaniumSilver.copy(alpha = 0.35f), RoundedCornerShape(50))
                    .clickable { finishOnce() }
                    .padding(horizontal = 18.dp, vertical = 8.dp)
            ) {
                Text(
                    text = stringResource(R.string.splash_skip),
                    color = TitaniumWhite,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
