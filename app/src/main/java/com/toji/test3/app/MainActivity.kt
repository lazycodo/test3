
package com.example.clock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.isSystemInDarkTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ClockTheme {
                ClockApp()
            }
        }
    }
}

@Composable
fun ClockTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    val context = LocalContext.current

    val colors = if (android.os.Build.VERSION.SDK_INT >= 31) {
        if (dark) dynamicDarkColorScheme(context)
        else dynamicLightColorScheme(context)
    } else {
        if (dark) darkColorScheme()
        else lightColorScheme()
    }

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}

@Composable
fun ClockApp() {
    var currentTime by remember { mutableStateOf(Date()) }
    var use24Hour by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = Date()
            delay(1000L)
        }
    }

    val timeFormat = if (use24Hour) "HH:mm:ss" else "hh:mm:ss"
    val time = SimpleDateFormat(timeFormat, Locale.getDefault())
        .format(currentTime)

    val amPm = SimpleDateFormat("a", Locale.getDefault())
        .format(currentTime)

    val date = SimpleDateFormat(
        "EEEE, MMMM dd, yyyy",
        Locale.getDefault()
    ).format(currentTime)

    val colors = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Clock",
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp
                    )
                },
                actions = {
                    TextButton(
                        onClick = { use24Hour = !use24Hour }
                    ) {
                        Text(if (use24Hour) "24H" else "12H")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Text("◷", fontSize = 23.sp) },
                    label = { Text("Clock") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Text("◉", fontSize = 23.sp) },
                    label = { Text("Alarm") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Text("⏱", fontSize = 23.sp) },
                    label = { Text("Stopwatch") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Text("⌛", fontSize = 23.sp) },
                    label = { Text("Timer") }
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "YOUR TIME",
                style = MaterialTheme.typography.labelLarge,
                color = colors.primary,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(36.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colors.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 42.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = time,
                        fontSize = 52.sp,
                        fontWeight = FontWeight.Light,
                        color = colors.onPrimaryContainer,
                        textAlign = TextAlign.Center,
                        letterSpacing = (-2).sp,
                        maxLines = 1
                    )

                    if (!use24Hour) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = amPm,
                            fontSize = 18.sp,
                            color = colors.onPrimaryContainer
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    Box(
                        modifier = Modifier
                            .width(65.dp)
                            .height(5.dp)
                            .clip(CircleShape)
                            .background(colors.primary)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colors.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Text(
                        "TODAY",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.primary,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = date,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colors.surfaceContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(colors.secondaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("◷", fontSize = 25.sp)
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            "Digital Clock",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Your device local time",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
