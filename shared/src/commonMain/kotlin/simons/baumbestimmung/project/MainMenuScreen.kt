package simons.baumbestimmung.project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import baumbestimmung.shared.generated.resources.Res
import baumbestimmung.shared.generated.resources.shantellsans_regular
import baumbestimmung.shared.generated.resources.bottom
import baumbestimmung.shared.generated.resources.left
import baumbestimmung.shared.generated.resources.right
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource


@Composable
fun MainMenuScreen(
    navController: NavController
) {
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic),
    )
    val buttonBackgroundColor = Color(0xFF52284D)


    Box(modifier = Modifier
        .fillMaxSize(),) {
        /**
         * Hintergrund
         */
        Box(
            modifier = Modifier
                .background(Color.White)
                .fillMaxSize(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Image(
                    painter = painterResource(Res.drawable.left),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxHeight(0.8f),
                    contentScale = ContentScale.FillHeight,
                    alignment = Alignment.TopStart

                )
                Spacer(
                    modifier = Modifier
                        .width(60.dp)
                        .fillMaxHeight(0.8f)
                        .background(Color.White)
                )
                Image(
                    painter = painterResource(Res.drawable.right),
                    contentDescription = null,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(0.8f),
                    contentScale = ContentScale.FillHeight,
                    alignment = Alignment.TopEnd
                )
            }
            Image(
                painter = painterResource(Res.drawable.bottom),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxHeight(0.2f)
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                contentScale = ContentScale.FillHeight,
                alignment = Alignment.BottomCenter,
                colorFilter = ColorFilter.tint(Color.White, BlendMode.Multiply),
            )
        }
        /**
         * Buttons
         */
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                modifier = Modifier
                    .padding(top = 200.dp),
                text = "Baumidentifikation",
                fontFamily = shantallSansRegularBold,
                fontSize = 30.sp,
            )
                Column(
                    modifier = Modifier,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(
                        16.dp,
                        Alignment.CenterVertically
                    ),
                ) {
                    MainToIdentificationNavigation(navController, shantallSansRegularBold, buttonBackgroundColor)
                    MainToTutorialNavigation(navController, shantallSansRegularBold, buttonBackgroundColor)
                    MainToTutorialLibraryNavigation(navController, shantallSansRegularBold, buttonBackgroundColor)
                    MainToTutorialStats(navController, shantallSansRegularBold, buttonBackgroundColor)
                    CloseButton(shantallSansRegularBold, buttonBackgroundColor)
                }
            Spacer(modifier = Modifier
                .fillMaxWidth(0.2f))
        }
    }
}





@Composable
fun MainToIdentificationNavigation(
    navController: NavController,
    shantallSansRegularBold: FontFamily,
    buttonBackgroundColor: Color

) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick = {
            navController.navigate("identification") },
    ) {
        Text(text = "Start", fontFamily = shantallSansRegularBold,)
    }
}
@Composable
fun MainToTutorialNavigation(
    navController: NavController,
    shantallSansRegularBold: FontFamily,
    buttonBackgroundColor: Color
) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick = {
            navController.navigate("tutorial") }) {
        Text(text = "Tutorial", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun MainToTutorialLibraryNavigation(
    navController: NavController,
    shantallSansRegularBold: FontFamily,
    buttonBackgroundColor: Color
) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick = {
            navController.navigate("library") },
        enabled = false) {
        Text(text = "Baumbibliothek", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun MainToTutorialStats(
    navController: NavController,
    shantallSansRegularBold: FontFamily,
    buttonBackgroundColor: Color
) {
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick = {
            navController.navigate("stats") },
        enabled = false) {
        Text("Statistik", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun CloseButton(
    shantallSansRegularBold: FontFamily,
    buttonBackgroundColor: Color
){
    Button(
        modifier = Modifier
            .width(200.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick = {exitApplication()},){
        Text("Schließen", fontFamily = shantallSansRegularBold,)}
}



@Preview
@Composable
fun MainScreenPreview() {
    MainMenuScreen(navController = rememberNavController())
}

expect fun exitApplication()