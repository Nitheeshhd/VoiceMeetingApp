package com.example.voicemeetingapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SummaryScreen() {

    val title = "Weekly Team Meeting"

    val summary =
        "The team discussed project deadlines and deployment planning. " +
                "Backend development is almost complete and UI improvements are needed."

    val actionItems = listOf(
        "Fix login bug",
        "Prepare demo for client",
        "Improve UI responsiveness"
    )

    val keyPoints = listOf(
        "Backend ready",
        "UI needs improvements",
        "Deployment next week"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {
            Text(title, fontSize = 26.sp)
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            Text("Summary", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(summary)
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            Text("Action Items", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(actionItems.size) {
            Text("• ${actionItems[it]}")
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
            Text("Key Points", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(keyPoints.size) {
            Text("• ${keyPoints[it]}")
        }
    }
}