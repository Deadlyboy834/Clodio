package app.clodio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import app.clodio.Constants.Routes.ALARM_EDITOR
import app.clodio.Constants.Routes.HOME
import app.clodio.Constants.Routes.SETTINGS
import app.clodio.screens.AlarmEditor
import app.clodio.screens.Home
import app.clodio.screens.Settings

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            App()
        }
    }
}

@Composable
fun App() {
    val appController = rememberNavController()

    NavHost(
        navController = appController,
        startDestination = HOME
    ) {
        composable(route=HOME) {
            Home(appController)
        }

        composable(route=ALARM_EDITOR) {
            AlarmEditor()
        }

        composable(route=SETTINGS) {
            Settings()
        }
    }
}