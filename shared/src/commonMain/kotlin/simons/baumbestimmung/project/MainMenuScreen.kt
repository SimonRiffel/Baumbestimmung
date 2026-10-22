package simons.baumbestimmung.project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.DragInteraction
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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ListItemDefaults.verticalAlignment
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import baumbestimmung.shared.generated.resources.Res
import baumbestimmung.shared.generated.resources.shantellsans_regular
import baumbestimmung.shared.generated.resources.bottomtrees
import baumbestimmung.shared.generated.resources.treeleft
import baumbestimmung.shared.generated.resources.treeright
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource


@Composable
fun MainMenuScreen(
    navController: NavController
) {
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic),
    )

    Box(modifier = Modifier
        .fillMaxSize()) {
        Box(
            modifier = Modifier
                .background(Color.White)
                .fillMaxSize(),
            //horizontalAlignment = Alignment.CenterHorizontally,
            //verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                //.fillMaxHeight(0.8f)
                //.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(Res.drawable.treeleft),
                    contentDescription = null,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.TopStart
                )
                Spacer(
                    modifier = Modifier
                        .width(60.dp)
                        .fillMaxHeight()
                        .background(Color.White)
                )
                Image(
                    painter = painterResource(Res.drawable.treeright),
                    contentDescription = null,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.TopEnd
                )
            }
            Image(
                painter = painterResource(Res.drawable.bottomtrees),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                contentScale = ContentScale.FillHeight
            )

        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                modifier = Modifier
                    .padding(top = 100.dp),
                text = "Baumidentifikation",
                fontFamily = shantallSansRegularBold,
                fontSize = MaterialTheme.typography.titleLarge.fontSize,
            )
                Column(
                    modifier = Modifier
                        .padding(bottom = 50.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(
                        16.dp,
                        Alignment.CenterVertically
                    ),
                ) {
                    MainToIdentificationNavigation(navController, shantallSansRegularBold)
                    MainToTutorialNavigation(navController, shantallSansRegularBold)
                    MainToTutorialLibraryNavigation(navController, shantallSansRegularBold)
                    MainToTutorialStats(navController, shantallSansRegularBold)
                    CloseButton(shantallSansRegularBold)
                }
            Spacer(modifier = Modifier
                .fillMaxWidth(0.2f))
        }
    }
}





@Composable
fun MainToIdentificationNavigation(
    navController: NavController,
    shantallSansRegularBold: FontFamily

) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("identification") },
    ) {
        Text(text = "Start", fontFamily = shantallSansRegularBold,)
    }
}
@Composable
fun MainToTutorialNavigation(
    navController: NavController,
    shantallSansRegularBold: FontFamily
) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("tutorial") }) {
        Text(text = "Tutorial", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun MainToTutorialLibraryNavigation(
    navController: NavController,
    shantallSansRegularBold: FontFamily
) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("library") },
        enabled = false) {
        Text(text = "Baumbibliothek", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun MainToTutorialStats(
    navController: NavController,
    shantallSansRegularBold: FontFamily
) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {
            navController.navigate("stats") },
        enabled = false) {
        Text("Statistik", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun CloseButton(
    shantallSansRegularBold: FontFamily
){
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = {},
        enabled = false){
        Text("Schließen", fontFamily = shantallSansRegularBold,)}
}



@Preview
@Composable
fun MainScreenPreview() {
    MainMenuScreen(navController = rememberNavController())
}
