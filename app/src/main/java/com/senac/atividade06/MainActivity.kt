package com.senac.atividade06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.senac.atividade06.ui.theme.Atividade06Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Atividade06Theme {
                TelaFormulario()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaFormulario() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Application") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF3F51B5),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Time
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Time", fontSize = 14.sp, color = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                Text("1:07 AM", fontSize = 14.sp, color = Color.Black)
            }

            // First Name
            LabelComLinhaEstatica(text = "First Name", value = "")

            // Last Name
            LabelComLinhaEstatica(text = "Last Name", value = "")

            // Estrelas centralizadas
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(5) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Star",
                        tint = Color.LightGray,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            // Botão SUBMIT
            Button(
                onClick = { },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(220.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE0E0E0),
                    contentColor = Color.DarkGray
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text("SUBMIT")
            }
        }
    }
}

@Composable
fun LabelComLinhaEstatica(
    text: String,
    value: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text, fontSize = 14.sp, color = Color.Black)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
                .drawBehind {
                    val strokeWidth = 1.dp.toPx()
                    val y = size.height - strokeWidth / 2
                    drawLine(
                        color = Color.LightGray,
                        start = androidx.compose.ui.geometry.Offset(0f, y),
                        end = androidx.compose.ui.geometry.Offset(size.width, y),
                        strokeWidth = strokeWidth
                    )
                }
                .padding(start = 4.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(value, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}