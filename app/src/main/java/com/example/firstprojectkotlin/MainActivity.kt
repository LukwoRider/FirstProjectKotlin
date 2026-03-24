package com.example.firstprojectkotlin

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstprojectkotlin.ui.theme.FirstProjectKotlinTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Switch
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.palette.graphics.Palette
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Slider
import androidx.compose.ui.draw.clip

@Composable
fun MeteoView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF81D4FA))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Valence", fontSize = 32.sp, color = Color.White
        )
        Spacer(modifier = Modifier.height(16.dp))
        Icon(
            imageVector = Icons.Default.WbSunny,
            contentDescription = "Soleil",
            tint = Color.Yellow,
            modifier = Modifier.size(50.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "22°C", fontSize = 40.sp, color = Color.White
        )
        Text(
            text = "Ensoleillé", fontSize = 20.sp, color = Color.White
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Vent : 10 km/h", color = Color.White)
            Text("Humidité : 60%", color = Color.White)
        }
    }
}

@Composable
fun ImageLegend() {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFCCC8C8))
            .padding(16.dp)
    ){
        Image(
            painter = painterResource(id = R.drawable.ecusson),
            contentDescription = "Ma belle image",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Text(
            text = "Écusson colector de la caserne des Sapeurs-Pompiers d'Etoile",
            fontSize = 12.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(top = 8.dp)
                .width(210.dp)
        )
    }
}


@Composable
fun ColorChoice(onColorSelected: (Color) -> Unit) {
    var selectedColor by remember { mutableStateOf(Color.White) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier.size(60.dp).background(selectedColor)
        )
        Spacer(modifier = Modifier.height(16.dp))
        val pickerSize = 100.dp
        Box(
            modifier = Modifier
                .size(pickerSize)
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        val xFraction = (offset.x / size.width).coerceIn(0f, 1f)
                        val yFraction = (offset.y / size.height).coerceIn(0f, 1f)
                        val hue = xFraction * 360f
                        val saturation = 1f - yFraction
                        val value = 1f
                        selectedColor = Color.hsv(hue, saturation, value)
                        onColorSelected(selectedColor)
                    }
                }
                .drawBehind {
                    val step = 2f
                    val w = size.width
                    val h = size.height
                    for (x in 0..w.toInt() step step.toInt()) {
                        for (y in 0..h.toInt() step step.toInt()) {
                            val hue = (x / w) * 360f
                            val saturation = 1f - (y / h)
                            val color = Color.hsv(hue, saturation, 1f)
                            drawRect(
                                color = color,
                                topLeft = Offset(x.toFloat(), y.toFloat()),
                                size = androidx.compose.ui.geometry.Size(step, step)
                            )
                        }
                    }
                }
        )
    }
}

@Composable
fun Search() {
    var query by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Rechercher") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Résultat : $query",
            fontSize = 18.sp
        )
    }
}

@Composable
fun UserPreferences() {
    var notificationsEnabled by remember { mutableStateOf(false) }
    var newsletterChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Activer notifications")
            Switch(
                checked = notificationsEnabled,
                onCheckedChange = { notificationsEnabled = it }
            )
            Text(if (notificationsEnabled) "ON" else "OFF")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Checkbox(
                checked = newsletterChecked,
                onCheckedChange = { newsletterChecked = it }
            )
            Text("Recevoir newsletter")
            Icon(
                imageVector = if (newsletterChecked) Icons.Default.Check else Icons.Default.Close,
                contentDescription = if (newsletterChecked) "Coché" else "Décoché",
                tint = if (newsletterChecked) Color.Green else Color.Red
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Tableau de bord") })
        },
        bottomBar = {
            BottomAppBar(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { /* Action Home */ }) {
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    }
                    Text("Home", modifier = Modifier.padding(start = 4.dp))
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { /* Action Profil */ }) {
                        Icon(Icons.Default.Person, contentDescription = "Profil")
                    }
                    Text("Profil", modifier = Modifier.padding(start = 4.dp))
                }
            }
        },
        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Bienvenue !", style = MaterialTheme.typography.headlineMedium)
            }
        }
    )
}

data class Task(val title: String, val description: String)

@Composable
fun TaskListScreen() {
    val tasks = remember {
        mutableStateListOf(
            Task("Tâche 1", "Description de la tâche 1"),
            Task("Tâche 2", "Description de la tâche 2"),
            Task("Tâche 3", "Description de la tâche 3"),
            Task("Tâche 4", "Description de la tâche 4"),
            Task("Tâche 5", "Description de la tâche 5")
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tasks) { task ->
            TaskCard(task = task)
        }
    }
}

