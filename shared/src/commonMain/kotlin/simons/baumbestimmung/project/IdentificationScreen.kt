package simons.baumbestimmung.project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch


@Composable
fun IdentificationScreen(navController: NavController) {
    MaterialTheme {
        var question by remember { mutableStateOf("Hallo zum Üben") }
        val logicController: LogicController = viewModel()
        val coroutineScope = rememberCoroutineScope()
        var treeList by remember {
            mutableStateOf<MutableList<TreeCharacteristicEntity>>(
                mutableListOf()
            ) }


        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize()
                .padding(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier
                    .padding(0.dp)
                    .fillMaxHeight(0.3f)) {
                Text(
                    text = "Frage + $question",
                    modifier = Modifier
                        .border(
                            1.dp,
                            color = Color.Blue
                        )
                        .fillMaxWidth(0.3f)
                        .fillMaxHeight(1f)
                        .background(Color.White))
                Text(
                    modifier = Modifier
                        .fillMaxWidth(0.4f)
                        .background(Color.White)
                        .border(1.dp, Color.Black)
                        .fillMaxHeight(1f),
                    text = "Platzhalter für bild")
            }

            Row(modifier = Modifier
                    .padding(20.dp)
            ) {
                Button(modifier = Modifier,
                    onClick = {
                        val characteristicId = 2
                        val hasCharacteristic = true
                        coroutineScope.launch { treeList = logicController.databaseCheck(characteristicId, hasCharacteristic) }},
                    border = BorderStroke(2.dp, color = Color.Black),)
                {Text("ja") }

                Button(onClick = {
                    val characteristicId = 2
                    val hasCharacteristic = false
                    coroutineScope.launch { treeList = logicController.databaseCheck(characteristicId, hasCharacteristic) }},
                    border = BorderStroke(2.dp, color = Color.Black),)
                { Text("nein") }
            }

            Button(onClick = { question = "überspringen" },
                border = BorderStroke(2.dp, color = Color.Black),)
            { Text("überspringen") }

            Button(border = BorderStroke(2.dp, color = Color.Black),
                onClick = {
                    val characteristicId = 1
                    val hasCharacteristic = true
                    coroutineScope.launch { treeList = logicController.databaseCheck(characteristicId, hasCharacteristic) }
                }) {Text("Datenbanktest")}

            LazyColumn(modifier = Modifier
                    .height(200.dp)
                    .width(200.dp)
                    .background(Color.White)
            ) {
                items(treeList) { tree ->
                    Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            text = "ID: ${tree.treeId}",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(text = "Eigenschaft 1: ${tree.characteristicId}")
                        Text(text = "Eigenschaft 2: ${tree.hasCharacteristic}")
                        }
                    }
                }
            }
            IdentificationToMainNavigation(navController)
        }
    }
}



@Composable
fun IdentificationToMainNavigation(
        navController: NavController
    ) {
        Button(
            border = BorderStroke(2.dp, color = Color.Black),
            onClick =  {navController.navigate("main")}
        ) {
            Text("zurück zum Hauptmenü")
        }
    }


@Composable
@Preview
fun IdentificationScreenPreview() {
    IdentificationScreen(navController = rememberNavController())
}


