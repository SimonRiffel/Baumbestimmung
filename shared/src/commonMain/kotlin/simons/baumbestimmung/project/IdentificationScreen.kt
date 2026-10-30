package simons.baumbestimmung.project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
fun IdentificationScreen(
    navController: NavController,
) {
    val questionViewModel = createViewModel<QuestionViewModel>()
    val questionUiState by questionViewModel.uiState.collectAsStateWithLifecycle()

    IdentificationScreenContent(
        navController = navController,
        questionUiState = questionUiState,
        onRestart = { questionViewModel.onClickRestart() },
        onAnswerButton = { questionViewModel.handleAnswer(it) },
        onSkipButton = { questionViewModel.handleSkip() },
        onBackButton = {questionViewModel.onBack()},
        onShowPossibleAnswers = {questionViewModel.onShowPossibleAnswers()}
    )
}

@Composable
fun IdentificationScreenContent(
    navController: NavController,
    questionUiState: QuestionUiState,
    onRestart: () -> Unit,
    onAnswerButton: (Boolean) -> Unit,
    onSkipButton: () -> Unit,
    onBackButton: () -> Unit,
    onShowPossibleAnswers: () -> Unit,
) {


    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic)
    )
    val shantallSansRegular = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Normal, FontStyle.Italic)
    )
    val buttonBackgroundColor = Color(0xFF52284D)


    /**
     * Topbar
     */
    Scaffold (
        topBar = {
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 45.dp, bottom = 40.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, alignment = Alignment.CenterHorizontally),
            ){
                IdentificationToMainNavigationButton(navController, shantallSansRegularBold, buttonBackgroundColor)
                RestartButton(onRestart = onRestart, shantallSansRegularBold, buttonBackgroundColor)
            }
        }
    )

    /**
     * Innerer Inhalt
     */
    { innerPadding ->

        /**Hintergrund
         *
         */
        Box(
            modifier = Modifier
                .background(Color.White)
                .fillMaxSize()
                ,
        ) {

            Row(
                modifier = Modifier
                    .fillMaxSize())
            {

                Image(
                    painter = painterResource(Res.drawable.left),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxHeight(0.8f)
                        .fillMaxWidth(0.4f),
                    contentScale = ContentScale.FillHeight,
                    alignment = Alignment.TopStart)

                Spacer(
                    modifier = Modifier
                        .fillMaxWidth(0.2f)
                        .fillMaxHeight(0.8f)
                        .background(Color.White))

                Image(
                    painter = painterResource(Res.drawable.right),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxHeight(0.8f)
                        .fillMaxWidth(),
                    contentScale = ContentScale.FillHeight,
                    alignment = Alignment.TopEnd) }

            Image(
                painter = painterResource(Res.drawable.bottom),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxHeight(0.2f)
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                contentScale = ContentScale.FillHeight,
                alignment = Alignment.BottomCenter,
                colorFilter = ColorFilter.tint(Color.White, BlendMode.Multiply),)
        }

        /**
         * Frage und Beispielbild und mögliche Antworten
         */
        Column(
            modifier = Modifier
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,)
        {
            if (!questionUiState.treeFound && !questionUiState.allQuestionsAsked) {

                Row(
                    modifier = Modifier
                        .padding(horizontal = 35.dp)
                        .fillMaxWidth()
                        .border(width = 2.dp, color = if(!questionUiState.showPossibleAnswers){ Color.Black} else Color.Transparent),)
                {
                    if (!questionUiState.showPossibleAnswers) {
                        /**
                         * Frage
                         */
                        Text(
                            text = questionUiState.nextQuestion,
                            fontFamily = shantallSansRegular,
                            modifier = Modifier
                                .border(1.dp, color = Color.Black)
                                .fillMaxWidth(0.6f)
                                .fillMaxHeight(0.5f)
                                .background(Color.White.copy(alpha = 0.9f))
                                .padding(10.dp)
                                .verticalScroll(rememberScrollState())
                                .wrapContentHeight(align = Alignment.CenterVertically),
                            textAlign = TextAlign.Center,
                            style = TextStyle.Default.copy(
                                lineBreak = LineBreak.Paragraph))
                        /**
                         * Beispielbild
                         */
                        Image(
                            painter = painterResource(QuestionImageMapper.getQuestionImage(questionUiState.questionImage)),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White.copy(alpha = 0.9f))
                                .border(1.dp, Color.Black)
                                .fillMaxHeight(0.5f),)

                    } else if (questionUiState.showPossibleAnswers) {
                        /**
                         * Mögliche Bäume
                         */
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxHeight(0.5f)
                                .fillMaxWidth()
                                .background(Color.Transparent))
                        {

                            items(
                                questionUiState.possibleTreeList)

                            { tree ->

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    elevation = CardDefaults.cardElevation(2.dp))
                                {
                                    Column(modifier = Modifier.padding(8.dp)) {
                                        Text(text = "Name: ${tree.name}", fontFamily = shantallSansRegular,)
                                        Text(text = "Lateinischer Name: ${tree.latinName}", fontFamily = shantallSansRegular,)
                                    }
                                }
                            }
                        }
                    }
                }

                /**
                 * Umschaltbutton Frage/mögliche Bäume
                 */
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 35.dp),
                    border = BorderStroke(2.dp, color = Color.Black),
                    shape = RectangleShape,
                    colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                    onClick = onShowPossibleAnswers,)
                { Text(text =
                    if(!questionUiState.showPossibleAnswers){ "Mögliche Bäume (${questionUiState.possibleTreeList.size})"}
                    else { "Frage Anzeigen" }, fontFamily = shantallSansRegularBold,) }

                Spacer(modifier = Modifier
                    .height(20.dp))

                /**
                 * Ja nein Vielleichtknöpfe
                 */
                Row(
                    modifier = Modifier
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp))
                {

                    Button(
                        modifier = Modifier
                            .width(150.dp),
                        border = BorderStroke(2.dp, color = Color.Black),
                        enabled = !questionUiState.showPossibleAnswers,
                        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                        onClick = {onAnswerButton(true)})
                    { Text(text = "ja", fontFamily = shantallSansRegularBold,) }


                    Button(
                        modifier = Modifier
                            .width(150.dp),
                        border = BorderStroke(2.dp, color = Color.Black),
                        enabled = !questionUiState.showPossibleAnswers,
                        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                        onClick = {onAnswerButton(false)}
                    ) { Text(text = "nein", fontFamily = shantallSansRegularBold,) }
                }

                Button(
                    modifier = Modifier
                        .width(150.dp),
                    border = BorderStroke(2.dp, color = Color.Black),
                    enabled = !questionUiState.showPossibleAnswers,
                    colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                    onClick = onSkipButton,
                ) { Text(text = "weiß nicht", fontFamily = shantallSansRegularBold,) }

                Spacer(modifier = Modifier
                    .height(30.dp))

                /**Zurückknopf
                 * 
                 */
                Button(
                    modifier = Modifier
                        .width(150.dp),
                    border = BorderStroke(2.dp, color = Color.Black),
                    colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                    onClick = onBackButton,
                    enabled = questionUiState.backPossible && !questionUiState.showPossibleAnswers,
                ) { Text(text = "Letzte Frage", fontFamily = shantallSansRegularBold,) }

            } else if (questionUiState.treeFound) {

                Column (
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(horizontal = 35.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center

                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        border = BorderStroke(1.dp, Color.Black),
                        elevation = CardDefaults.cardElevation(2.dp)
                    )
                    {

                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = "Herzlichen Glückwunsch! der Baum wurde gefunden!",
                                fontFamily = shantallSansRegularBold,
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "Lateinischer Name: ${questionUiState.possibleTreeList[0].latinName}",
                                fontFamily = shantallSansRegular,
                            )
                            Text(
                                text = "Deutscher Name: ${questionUiState.possibleTreeList[0].name}",
                                fontFamily = shantallSansRegular,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    Button(
                        border = BorderStroke(2.dp, color = Color.Black),
                        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                        onClick = onBackButton
                    ) {
                        Text(
                            text = "zurück zur letzten Frage",
                            fontFamily = shantallSansRegularBold,
                        )
                    }
                }
            } else if (questionUiState.allQuestionsAsked && !questionUiState.treeFound) {

                Column (
                    modifier = Modifier
                        .padding(horizontal = 35.dp)
                        .fillMaxHeight(0.8f),
                    horizontalAlignment = Alignment.CenterHorizontally,

                ){
                    Text(text = "Alle möglichen Fragen wurden gestellt. Der Baum konnte leider nicht Identifiziert werden. Möglicherweise ist der Baum nicht in der Datenbank",
                        fontFamily = shantallSansRegularBold,)

                    Spacer(modifier = Modifier.height(20.dp))

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.8f)
                    ) {
                        items(questionUiState.possibleTreeList) { tree ->

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp),
                                border = BorderStroke(1.dp, color = Color.Black),
                                elevation = CardDefaults.cardElevation(2.dp)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(text = "Lateinischer Name: ${tree.latinName}", fontFamily = shantallSansRegular,)
                                    Text(text = "Deutscher Name: ${tree.name}", fontFamily = shantallSansRegular,)
                                }
                            }
                        }
                    }
                    Spacer(modifier=Modifier.height(30.dp))

                    Button(
                        border = BorderStroke(2.dp, color = Color.Black),
                        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
                        onClick = onBackButton
                    ) { Text(text = "zurück zur letzten Frage", fontFamily = shantallSansRegularBold,) }
                }
            }
        }
    }
}


