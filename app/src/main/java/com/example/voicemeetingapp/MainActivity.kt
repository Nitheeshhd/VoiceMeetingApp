package com.example.voicemeetingapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Request microphone permission
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                1
            )
        }

        setContent {

            var screen by remember { mutableStateOf("dashboard") }

            when (screen) {

                "dashboard" -> {
                    DashboardScreen(
                        onRecordClick = { screen = "recording" }
                    )
                }

                "recording" -> {
                    RecordingScreen(
                        onStopRecording = { screen = "summary" }
                    )
                }

                "summary" -> {
                    SummaryScreen()
                }
            }
        }
    }
}

@Composable
fun DashboardScreen(onRecordClick: () -> Unit) {

    val meetings = listOf(
        "Team Meeting - Today",
        "Project Discussion - Yesterday",
        "Client Call - Last Week"
    )

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onRecordClick() }
            ) {
                Icon(
                    imageVector = Icons.Default.Mic,
                    contentDescription = "Record"
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Voice Meeting Notes",
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(meetings) { meeting ->
                    MeetingCard(title = meeting)
                }
            }
        }
    }
}

@Composable
fun MeetingCard(title: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(16.dp)
        )
    }
}