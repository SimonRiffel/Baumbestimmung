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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import baumbestimmung.shared.generated.resources.Res
import baumbestimmung.shared.generated.resources.bottom
import baumbestimmung.shared.generated.resources.shantellsans_regular
import baumbestimmung.shared.generated.resources.left
import baumbestimmung.shared.generated.resources.right
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource

@Composable
fun TutorialScreen(navController: NavController) {
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic)
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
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
         * Tutorialinhalt
         */
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. Lorem ipsum dolor sit amet,",
                modifier = Modifier
                    .fillMaxWidth(0.6f),
                fontFamily = shantallSansRegularBold)
            TutorialToMainNavigation(navController)
        }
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
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic)
    )
    Button(
        border = BorderStroke(2.dp, Color.Black),
        onClick = {navController.navigate("main")}
    ) {
        Text(
            text = "zurück zum Hauptmenü",
            fontFamily = shantallSansRegularBold)
    }
}