@Composable
fun IdentificationToMainNavigationButton(
    navController: NavController,
    font : FontFamily,
    buttonBackgroundColor: Color
) {
    Button(
        modifier = Modifier
            .width(135.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick =  {navController.navigate("main")}
    ) {
        Text(text = "Hauptmenü", fontFamily = font,)
    }
}

@Composable
fun RestartButton (
    onRestart: () -> Unit,
    font: FontFamily,
    buttonBackgroundColor: Color) {
    Button(
        modifier = Modifier
            .width(135.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        colors = ButtonDefaults.buttonColors(buttonBackgroundColor),
        onClick = onRestart
    ) { Text(text = "Neustart", fontFamily = font,) }
}


@Composable
@Preview
fun IdentificationScreenPreview(){
    val previewUIState: QuestionUiState = QuestionUiState(
        nextQuestion = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. Lorem Iasdoigasökdfg asdkpfasdf asdfoas fas dfasoidf ",
        treeFound = false,
        allQuestionsAsked = false,
        showPossibleAnswers = false,
        possibleTreeList = listOf(
            Tree(1, "Birke", "Populus", "asasdf"),
            Tree(2, "Birke", "Populus", "asdfsdf"),
            Tree(3, "Birke", "Populus", "asadafsdf"),
        )
    )
    IdentificationScreenContent(
        navController = rememberNavController(),
        questionUiState = previewUIState,
        onRestart = {  },
        onAnswerButton = { _ -> },
        onSkipButton = { },
        onBackButton = { },
        onShowPossibleAnswers = { })
}

