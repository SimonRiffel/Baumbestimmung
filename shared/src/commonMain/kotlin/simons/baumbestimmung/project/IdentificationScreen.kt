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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import baumbestimmung.shared.generated.resources.bottomtrees
import baumbestimmung.shared.generated.resources.shantellsans_regular
import baumbestimmung.shared.generated.resources.treeleft
import baumbestimmung.shared.generated.resources.treeright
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
        onDatabaseTestButton = {charId, hasChar -> questionViewModel.databaseCheck(charId, hasChar) },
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
    onDatabaseTestButton: (Int, Boolean) -> Unit,
    onBackButton: () -> Unit,
    onShowPossibleAnswers: () -> Unit,
) {
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic)
    )
    val shantallSansRegular = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Normal, FontStyle.Italic)
    )

    Scaffold (
        topBar = {
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 45.dp, bottom = 30.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, alignment = Alignment.CenterHorizontally),
            ){
                IdentificationToMainNavigationButton(navController)
                RestartButton(onRestart = onRestart)
                Button(
                    border = BorderStroke(2.dp, color = Color.Black),
                    enabled = questionUiState.showPossibleAnswers,
                    onClick = {
                        val characteristicId = 1
                        val hasCharacteristic = true
                        onDatabaseTestButton(characteristicId, hasCharacteristic)
                    }) { Text(text = "DB", fontFamily = shantallSansRegularBold,) }
            }
        }
    )
    { innerPadding ->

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
                contentScale = ContentScale.FillHeight,
                alignment = Alignment.BottomCenter,
                colorFilter = ColorFilter.tint(Color.White, BlendMode.Multiply),
            )
        }


        Column(
            modifier = Modifier
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (!questionUiState.treeFound && !questionUiState.allQuestionsAsked) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 35.dp)
                        .fillMaxWidth()
                        .border(width = 2.dp, color = if(!questionUiState.showPossibleAnswers){ Color.Black} else Color.Transparent),
                ) {
                    if (!questionUiState.showPossibleAnswers) {
                        Text(
                            text = questionUiState.nextQuestion,
                            fontFamily = shantallSansRegular,
                            modifier = Modifier
                                .border(1.dp, color = Color.Black)
                                .fillMaxWidth(0.6f)
                                .fillMaxHeight(0.5f)
                                .background(Color.White)
                                .padding(10.dp)
                                .verticalScroll(rememberScrollState()),
                            textAlign = TextAlign.Center,
                            style = TextStyle.Default.copy(
                                lineBreak = LineBreak.Paragraph
                            )
                        )

                        Image(
                            painter = painterResource(QuestionImageMapper.getQuestionImage(questionUiState.questionImage)),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White)
                                .border(1.dp, Color.Black)
                                .fillMaxHeight(0.5f),
                        )

                    } else if (questionUiState.showPossibleAnswers) {
                        if (questionUiState.dbTest && questionUiState.showPossibleAnswers) {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxHeight(0.5f)
                                    .fillMaxWidth()
                                    .background(Color.White)
                            ) {
                                items(
                                    questionUiState.treeListDBTest
                                ) { tree ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp),
                                        elevation = CardDefaults.cardElevation(2.dp)
                                    ) {
                                        Column(modifier = Modifier.padding(8.dp)) {
                                            Text(text = "Eigenschaft 1: ${tree.characteristicId}", fontFamily = shantallSansRegular,)
                                            Text(text = "Eigenschaft 2: ${tree.hasCharacteristic}", fontFamily = shantallSansRegular,)
                                        }
                                    }
                                }
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxHeight(0.5f)
                                    .fillMaxWidth()
                                    .background(Color.Transparent)
                            ) {
                                items(
                                    questionUiState.possibleTreeList
                                ) { tree ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp),
                                        elevation = CardDefaults.cardElevation(2.dp)
                                    ) {
                                        Column(modifier = Modifier.padding(8.dp)) {
                                            Text(text = "Name: ${tree.name}", fontFamily = shantallSansRegular,)
                                            Text(text = "Lateinischer Name: ${tree.latinName}", fontFamily = shantallSansRegular,)
                                        }
                                    }
                                }
                            }
                        }

                    }
                }
                Button(
                    modifier = Modifier
                        //.width(250.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 35.dp),
                    border = BorderStroke(2.dp, color = Color.Black),
                    shape = RectangleShape,
                    onClick = onShowPossibleAnswers,
                )
                { Text(text =
                    if(!questionUiState.showPossibleAnswers){
                        "Mögliche Bäume (${questionUiState.possibleTreeList.size})"}
                    else {
                        "Frage Anzeigen"
                    },
                    fontFamily = shantallSansRegularBold,) }

                Spacer(modifier = Modifier
                    .height(20.dp))

                Row(
                    modifier = Modifier
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Button(
                        modifier = Modifier
                            .width(150.dp),
                        border = BorderStroke(2.dp, color = Color.Black),
                        enabled = !questionUiState.showPossibleAnswers,
                        onClick = {onAnswerButton(true)})
                    { Text(text = "ja", fontFamily = shantallSansRegularBold,) }
                    Button(
                        modifier = Modifier
                            .width(150.dp),
                        border = BorderStroke(2.dp, color = Color.Black),
                        enabled = !questionUiState.showPossibleAnswers,
                        onClick = {onAnswerButton(false)}
                    ) { Text(text = "nein", fontFamily = shantallSansRegularBold,) }
                }
                Button(
                    modifier = Modifier
                        .width(150.dp),
                    border = BorderStroke(2.dp, color = Color.Black),
                    enabled = !questionUiState.showPossibleAnswers,
                    onClick = onSkipButton,
                )
                { Text(text = "weiß nicht", fontFamily = shantallSansRegularBold,) }

                Spacer(modifier = Modifier
                    .height(30.dp))

                Button(
                    modifier = Modifier
                        .width(150.dp),
                    border = BorderStroke(2.dp, color = Color.Black),
                    onClick = onBackButton,
                    enabled = questionUiState.backPossible && !questionUiState.showPossibleAnswers,
                )
                { Text(text = "Letzte Frage", fontFamily = shantallSansRegularBold,) }


            } else if (questionUiState.treeFound) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 50.dp),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            text = "Herzlichen Glückwunsch, der Baum wurde gefunden!",
                            fontFamily = shantallSansRegular,
                        )
                        Text(text = "Lateinischer Name: ${questionUiState.possibleTreeList[0].latinName}",fontFamily = shantallSansRegular,)
                        Text(text = "Deutscher Name: ${questionUiState.possibleTreeList[0].name}", fontFamily = shantallSansRegular,)
                    }
                }
                Button(
                    border = BorderStroke(2.dp, color = Color.Black),
                    onClick = onBackButton
                ) { Text(text = "zurück zur letzten Frage", fontFamily = shantallSansRegularBold,) }

            } else if (questionUiState.allQuestionsAsked && !questionUiState.treeFound) {
                Column {
                    Text(
                        text = "Alle möglichen Fragen wurden gestellt. Der Baum konnte leider nicht Identifiziert werden. Möglicherweise ist der Baum nicht in der Datenbank",
                        fontFamily = shantallSansRegular,
                    )
                    Button(
                        border = BorderStroke(2.dp, color = Color.Black),
                        onClick = onBackButton
                    ) { Text(text = "zurück zur letzten Frage", fontFamily = shantallSansRegularBold,) }
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxHeight(0.8f)
                            .fillMaxWidth()
                            .background(Color.White)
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
                }
            }
        }
    }
}


@Composable
fun IdentificationToMainNavigationButton(
    navController: NavController
) {
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic)
    )
    Button(
        modifier = Modifier
            .width(135.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick =  {navController.navigate("main")}
    ) {
        Text(text = "Hauptmenü", fontFamily = shantallSansRegularBold,)
    }
}

@Composable
fun RestartButton (onRestart: () -> Unit) {
    val shantallSansRegularBold = FontFamily(
        Font(Res.font.shantellsans_regular, FontWeight.Bold, FontStyle.Italic)
    )
    Button(
        modifier = Modifier
            .width(135.dp),
        border = BorderStroke(2.dp, color = Color.Black),
        onClick = onRestart
    ) { Text(text = "Neustart", fontFamily = shantallSansRegularBold,) }
}





@Composable
@Preview
fun IdentificationScreenPreview(){
    val previewUIState: QuestionUiState = QuestionUiState(
        nextQuestion = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. Lorem Iasdoigasökdfg asdkpfasdf asdfoas fas dfasoidf ",
        treeFound = false,
        allQuestionsAsked = false,
        dbTest = false,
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
        onDatabaseTestButton = {_, _ -> },
        onBackButton = { },
        onShowPossibleAnswers = { })
}


