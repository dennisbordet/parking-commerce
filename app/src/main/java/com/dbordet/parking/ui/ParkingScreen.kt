package com.dbordet.parking.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dbordet.parking.domain.ParkingAvailability
import com.dbordet.parking.ui.theme.Accent
import com.dbordet.parking.ui.theme.AvailableGreen
import com.dbordet.parking.ui.theme.CardBackground
import com.dbordet.parking.ui.theme.FullRed
import com.dbordet.parking.ui.theme.GaugeTrack
import com.dbordet.parking.ui.theme.LimitedOrange
import com.dbordet.parking.ui.theme.Night
import com.dbordet.parking.ui.theme.ParkingTheme
import com.dbordet.parking.ui.theme.Slate
import com.dbordet.parking.ui.theme.TextPrimary
import com.dbordet.parking.ui.theme.TextSecondary
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

private const val GAUGE_START_ANGLE = 135f
private const val GAUGE_SWEEP_ANGLE = 270f

private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm").withZone(ZoneId.systemDefault())

@Composable
fun ParkingScreen(
    state: ParkingUiState,
    onRefresh: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Slate, Night)))
            .systemBarsPadding()
            .padding(24.dp),
    ) {
        when (state) {
            ParkingUiState.Loading -> CircularProgressIndicator(
                color = Accent,
                modifier = Modifier.align(Alignment.Center),
            )

            is ParkingUiState.Success -> ParkingContent(
                availability = state.availability,
                onRefresh = onRefresh,
            )
        }
    }
}

@Composable
private fun ParkingContent(
    availability: ParkingAvailability,
    onRefresh: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ParkingHeader(address = availability.address)
        Spacer(modifier = Modifier.weight(1f))
        AvailabilityGauge(availability = availability)
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            StatCard(
                label = "Places d'exploitation",
                value = availability.totalPlaces.toString(),
                modifier = Modifier.weight(1f),
            )
            StatCard(
                label = "Taux d'occupation",
                value = "${((1 - availability.availabilityRatio) * 100).roundToInt()} %",
                modifier = Modifier.weight(1f),
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        UpdatedAt(updatedAt = availability.updatedAt)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onRefresh,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Night),
        ) {
            Text(text = "Actualiser", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ParkingHeader(address: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "PARKING",
            style = MaterialTheme.typography.labelMedium,
            color = Accent,
        )
        Text(
            text = "Commerce",
            style = MaterialTheme.typography.headlineLarge,
            color = TextPrimary,
        )
        Text(
            text = address,
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
        )
    }
}

@Composable
private fun AvailabilityGauge(availability: ParkingAvailability) {
    val progress by animateFloatAsState(
        targetValue = availability.availabilityRatio,
        animationSpec = tween(durationMillis = 1_000),
    )
    val color = availabilityColor(availability.availabilityRatio)

    Box(
        modifier = Modifier.size(260.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = Stroke(width = 22.dp.toPx(), cap = StrokeCap.Round)
            val inset = stroke.width / 2
            val arcSize = Size(size.width - stroke.width, size.height - stroke.width)
            drawArc(
                color = GaugeTrack,
                startAngle = GAUGE_START_ANGLE,
                sweepAngle = GAUGE_SWEEP_ANGLE,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = stroke,
            )
            drawArc(
                color = color,
                startAngle = GAUGE_START_ANGLE,
                sweepAngle = GAUGE_SWEEP_ANGLE * progress,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = stroke,
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = availability.availablePlaces.toString(),
                style = MaterialTheme.typography.displayLarge,
                color = TextPrimary,
            )
            Text(
                text = "places disponibles",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
            )
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(CardBackground)
            .padding(20.dp),
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
        )
    }
}

@Composable
private fun UpdatedAt(updatedAt: Instant) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(CardBackground)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(AvailableGreen),
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
            text = "Mis à jour à ${timeFormatter.format(updatedAt)}",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
        )
    }
}

private fun availabilityColor(ratio: Float): Color = when {
    ratio > 0.3f -> AvailableGreen
    ratio > 0.1f -> LimitedOrange
    else -> FullRed
}

@Preview
@Composable
private fun ParkingScreenPreview() {
    ParkingTheme {
        ParkingScreen(
            state = ParkingUiState.Success(
                ParkingAvailability(
                    address = "Place du Commerce",
                    totalPlaces = 406,
                    availablePlaces = 206,
                    updatedAt = Instant.now(),
                ),
            ),
            onRefresh = {},
        )
    }
}
