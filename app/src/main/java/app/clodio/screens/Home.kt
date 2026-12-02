package app.clodio.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import app.clodio.alarm.AlarmList
import app.clodio.Constants.Home

@Composable
fun Home(appController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize().background(color=Home.COLOR),
        contentAlignment = Alignment.TopStart
    ) {
        AlarmList(appController)
    }
}