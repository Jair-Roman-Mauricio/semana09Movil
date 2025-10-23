package com.roman.semana09.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.roman.semana09.presentation.screens.InstructorFormScreen
import com.roman.semana09.presentation.screens.InstructorListScreen
import com.roman.semana09.ui.theme.Semana09Theme
import com.roman.semana09.viewmodel.InstructorViewModel

class MainActivity : ComponentActivity() {


    private val viewModel: InstructorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    Column(modifier = Modifier.padding(8.dp)) {

                        InstructorFormScreen(
                            onSave = { apellido, nombre, horas, pago ->

                                viewModel.insertInstructor(apellido, nombre, horas, pago)
                            }
                        )

                        InstructorListScreen(viewModel = viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Semana09Theme {
        Greeting("Android")
    }
}