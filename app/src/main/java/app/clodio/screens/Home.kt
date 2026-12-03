package app.clodio.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import app.clodio.alarm.AlarmList
import app.clodio.Constants.Home
import app.clodio.Constants.Routes.ALARM_EDITOR
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import app.clodio.Constants
import app.clodio.Constants.Routes.SETTINGS

@Composable
fun Home(appController: NavController) {
    Scaffold(
        modifier = Modifier.fillMaxSize().background(color=Home.COLOR),
        topBar = {
            TopBar(appController)
        },
        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color=Home.COLOR)
                    .padding(paddingValues=innerPadding),
                contentAlignment = Alignment.TopStart
            ) {
                AlarmList(appController)
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(appController: NavController) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Home.COLOR
        ),
        title = {},
        actions = {
            IconButton(
                onClick = {
                    appController.navigate(route=SETTINGS)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = Constants.PRIMARY_TEXT_COLOR
                )
            }

            IconButton(
                onClick = {
                    appController.navigate(route=ALARM_EDITOR)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add New Alarm",
                    tint = Constants.PRIMARY_TEXT_COLOR
                )
            }
        },
    )
}