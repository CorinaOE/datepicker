package com.example.datepicker

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                DatePickerScreen()
            }
        }
    }
}

@Composable
fun DatePickerScreen() {
    var selectedDate by remember { mutableStateOf("Sin seleccionar") }
    val context = LocalContext.current

    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    Column(modifier = Modifier.padding(20.dp)) {

        Button(onClick = {
            DatePickerDialog(
                context,
                { _, y, m, d ->
                    selectedDate = "$d/${m + 1}/$y"
                },
                year,
                month,
                day
            ).show()
        }) {
            Text("Seleccionar Fecha")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Fecha seleccionada: $selectedDate")
    }
}