@Composable
fun TaskCard(task: Task) {
    var completed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(task.description, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Button(
                onClick = { completed = !completed },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (completed) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (completed) "✔ Terminé" else "Terminé")
            }
        }
    }
}

@Composable
fun FruitListScreen() {
    val fruits = listOf("Pomme", "Banane", "Orange")

    var selectedFruit by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Choisissez un fruit :",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(fruits) { fruit ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedFruit = fruit
                        },
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Text(
                        text = fruit,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (selectedFruit.isNotEmpty()) {
            Text(
                text = "Vous avez choisi : $selectedFruit",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun ProductCard(
    productName: String,
    productPrice: String,
    productImageRes: Int
) {
    var isFavorite by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = productImageRes),
                    contentDescription = productName,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(MaterialTheme.shapes.medium)
                )

                // Icône "Favori" en haut à droite
                IconButton(
                    onClick = { isFavorite = !isFavorite },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.7f), shape = CircleShape)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = if (isFavorite) "Favori" else "Non favori",
                        tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = productName,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = productPrice,
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { /* Ajouter au panier */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ajouter au panier")
            }
        }
    }
}

@Composable
fun UserProfileScreen(
    profileImageRes: Int,
    userName: String,
    followers: Int,
    following: Int,
    posts: Int
) {
    var isFollowing by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = profileImageRes),
            contentDescription = "Photo de profil",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.Gray)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = userName,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "$followers", style = MaterialTheme.typography.titleMedium)
                Text(text = "Followers", fontSize = 14.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "$following", style = MaterialTheme.typography.titleMedium)
                Text(text = "Following", fontSize = 14.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "$posts", style = MaterialTheme.typography.titleMedium)
                Text(text = "Posts", fontSize = 14.sp, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { isFollowing = !isFollowing },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFollowing) Color.Gray else MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.fillMaxWidth(0.5f)
        ) {
            Text(if (isFollowing) "Suivi" else "Suivre")
        }
    }
}

@Composable
fun VolumeBrightnessScreen() {
    var volume by remember { mutableStateOf(50f) }
    var brightness by remember { mutableStateOf(50f) }
    var silentMode by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volume")
            Text("${volume.toInt()}%", style = MaterialTheme.typography.bodyLarge)
        }
        Slider(
            value = volume,
            onValueChange = { volume = it },
            valueRange = 0f..100f,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Luminosité")
            Text("${brightness.toInt()}%", style = MaterialTheme.typography.bodyLarge)
        }
        Slider(
            value = brightness,
            onValueChange = { brightness = it },
            valueRange = 0f..100f,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mode silencieux")
            Switch(
                checked = silentMode,
                onCheckedChange = { silentMode = it }
            )
        }
    }
}

data class DashboardItem(
    val title: String,
    val description: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiniDashboard(items: List<DashboardItem>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") }
            )
        },
        content = { innerPadding ->
            LazyColumn(
                contentPadding = innerPadding,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(items) { item ->
                    DashboardCard(item)
                }
            }
        }
    )
}

@Composable
fun DashboardCard(item: DashboardItem) {
    var isFavorite by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { isFavorite = !isFavorite },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFavorite) Color.Red else MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isFavorite) "Favori" else "Ajouter aux Favoris")
            }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstProjectKotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
//                        Greeting("Android")

//                        MaVueStatique()

//                        MeteoView()

//                        ImageLegend()

//                        ColorChoice(onColorSelected = {})

//                        Search()

//                        UserPreferences()

//                        DashboardScreen()

//                        TaskListScreen()

//                        FruitListScreen()

//                        ProductCard(
//                            productName = "Ecusson Collector",
//                            productPrice = "5,00 €",
//                            productImageRes = R.drawable.ecusson
//                        )

//                        UserProfileScreen(
//                            profileImageRes = R.drawable.ecusson,
//                            userName = "Matic Lyam",
//                            followers = 286,
//                            following = 189,
//                            posts = 7
//                        )

//                        VolumeBrightnessScreen()

                        val dashboardItems = listOf(
                            DashboardItem("Article 1", "Description de l'article 1", R.drawable.ecusson),
                            DashboardItem("Article 2", "Description de l'article 2", R.drawable.ecusson),
                            DashboardItem("Article 3", "Description de l'article 3", R.drawable.ecusson)
                        )

                        MiniDashboard(items = dashboardItems)
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    androidx.compose.material3.Text(
        text = "Hello $name comment vas-tu !",
        modifier = modifier
            .background(androidx.compose.ui.graphics.Color(0xFFFFF59D))
            .padding(16.dp)
    )
}