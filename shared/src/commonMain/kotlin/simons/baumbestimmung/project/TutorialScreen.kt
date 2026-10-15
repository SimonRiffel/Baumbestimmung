package simons.baumbestimmung.project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun TutorialScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
    ) {
        Text("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. Lorem ipsum dolor sit amet,")
        TutorialToMainNavigation(navController)
    }
    }

@Composable
@Preview
fun TutorialScreenPreview() {
    TutorialScreen(navController = rememberNavController())
}

@Composable
fun TutorialToMainNavigation(
    navController: NavController)
{
    Button(
        border = BorderStroke(2.dp, Color.Black),
        onClick = {navController.navigate("main")}
    ) {
        Text("zurück zum Hauptmenü")
    }
}
