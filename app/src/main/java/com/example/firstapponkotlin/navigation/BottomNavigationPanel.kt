package com.example.firstapponkotlin.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapponkotlin.R

@Composable
fun BottomNavigationPanel(
    selectedItem: NavItem,
    onItemSelected: (NavItem) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.08f)
            .background(Color.Transparent),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2C3646)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        border = BorderStroke(
            width = 1.dp,
            color = Color.White
        ),
        shape = RoundedCornerShape(0.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFF4A16A0)),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ItemNav(
                item = NavItem.Home,
                selected = selectedItem == NavItem.Home,
                onClick = { onItemSelected(NavItem.Home) },
                icon = painterResource(R.drawable.home)
            )
            ItemNav(
                item = NavItem.NotePad,
                selected = selectedItem == NavItem.NotePad,
                onClick = { onItemSelected(NavItem.NotePad) },
                icon = painterResource(R.drawable.note)
            )
            ItemNav(
                item = NavItem.Gallery,
                selected = selectedItem == NavItem.Gallery,
                onClick = { onItemSelected(NavItem.Gallery) },
                icon = painterResource(R.drawable.gallery)
            )
            ItemNav(
                item = NavItem.Profile,
                selected = selectedItem == NavItem.Profile,
                onClick = { onItemSelected(NavItem.Profile) },
                icon = painterResource(R.drawable.profile)
            )
        }
    }
}


@Composable
fun ItemNav(
    item: NavItem,
    selected: Boolean,
    onClick: () -> Unit,
    icon: Painter
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .width(64.dp)
            .height(56.dp)
            .clip(shape = RoundedCornerShape(0.dp))
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .width(38.dp)
                    .height(4.dp)
                    .background(
                        color = Color(0xFF53C2C3)
                    )
            )
        } else {
            Spacer(Modifier.height(3.dp))
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            IconButton(
                onClick = { onClick() },
                modifier = Modifier
                    .size(48.dp)
                    .padding(top = 5.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    painter = icon,
                    contentDescription = item.title

                )
            }

        }
    }

}

@Preview
@Composable
fun BottomNavigationPanelPreview() {
    var selectedItem by remember { mutableStateOf<NavItem>(NavItem.Home) }
    Scaffold(
        bottomBar = {
            BottomNavigationPanel(
                selectedItem

            ) { selectedItem = it }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1E1E1E))
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Выбран: ${selectedItem.title}",
                color = Color.White,
                fontSize = 24.sp
            )
        }
    }

}
