package simons.baumbestimmung.project



import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController




@Composable
fun AppNavigation () {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable("main") {
            MainMenuScreen(navController)
        }

        composable("identification") {
            IdentificationScreen(navController)

        }

        composable("tutorial") {
            TutorialScreen(navController)
        }
    }
}
