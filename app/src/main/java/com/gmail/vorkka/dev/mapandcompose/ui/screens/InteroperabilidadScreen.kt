package com.gmail.vorkka.dev.mapandcompose.ui.screens

import android.R
import android.view.ContextThemeWrapper
import android.widget.CalendarView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun CalendarioInteroperableScreen() {
    var fechaSeleccionada by remember { mutableStateOf("Ninguna fecha seleccionada") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Vistas Clásicas",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        AndroidView(
            factory = { context ->
                val contextoTematizado =
                    ContextThemeWrapper(context, R.style.Theme_DeviceDefault_Light)

                CalendarView(contextoTematizado).apply {
                    setOnDateChangeListener { _, year, month, dayOfMonth ->
                        val mesReal = month + 1
                        fechaSeleccionada = "$dayOfMonth/$mesReal/$year"
                    }
                }
            },
            modifier = Modifier
                .wrapContentWidth()
                .background(
                    color = androidx.compose.ui.graphics.Color.White,
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                )
                .padding(8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Fecha seleccionada: $fechaSeleccionada",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }
}