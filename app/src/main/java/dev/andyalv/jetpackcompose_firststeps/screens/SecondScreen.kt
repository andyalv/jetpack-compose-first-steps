package dev.andyalv.jetpackcompose_firststeps.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

enum class TextType { Title, Body }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Info", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Arrow Back",
                        modifier = Modifier.clickable{
                            navController.popBackStack()
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xff6750a4),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }) { innerPadding ->
        SecondBody(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun SecondBody(navController: NavController, modifier: Modifier) {
    val textData = listOf(
        "Adopta una alimentación equilibrada" to "Una dieta balanceada es clave para mantener un IMC saludable. Consume una variedad de alimentos frescos y nutritivos, incluyendo frutas, verduras, proteínas magras, granos enteros y grasas saludables. Evita el exceso de calorías vacías y reduce el consumo de alimentos procesados y azúcares añadidos.",
        "Controla las porciones" to "El tamaño de las porciones influye en el consumo total de calorías. Aprende a reconocer las porciones adecuadas y evita los excesos. Utiliza platos más pequeños y presta atención a las señales de saciedad de tu cuerpo.",
        "Mantén una actividad física regular" to "El ejercicio regular es fundamental para mantener un IMC saludable. Encuentra actividades que disfrutes y que puedas incorporar a tu rutina diaria. Apunta a al menos 150 minutos de actividad aeróbica moderada o 75 minutos de actividad vigorosa cada semana, combinados con ejercicios de fortalecimiento muscular.",
        "Establece metas realistas" to "Establecer metas alcanzables es crucial para mantener la motivación. Evita las dietas extremas y los cambios drásticos en el estilo de vida. En lugar de eso, implementa cambios gradualmente y celebra tus logros a medida que avanzas hacia un IMC saludable.",
        "Prioriza el sueño" to "El sueño de calidad es esencial para la regulación del apetito y el metabolismo. Apunta a dormir entre 7 y 9 horas por noche para promover un peso saludable. Crea una rutina de sueño consistente y evita la exposición a dispositivos electrónicos antes de acostarte.",
        "Gestiona el estrés" to "El estrés crónico puede influir en los hábitos alimentarios y el peso. Practica técnicas de manejo del estrés como la meditación, el yoga o la respiración profunda para reducir los efectos negativos del estrés en tu salud y peso.",
        "Busca apoyo" to "Alcanzar un IMC saludable es más fácil con apoyo. Comparte tus objetivos con amigos, familiares o busca la orientación de un profesional de la salud, como un médico o un dietista registrado.",
        "Mantén el enfoque a largo plazo" to "El mantenimiento de un IMC saludable es un compromiso a largo plazo. Evita las soluciones rápidas y céntrate en la adopción de un estilo de vida saludable y sostenible que te beneficie a lo largo del tiempo.",
        "Conclusión: Tu camino hacia la salud" to "Alcanzar y mantener un IMC saludable requiere esfuerzo y compromiso, pero los beneficios para la salud son invaluables. Adopta estrategias de alimentación equilibrada, actividad física regular y cuidado personal para promover un IMC en un rango saludable. Recuerda que cada pequeño paso te acerca a una vida más saludable y vibrante."
    )

    Column(
        modifier = modifier
            .padding(10.dp)
    ) {
        Text(
            text = "Estrategia para alcanzar un IMC Saludable",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
        HorizontalDivider(thickness = 3.dp)

        LazyColumn (
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {

            items(textData) { (title, text) ->
                StyledText(title, TextType.Title)
                StyledText(text)
            }
        }
    }

}

@Composable
fun StyledText(
    text: String,
    type: TextType = TextType.Body
) {
    when (type) {
        TextType.Body -> Text(
            text = text,
            textAlign = TextAlign.Justify,
            style = MaterialTheme.typography.bodyMedium
        )

        TextType.Title -> Text(
            text = text,
            style = MaterialTheme.typography.titleMedium
        )
    }
}