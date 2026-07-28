package com.example.ecora.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.ecora.navigation.BottomNavItem

@Composable
fun MainScreen() {

    var currentRoute by remember {
        mutableStateOf("home")
    }

    val navigationItems = listOf(

        BottomNavItem(
            title = "Inicio",
            icon = Icons.Default.Home,
            route = "home"
        ),

        BottomNavItem(
            title = "Test",
            icon = Icons.Default.QuestionMark,
            route = "test"
        ),

        BottomNavItem(
            title = "Perfil",
            icon = Icons.Default.Person,
            route = "profile"
        )
    )

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            when (currentRoute) {

                "home" -> HomeScreen(
                    onRegisterActivityClick = {
                        currentRoute = "register_activity"
                    }
                )

                "test" -> TestScreen()

                "profile" -> ProfileScreen()

                "activities" -> ActivitiesScreen()


                "register_activity" -> RegisterActivityScreen(
                    onBackClick = {
                        currentRoute = "home"
                    }
                )
            }
        }

        NavigationBar(
            modifier = Modifier.navigationBarsPadding()
        ) {

            navigationItems.forEach { item ->

                NavigationBarItem(

                    selected = currentRoute == item.route,

                    onClick = {
                        currentRoute = item.route
                    },

                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title
                        )
                    },

                    label = {
                        Text(item.title)
                    }
                )
            }
        }
    }
}