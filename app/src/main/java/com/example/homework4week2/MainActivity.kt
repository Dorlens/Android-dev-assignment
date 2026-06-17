package com.example.homework4week2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// T1
@Preview(showBackground = true)
@Composable
fun T1Preview() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Mercury",
                style = MaterialTheme.typography.titleLarge
            )
            Text("Closest to the Sun")
            Text("88-day year")
            Button(onClick = {}) {
                Text("Open")
            }
        }
    }
}

// T2 - 1:2:1 Ratio
@Preview(showBackground = true)
@Composable
fun RowWeightsPreview() {
    MaterialTheme {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("A") }
            Button(onClick = {}, modifier = Modifier.weight(2f)) { Text("B (wide)") }
            Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("C") }
        }
    }
}

// T2 Experiment
@Preview(showBackground = true)
@Composable
fun T2Preview() {
    MaterialTheme {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("A") }
            Button(onClick = {}) { Text("B (wide)") } // Weight removed
            Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("C") }
        }
    }
}

// T3
@Preview(showBackground = true)
@Composable
fun BoxLayeringPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(Color(0xFF22314A)),
            contentAlignment = Alignment.Center
        ) {
            Text("Featured planet", color = Color.White)
            Text(
                "NEW", 
                color = Color.Cyan,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
            )
            Text(
                "NEW", 
                color = Color.Yellow,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
            )
        }
    }
}

// T4
@Preview(showBackground = true)
@Composable
fun T4Preview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // A
            Text(
                "Hello A",
                modifier = Modifier
                    .background(Color(0xFF3DDC84))
                    .padding(16.dp)
            )

            // B
            Text(
                "Hello B",
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color(0xFF3DDC84))
            )
        }
    }
}

// T5
@Preview(showBackground = true)
@Composable
fun T5Preview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .padding(16.dp)
                .size(72.dp)
                .background(Color(0xFFB3E5FC)) // 1) fill FIRST (not clipped yet)
                .clip(RoundedCornerShape(16.dp)) // 2) clip AFTER background
                .border(2.dp, Color(0xFF0288D1), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("JP")
        }
    }
}

// T6
@Preview(showBackground = true)
@Composable
fun CardModifiersT6Preview() {
    MaterialTheme {
        Card(
            modifier = Modifier
                .fillMaxWidth()              // size-affecting (takes full width)
                .padding(16.dp)              // size-affecting (adds outer spacing)
                .shadow(8.dp, RoundedCornerShape(12.dp)) // draw-only (visual elevation effect)
                .alpha(0.9f),                // draw-only (affects transparency only)
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    "Olympus Mons",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("Tallest volcano in the solar system")
            }
        }
    }
}

// T7
@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    MaterialTheme {
        Counter()
    }
}

@Composable
fun Counter() {
    // remember survives recomposition; mutableStateOf makes changes trigger one
    var count by remember { mutableStateOf(0) }       // the single source of truth
    Column(modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Count: $count", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Button(onClick = { count++ }) { Text("Add one") }  // changing state -> recompose
    }
}

// T8
@Preview(showBackground = true)
@Composable
fun ToggleDemoPreview() {
    MaterialTheme {
        ToggleDemo()
    }
}

@Composable
fun ToggleDemo() {                                  // stateful: owns the state
    var on by remember { mutableStateOf(false) }
    Column {
        ToggleRow(checked = on, onCheckedChange = { on = it }) // state down, event up
        
        if (on) {
            Card(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    "Extra notification settings visible!",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun ToggleRow(checked: Boolean, onCheckedChange: (Boolean) -> Unit) { // stateless: reusable
    Row(
        verticalAlignment = Alignment.CenterVertically, 
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            if (checked) "Notifications: ON" else "Notifications: OFF",
            modifier = Modifier.weight(1f)
        )
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

// T9
@Preview(showBackground = true)
@Composable
fun NameFieldPreview() {
    MaterialTheme {
        NameField()
    }
}

@Composable
fun NameField() {
    var name by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },                // every keystroke updates state -> recompose
            label = { Text("Your name") },
            singleLine = true
        )
        Spacer(Modifier.height(8.dp))
        Text("Hello, ${name.ifBlank { "stranger" }} (${name.length} chars)")
    }
}

// T10 - Capstone: Interactive Planet Screen
data class Planet(val id: Int, val name: String, val description: String)

@Preview(showBackground = true)
@Composable
fun PlanetScreenPreview() {
    MaterialTheme {
        PlanetScreen()
    }
}

@Composable
fun PlanetScreen() {
    val planets = remember {
        listOf(
            Planet(1, "Mercury", "The smallest and innermost planet."),
            Planet(2, "Venus", "The hottest planet in our solar system."),
            Planet(3, "Earth", "Our home, the only known life-harboring planet."),
            Planet(4, "Mars", "The Red Planet, home to Olympus Mons."),
            Planet(5, "Jupiter", "The largest planet with the Great Red Spot."),
            Planet(6, "Saturn", "Famous for its magnificent ring system.")
        )
    }
    
    // State: Set of favorited planet IDs
    var favorites by remember { mutableStateOf(setOf<Int>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp) // Size-affecting modifier
    ) {
        // Banner Box (from T3)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .shadow(4.dp, RoundedCornerShape(8.dp)) // Draw-only modifier
                .background(Color(0xFF1A237E), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Solar System Explorer",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White
            )
            
            // Corner badge showing total favorites
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(Color.Red, RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${favorites.size}",
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp)) // Spacer

        HorizontalDivider(thickness = 2.dp, color = Color.Gray) // HorizontalDivider

        Spacer(modifier = Modifier.height(16.dp))

        // LazyColumn listing planets
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(planets) { planet ->
                PlanetRow(
                    planet = planet,
                    isFavorite = favorites.contains(planet.id),
                    onToggleFavorite = {
                        favorites = if (favorites.contains(planet.id)) {
                            favorites - planet.id
                        } else {
                            favorites + planet.id
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun PlanetRow(
    planet: Planet,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(0.95f), // Draw-only modifier
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = planet.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = planet.description,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            
            Button(
                onClick = onToggleFavorite,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFavorite) Color.Red else Color.LightGray,
                    contentColor = if (isFavorite) Color.White else Color.Black
                ),
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(if (isFavorite) "Fav" else "Add")
            }
        }
    }
}
