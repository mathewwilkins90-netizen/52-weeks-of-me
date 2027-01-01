
package com.weeksofme.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Teal = Color(0xFF087F8C)
private val Pale = Color(0xFFEAF7F6)
private val Ink = Color(0xFF173B40)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                WellbeingApp()
            }
        }
    }
}

@Composable
fun WellbeingApp() {
    var selectedTab by remember { mutableStateOf("Today") }
    var water by remember { mutableIntStateOf(0) }
    var movement by remember { mutableStateOf(false) }
    var sleep by remember { mutableStateOf(false) }
    var mood by remember { mutableStateOf("Good") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Pale
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                "52 WEEKS OF ME",
                color = Teal,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "Your year. Your journey.",
                color = Ink,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Small steps, meaningful progress.",
                color = Color.Gray,
                fontSize = 15.sp
            )

            Spacer(Modifier.height(24.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Teal
                ),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(22.dp)) {
                    Text("YOUR 52-WEEK JOURNEY", color = Color.White)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Week 1 of 52",
                        color = Color.White,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "A fresh start begins with today.",
                        color = Color.White
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            Text(
                "Today's wellbeing",
                color = Ink,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("Daily check-in", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Movement")
                        Spacer(Modifier.weight(1f))
                        Checkbox(
                            checked = movement,
                            onCheckedChange = { movement = it }
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Restful sleep")
                        Spacer(Modifier.weight(1f))
                        Checkbox(
                            checked = sleep,
                            onCheckedChange = { sleep = it }
                        )
                    }

                    Divider()

                    Spacer(Modifier.height(12.dp))
                    Text("Water check-in", fontWeight = FontWeight.Bold)
                    Text("$water glasses")

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = { if (water > 0) water-- },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Teal
                            )
                        ) { Text("−") }

                        Spacer(Modifier.width(12.dp))

                        Button(
                            onClick = { water++ },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Teal
                            )
                        ) { Text("+") }
                    }

                    Spacer(Modifier.height(12.dp))
                    Text("How are you feeling?", fontWeight = FontWeight.Bold)

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Low", "Okay", "Good", "Great").forEach {
                            FilterChip(
                                selected = mood == it,
                                onClick = { mood = it },
                                label = { Text(it) }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            Text(
                "Your progress",
                color = Ink,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("Today's completed habits")
                    Text(
                        "${listOf(movement, sleep).count { it }} of 2",
                        color = Teal,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Every positive step counts.",
                        color = Color.Gray
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "More features coming next",
                color = Ink,
                fontWeight = FontWeight.Bold
            )
            Text(
                "52-week calendar • Progress graphs • Monthly reports • Yearly review",
                color = Color.Gray
            )
        }
    }
}
