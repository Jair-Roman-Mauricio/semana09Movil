package com.roman.semana09.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp



@Composable
fun InstructorFormScreen(
    onSave: (apellido: String, nombre: String, horas: Int, pagoHora: Double) -> Unit
) {

    var apellido by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var horas by remember { mutableStateOf("") }
    var pago by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Registrar Instructor",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))


            OutlinedTextField(
                value = apellido,
                onValueChange = { apellido = it },
                label = { Text("Apellido") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(8.dp))


            OutlinedTextField(
                value = horas,
                onValueChange = { newValue ->

                    horas = newValue.filter { it.isDigit() }
                },
                label = { Text("Horas dictadas") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))


            OutlinedTextField(
                value = pago,
                onValueChange = { newValue ->

                    val filtered = newValue.filter { it.isDigit() || it == '.' }
                    if (filtered.count { it == '.' } <= 1) {
                        pago = filtered
                    }
                },
                label = { Text("Pago por hora") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))


            Button(
                onClick = {

                    val horasInt = horas.toIntOrNull()
                    val pagoDouble = pago.toDoubleOrNull()

                    val isValid = apellido.isNotBlank() &&
                            nombre.isNotBlank() &&
                            horasInt != null && horasInt > 0 &&
                            pagoDouble != null && pagoDouble > 0.0

                    if (isValid) {

                        onSave(apellido.trim(), nombre.trim(), horasInt!!, pagoDouble!!)


                        apellido = ""
                        nombre = ""
                        horas = ""
                        pago = ""
                    } else {

                        println("Validation Failed: Check all fields.")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Instructor")
            }
        }
    }
}