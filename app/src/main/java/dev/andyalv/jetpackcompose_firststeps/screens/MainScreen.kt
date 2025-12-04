package dev.andyalv.jetpackcompose_firststeps.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import dev.andyalv.jetpackcompose_firststeps.navigation.AppScreens
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("IBM", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xff6750a4),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }) { innerPadding ->
        MainBody(navController = navController, modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun MainBody(navController: NavController, modifier: Modifier) {
    // Variables
    var weight by rememberSaveable { mutableStateOf("") }
    var height by rememberSaveable { mutableStateOf("") }
    var result by rememberSaveable { mutableStateOf(0.0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterVertically)
    ) {

        Text(
            text = "Body Mass Index",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge
        )

        // Text Fields with numbers
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
        ) {
            NumInput(
                value = weight,
                onValueChange = { weight = it },
                label = "Weight (kg)",
                placeholder = "Eg. 60.5"
            )
            NumInput(
                value = height,
                onValueChange = { height = it },
                label = "Height (m)",
                placeholder = "Eg. 1.8"
            )
            Button(
                onClick = {
                    result = 0.0
                    height = ""
                    weight = ""
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Black
                )
            ) { Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear") }
        }

        Button(
            onClick = {
                if (!weight.isEmpty() && !height.isEmpty())
                    result = weight.toDouble() / (height.toDouble() * height.toDouble())
            }
        ) {
            Text(text = "Calculate")
        }

        Text(
            text = "More info",
            color = Color.Blue,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.clickable {
                navController.navigate(route = AppScreens.SecondScreen.route)
            }
        )



        Text(text = "The BMI is: ${String.format(Locale.US, format = "%.2f", result)} ")

        val tableData = listOf(
            "Range" to "Category",
            "<18.5" to "Underweight",
            "18.5 - 24.9" to "Normal weight",
            "25 - 29.9" to "Overweight",
            "30 - 34.9" to "Class I Obese",
            "35 - 39.9" to "Class II Obese",
            ">40" to "Class III Obese"
        )

        TableScreen(data = tableData)
    }
}

// By default it accepts doubles
@Composable
fun NumInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String? = null,
    label: String? = null,
    onlyInteger: Boolean? = false
) {
    // All decimals + dot (.) + All decimals
    var regexPattern = "^\\d*\\.?\\d*\$"

    // All decimals
    if (onlyInteger == true)
        regexPattern = "^\\d*\$"

    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            if (input.isEmpty() || input.matches(Regex(regexPattern)))
                onValueChange(input)
        },
        label = { if (label != null) Text(label) },
        placeholder = { if (placeholder != null) Text(placeholder) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

// Design of a singular cell
@Composable
fun RowScope.TableCell(
    text: String,
    weight: Float,
) {
    Text(
        text = text,
        Modifier
            .weight(weight)
            .border(1.dp, Color.Black)
            .padding(8.dp)
    )
}

// Create a table based on the list received
@Composable
fun TableScreen(
    data: List<Pair<String, String>>,
    columnWeight1: Float = 1f,
    columnWeight2: Float = 1f,
) {
    LazyColumn(
        Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        // Header
        item {
            Row(
                Modifier.background(Color.Gray)
            ) {
                TableCell(text = data[0].first, columnWeight1)
                TableCell(text = data[0].second, columnWeight2)
            }
        }

        itemsIndexed(data.drop(1)) { index, (left, right) ->
            Row() {
                TableCell(text = left, weight = columnWeight1)
                TableCell(text = right, weight = columnWeight2)
            }
        }
    }
}