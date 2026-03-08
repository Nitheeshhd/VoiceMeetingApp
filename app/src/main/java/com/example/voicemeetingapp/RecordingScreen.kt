package com.example.voicemeetingapp

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun RecordingScreen(onStopRecording: () -> Unit) {

    val context = LocalContext.current

    var seconds by remember { mutableIntStateOf(0) }
    var recording by remember { mutableStateOf(true) }

    LaunchedEffect(recording) {

        if (recording) {

            val intent = Intent(context, RecordingService::class.java)
            context.startService(intent)

            while (recording) {
                delay(1000)
                seconds++
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Recording...",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "$seconds sec",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {

                recording = false

                val intent = Intent(context, RecordingService::class.java)
                context.stopService(intent)

                onStopRecording()

            }
        ) {
            Text("Stop Recording")
        }
    }
}