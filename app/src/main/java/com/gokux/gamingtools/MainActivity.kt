package com.gokux.gamingtools

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val GokuRed = Color(0xFFFF3048)
private val Panel = Color(0xFF171216)
private val Muted = Color(0xFFB7AEB2)
private val Background = Color(0xFF09090B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GokuXApp() }
    }
}

private data class SensitivityProfile(
    val id: Int,
    val name: String,
    val general: String,
    val redDot: String,
    val scope2x: String,
    val scope4x: String
)

@Composable
private fun GokuXApp() {
    val profiles = remember {
        mutableStateListOf(
            SensitivityProfile(1, "Balanced", "95", "90", "85", "80"),
            SensitivityProfile(2, "Precision", "88", "82", "78", "72")
        )
    }
    var selectedTab by rememberSaveable { mutableStateOf(0) }
    var showAddDialog by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = GokuRed,
            secondary = Color(0xFFFF7888),
            background = Background,
            surface = Panel,
            onPrimary = Color.White,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Background,
            floatingActionButton = {
                if (selectedTab == 1) {
                    FloatingActionButton(
                        onClick = { showAddDialog = true },
                        containerColor = GokuRed,
                        contentColor = Color.White
                    ) { Icon(Icons.Default.Add, contentDescription = "Add profile") }
                }
            },
            bottomBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Panel)
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    TabButton("Home", selectedTab == 0) { selectedTab = 0 }
                    TabButton("Profiles", selectedTab == 1) { selectedTab = 1 }
                    TabButton("Practice", selectedTab == 2) { selectedTab = 2 }
                }
            }
        ) { padding ->
            when (selectedTab) {
                0 -> HomeScreen(Modifier.padding(padding), profiles.size)
                1 -> ProfilesScreen(
                    modifier = Modifier.padding(padding),
                    profiles = profiles,
                    onDelete = { id -> profiles.removeAll { it.id == id } }
                )
                else -> PracticeScreen(Modifier.padding(padding))
            }
        }

        if (showAddDialog) {
            AddProfileDialog(
                onDismiss = { showAddDialog = false },
                onSave = { name, general, redDot, scope2x, scope4x ->
                    val nextId = (profiles.maxOfOrNull { it.id } ?: 0) + 1
                    profiles.add(
                        SensitivityProfile(nextId, name, general, redDot, scope2x, scope4x)
                    )
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
private fun TabButton(label: String, selected: Boolean, onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Text(
            label,
            color = if (selected) GokuRed else Muted,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun HomeScreen(modifier: Modifier, profileCount: Int) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("GokuX", color = GokuRed, fontSize = 32.sp, fontWeight = FontWeight.Black)
            Text("GAMING TOOLKIT", color = Muted, letterSpacing = 3.sp, fontSize = 11.sp)
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Gamepad, contentDescription = null, tint = GokuRed)
                        Text("  YOUR GAMING HUB", color = Muted, fontSize = 12.sp)
                    }
                    Text("Play smarter.\nTrain consistently.", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                    Text("Keep your settings and practice routine organized.", color = Muted)
                    Divider(color = Color(0xFF3A2930))
                    Text("$profileCount saved sensitivity profiles", color = GokuRed, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        item { FeatureCard("Sensitivity profiles", "Save and organize your own control settings.", Icons.Default.Bolt) }
        item { FeatureCard("Practice tracker", "Use a simple session timer to structure practice.", Icons.Default.Timer) }
        item {
            Text(
                "Note: GokuX does not modify games, inject code, or guarantee higher FPS. It helps organize your personal settings and practice.",
                color = Muted,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = GokuRed, modifier = Modifier.size(28.dp))
            Column(Modifier.padding(start = 14.dp)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(description, color = Muted, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun ProfilesScreen(
    modifier: Modifier,
    profiles: List<SensitivityProfile>,
    onDelete: (Int) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("MY PROFILES", color = GokuRed, fontSize = 25.sp, fontWeight = FontWeight.Black)
            Text("Personal settings saved in this session.", color = Muted, fontSize = 12.sp)
        }
        if (profiles.isEmpty()) {
            item { Text("No profiles yet. Tap + to create one.", color = Muted) }
        }
        items(profiles, key = { it.id }) { profile ->
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(profile.name, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        TextButton(onClick = { onDelete(profile.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete profile", tint = GokuRed)
                        }
                    }
                    Divider(color = Color(0xFF3A2930))
                    ProfileValue("General", profile.general)
                    ProfileValue("Red Dot", profile.redDot)
                    ProfileValue("2x Scope", profile.scope2x)
                    ProfileValue("4x Scope", profile.scope4x)
                }
            }
        }
    }
}

@Composable
private fun ProfileValue(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 13.sp)
        Text(value, color = GokuRed, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AddProfileDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var general by remember { mutableStateOf("90") }
    var redDot by remember { mutableStateOf("85") }
    var scope2x by remember { mutableStateOf("80") }
    var scope4x by remember { mutableStateOf("75") }
    val valid = name.isNotBlank() && listOf(general, redDot, scope2x, scope4x).all {
        it.toIntOrNull()?.let { number -> number in 0..200 } == true
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New sensitivity profile") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(name, { name = it }, label = { Text("Profile name") }, singleLine = true)
                NumberField("General", general) { general = it }
                NumberField("Red Dot", redDot) { redDot = it }
                NumberField("2x Scope", scope2x) { scope2x = it }
                NumberField("4x Scope", scope4x) { scope4x = it }
                Text("Enter values from 0 to 200.", color = Muted, fontSize = 11.sp)
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(name.trim(), general, redDot, scope2x, scope4x) },
                enabled = valid,
                colors = ButtonDefaults.buttonColors(containerColor = GokuRed)
            ) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        containerColor = Panel
    )
}

@Composable
private fun NumberField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = { if (it.length <= 3 && (it.isEmpty() || it.all(Char::isDigit))) onValueChange(it) },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun PracticeScreen(modifier: Modifier) {
    var minutes by rememberSaveable { mutableStateOf("15") }
    var remaining by rememberSaveable { mutableIntStateOf(15 * 60) }
    var running by rememberSaveable { mutableStateOf(false) }
    // This screen is a simple manual session tracker; it intentionally avoids background timers.
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("PRACTICE TRACKER", color = GokuRed, fontSize = 25.sp, fontWeight = FontWeight.Black)
        Text("Set a session length and track your practice.", color = Muted)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
            Column(
                Modifier.fillMaxWidth().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Icon(Icons.Default.Timer, contentDescription = null, tint = GokuRed, modifier = Modifier.size(38.dp))
                Text("%02d:%02d".format(remaining / 60, remaining % 60), fontSize = 42.sp, fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = minutes,
                    onValueChange = { if (it.length <= 3 && (it.isEmpty() || it.all(Char::isDigit))) minutes = it },
                    label = { Text("Session minutes (1–180)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                Button(
                    onClick = {
                        val value = minutes.toIntOrNull()?.coerceIn(1, 180) ?: 15
                        minutes = value.toString()
                        remaining = value * 60
                        running = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GokuRed)
                ) { Text("Set session") }
                Text(
                    if (running) "Session marked as running" else "Ready when you are",
                    color = Muted,
                    fontSize = 12.sp
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { running = !running },
                        colors = ButtonDefaults.buttonColors(containerColor = GokuRed)
                    ) { Text(if (running) "Pause" else "Start") }
                    TextButton(onClick = {
                        remaining = (minutes.toIntOrNull()?.coerceIn(1, 180) ?: 15) * 60
                        running = false
                    }) { Text("Reset") }
                }
                Text("This starter version does not run a ticking background countdown.", color = Muted, fontSize = 11.sp)
            }
        }
        FeatureCard("Training tip", "Choose one skill to focus on per session, then record what you learned.", Icons.Default.CheckCircle)
    }
}
