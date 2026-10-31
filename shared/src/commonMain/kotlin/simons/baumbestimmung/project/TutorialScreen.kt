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
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, alignment = Alignment.CenterHorizontally),
            ){
                TutorialToMainNavigation(navController)
            }
        }
    )
    { innerPadding ->
    Box(
        modifier = Modifier
            .fillMaxSize(),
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
                .padding(innerPadding)
                .padding(top = 50.dp)
                .fillMaxHeight()
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tutorial",
                fontFamily = shantallSansRegularBold,
                fontSize = 30.sp,
                modifier = Modifier
                    .padding(bottom = 20.dp)
            )

            Text(
                text =  "Herzlich Willkommen zum Baumidentifikator. Hier bekommst du eine kleine Einführung.\n\n " +
                        "Wenn du einen Baum bestimmen möchtest und eine Bestimmung gestartet hast," +
                        "werden dir nach und nach Fragen über Eigenschaften des Baumes gestellt, die du mit \"ja\", \"nein\" oder \"weiß nicht\" beantworten kannst.\n\n" +
                        "Schaue dir den Baum an und versuche die Frage mit dem was du siehst, riechst oder fühlst zu beantworten. Die Bilder helfen dir dabei.\n\n" +
                        "Manchmal ist es besser, eine Frage mit \"weiß nicht\" zu beantworten, vor allem dann, wenn du dir nicht sicher bist." +
                        "Das liegt vor allem daran, dass Bäume, die nicht zu deiner Antwort passen aus der Liste gelöscht werden. Durch eine falsche " +
                        "Antwort wird also auch der gesuchte Baum gelöscht. Es ist also besser zu überspringen. \n\n" +
                        "Falls du aber doch einmal die falsche Antwort gegeben hast - mach dir keine sorgen, der Button \"Letzte Frage\"" +
                        "erlaubt es dir zur letzten Frage zurückzukehren und die richtige Antwort zu geben. \n\n" +
                        "Unterhalb der Fragen-Box findest du einen Button mit dem du zwischen den Fragen und den Antwortmöglichkeiten " +
                        "hin- und herschalten kannst. Er zeigt dir auch, wie viele Antwortmöglichkeiten noch zur Verfügung stehen.\n\n " +
                        "Ist dein Baum gefunden, wird er dir automatisch angezeigt. Sollte der Baum nicht stimmen, dann kannst du wie gewohnt " +
                        "zu deinen Antworten zurückkehren, indem du auf \"zur letzten Frage\" klickst. \n\n" +
                        "Wurden alle Fragen gestellt und es konnte kein Baum gefunden werden, dann werden die alle möglichen Antworten angezeigt. " +
                        "Das kann entweder daran liegen, dass der Baum noch nicht in der Baumdatenbank enthalten ist oder " +
                        "daran, dass zwei Bäume bis auf eine Eigenschaft \"gleich\" sind und diese einzelne Eigenschaft übersprungen wurde",
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .background(Color.White.copy(alpha = 0.6f) ),
                fontFamily = shantallSansRegularBold,
                textAlign = TextAlign.Center
            )
        }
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
        colors = ButtonDefaults.buttonColors(Color(0xFF52284D)),
        onClick = {navController.navigate("main")}
    ) {
        Text(
            text = "zurück zum Hauptmenü",
            fontFamily = shantallSansRegularBold)
    }
}
