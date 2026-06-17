package com.fitforge.app.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Pool
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material.icons.filled.SportsMartialArts
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.fitforge.app.ui.theme.DarkBackground
import com.fitforge.app.ui.theme.DarkSurface
import com.fitforge.app.ui.theme.DarkSurfaceVariant
import com.fitforge.app.ui.theme.GreenSuccess
import com.fitforge.app.ui.theme.OrangeDark
import com.fitforge.app.ui.theme.OrangePrimary
import com.fitforge.app.ui.theme.TextGray
import com.fitforge.app.ui.theme.TextWhite
import com.fitforge.app.ui.viewmodel.GymViewModel
import kotlinx.coroutines.delay

data class WorkoutOption(
    val name: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddVisitScreen(
    memberId: Int,
    viewModel: GymViewModel,
    onNavigateBack: () -> Unit
) {
    val workoutOptions = listOf(
        WorkoutOption("Weights", Icons.Default.FitnessCenter),
        WorkoutOption("Cardio", Icons.Default.DirectionsRun),
        WorkoutOption("Yoga", Icons.Default.SelfImprovement),
        WorkoutOption("Swimming", Icons.Default.Pool),
        WorkoutOption("Boxing", Icons.Default.SportsMartialArts),
        WorkoutOption("Gymnastics", Icons.Default.SportsGymnastics)
    )

    var selectedWorkout by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var workoutError by remember { mutableStateOf(false) }
    var durationError by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text("Check In", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkBackground,
                    titleContentColor = TextWhite,
                    navigationIconContentColor = TextWhite
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { -30 }
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(GreenSuccess, GreenSuccess.copy(alpha = 0.6f))
                                ),
                                shape = RoundedCornerShape(24.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.FitnessCenter,
                            contentDescription = null,
                            tint = TextWhite,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            }

            // Workout type selection
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500, delayMillis = 200)) + slideInVertically(tween(500, delayMillis = 200)) { 30 }
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Select Workout Type",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )
                    if (workoutError) {
                        Text(
                            text = "Please select a workout type",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        workoutOptions.forEach { option ->
                            WorkoutChip(
                                option = option,
                                isSelected = selectedWorkout == option.name,
                                onClick = {
                                    selectedWorkout = option.name
                                    workoutError = false
                                }
                            )
                        }
                    }
                }
            }

            // Duration input
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500, delayMillis = 350)) + slideInVertically(tween(500, delayMillis = 350)) { 30 }
            ) {
                OutlinedTextField(
                    value = duration,
                    onValueChange = {
                        duration = it.filter { c -> c.isDigit() }
                        durationError = false
                    },
                    label = { Text("Duration (minutes)") },
                    isError = durationError,
                    supportingText = if (durationError) {
                        { Text("Please enter duration") }
                    } else null,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = OrangePrimary,
                        unfocusedBorderColor = DarkSurfaceVariant,
                        focusedLabelColor = OrangePrimary,
                        unfocusedLabelColor = TextGray,
                        cursorColor = OrangePrimary,
                        focusedTextColor = TextWhite,
                        unfocusedTextColor = TextWhite,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        focusedContainerColor = DarkSurface,
                        unfocusedContainerColor = DarkSurface
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }

            // Points info
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500, delayMillis = 450)) + slideInVertically(tween(500, delayMillis = 450)) { 30 }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(OrangePrimary.copy(alpha = 0.1f))
                        .border(1.dp, OrangePrimary.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Text(
                        text = "💪 You'll earn 10 points for this visit!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrangePrimary,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Check-in button
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500, delayMillis = 550)) + slideInVertically(tween(500, delayMillis = 550)) { 30 }
            ) {
                Button(
                    onClick = {
                        workoutError = selectedWorkout.isBlank()
                        durationError = duration.isBlank() || (duration.toIntOrNull() ?: 0) <= 0

                        if (!workoutError && !durationError) {
                            viewModel.checkIn(
                                memberId = memberId,
                                workoutType = selectedWorkout,
                                durationMinutes = duration.toInt()
                            )
                            onNavigateBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenSuccess)
                ) {
                    Text(
                        text = "Check In ✓",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun WorkoutChip(
    option: WorkoutOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (isSelected) OrangePrimary.copy(alpha = 0.2f) else DarkSurface
    val borderColor = if (isSelected) OrangePrimary else DarkSurfaceVariant
    val contentColor = if (isSelected) OrangePrimary else TextGray

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(1.5.dp, borderColor, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = option.icon,
                contentDescription = option.name,
                tint = contentColor,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = option.name,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}
