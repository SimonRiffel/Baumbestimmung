package simons.baumbestimmung.project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ListItemDefaults.verticalAlignment
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@Composable
fun MainMenuScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier
            .background(Color.White)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        MainToIdentificationNavigation(navController)
        MainToTutorialNavigation(navController)
        MainToTutorialLibraryNavigation(navController)
        MainToTutorialStats(navController)
        DeleteButton()
    }
}



@Composable
fun MainToIdentificationNavigation(
    navController: NavController
) {
    Button(
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("identification") }) {
        Text("Start")
    }
}
@Composable
fun MainToTutorialNavigation(
    navController: NavController
) {
    Button(
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("tutorial") }) {
        Text("Tutorial")
    }
}

@Composable
fun MainToTutorialLibraryNavigation(
    navController: NavController
) {
    Button(
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("library") }) {
        Text("Baumbibliothek(Bald verfügbar)")
    }
}

@Composable
fun MainToTutorialStats(
    navController: NavController
) {
    Button(
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("stats") }) {
        Text("Statistik (Bald verfügbar)")
    }
}

@Composable
fun DeleteButton(){
    Button(
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {},){
        Text("Schließen (Bald verfügba")}
}



@Preview
@Composable
fun MainScreenPreview() {
    MainMenuScreen(navController = rememberNavController())
}
