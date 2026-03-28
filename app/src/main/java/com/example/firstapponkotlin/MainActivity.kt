package com.example.firstapponkotlin

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.firstapponkotlin.data.database.DatabaseInitializer
import com.example.firstapponkotlin.navigation.AppNavigation
import com.example.firstapponkotlin.navigation.MainAppScaffold
import com.example.firstapponkotlin.screens.LoginScreen
import com.example.firstapponkotlin.screens.SplashScreen
import com.example.firstapponkotlin.ui.theme.FirstAppOnKotlinTheme
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        lifecycleScope.launch {
            DatabaseInitializer.init(applicationContext)
        }

        setContent {
            FirstAppOnKotlinTheme {
                var showSplash by remember { mutableStateOf(true) }
                var isLoggedIn by remember { mutableStateOf(false) }
                var currentUserId by remember { mutableStateOf<Int?>(null) }
                var isAdmin by remember { mutableStateOf(false) }

                if (showSplash) {
                    SplashScreen(
                        onNextNavigate = {
                            showSplash = false
                        }
                    )
                } else if (!isLoggedIn) {
                    LoginScreen(
                        navController = rememberNavController(),
                        onLoginSuccess = { userId, admin ->
                            currentUserId = userId
                            isAdmin = admin
                            isLoggedIn = true
                        }
                    )
                } else {
                    val navController = rememberNavController()
                    MainAppScaffold(
                        navController = navController,
                        userId = currentUserId ?: 0,
                        isAdmin = isAdmin
                    )
                }
            }
        }
    }
}


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun LayoutConceptScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Основы верстки Jetpack Compose") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            item { SectionTitle("1. Box - наложение элементов") }
            item { BoxExample() }

            item { SectionTitle("2. Column - вертикальное расположение") }
            item { ColumnExample() }

            item { SectionTitle("3. Row - горизонтальное расположение") }
            item { RowExample() }

            item { SectionTitle("4. Modifier ") }
            item { ModifierExample() }

            item { SectionTitle("5. Surface ") }
            item { SurfaceExample() }


            item { SectionTitle("9. Scroll ") }
            item { ScrollExample() }


        }
    }

}


@Preview
@Composable
fun ScrollExample() {
    Column(
        Modifier
            .fillMaxWidth()
            .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp))
            .padding(8.dp),
    ) {
        Column(
            Modifier
                .height(100.dp)
                .verticalScroll(
                    rememberScrollState()
                )
                .background(Color.White, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            repeat(10) { it ->
                Text("Строка с каким-то очень длиннам текстом для нашего скролла ${it}")
            }
        }
        Row(
            Modifier
                .height(100.dp)
                .horizontalScroll(
                    rememberScrollState()
                )
                .background(Color.White, RoundedCornerShape(8.dp))
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            repeat(10) { it ->
                Card {
                    Text("Item ${it}")
                }
            }
        }
        val list = listOf<User>(
            User("Петя", 5, "petya@mail.ru"),
            User("Ваня", 7, "vanya@mail.ru"),
            User("Костя", 64, "kostya@mail.ru")
        )
        Spacer(Modifier.height(10.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items(list) {
                Card(
                    modifier = Modifier.size(150.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.LightGray
                    ),

                    ) {
                    Image(
                        painter = painterResource(R.drawable.em),
                        contentDescription = "icon",
                        modifier = Modifier
                            .size(50.dp)
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 10.dp)
                    )
                    Text(
                        text = it.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Text(
                        text = it.age.toString(),
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Text(
                        text = it.email,
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        }
    }
}

data class User(
    val name: String,
    val age: Int,
    val email: String
)


@Composable
fun SurfaceExample() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        tonalElevation = 8.dp,
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Surface с тенями", fontWeight = FontWeight.Bold)
            Text("Surface с тенями")

        }
    }
}

@Composable
fun ModifierExample() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Без модификаторов")
        Text(
            "C padding и background",
            modifier = Modifier
                .padding(8.dp)
                .background(Color.Green, RoundedCornerShape(4.dp))
                .padding(16.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .border(2.dp, Color.Blue, RoundedCornerShape(4.dp))
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Cyan)
        ) {
            Text("Border + Clip", Modifier.align(Alignment.Center))
        }
    }
}

@Composable
fun RowExample() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE3F2FD), RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Горизонтальная колонка", fontWeight = FontWeight.Bold)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE3F2FD), RoundedCornerShape(8.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            for (i in 1..3) {
                Item("Item ${i}")
            }
        }
    }
}

@Composable
fun ColumnExample() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE3F2FD), RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Вертикальная колнка", fontWeight = FontWeight.Bold)
        for (i in 1..3) {
            Item("Item ${i}")
        }
    }
}

@Composable
fun Item(text: String) {

    Card(
        Modifier.padding(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        Text(
            text,
            modifier = Modifier.padding(8.dp),
            textAlign = TextAlign.Center
        )
    }

}

@Preview
@Composable
fun BoxExample() {
    Box(
        Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color.Transparent, RoundedCornerShape(8.dp))
    ) {
        Image(
            painter = painterResource(R.drawable.em),
            contentDescription = "",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
        )
        Text(
            "Лежачий хомяк",
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.Center)
        )
        Card(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Red
            )
        ) {
            Text("New", modifier = Modifier.padding(4.dp), color = Color.White)
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Preview
@Composable
fun LayoutConceptScreenPreview() {
    LayoutConceptScreen()
}