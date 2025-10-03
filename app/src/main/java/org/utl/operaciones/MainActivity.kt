package org.utl.operaciones

import android.os.Bundle
import android.widget.ImageButton
import android.widget.Spinner
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import org.utl.operaciones.R
import org.utl.operaciones.ui.theme.OperacionesTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OperacionesTheme {
                App()
            }
        }
    }
}


@Composable
fun App() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Imagenfondo()

        LazyColumn(
            modifier = Modifier
                .padding(top = 40.dp, start = 15.dp, end = 15.dp)
        ) {
            item {
                var txtUno by remember { mutableStateOf("") }
                var txtDos by remember { mutableStateOf("") }
                var txtResult by remember { mutableStateOf("") }
                var errorMessage by remember { mutableStateOf("") }


                val operations = listOf("Suma", "Resta", "Multiplicación", "División")
                var selectedOperation by remember { mutableStateOf(operations[0]) }

                Text("Calculadora básica", style = MaterialTheme.typography.headlineSmall)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = txtUno,
                    onValueChange = { txtUno = it },
                    label = { Text("Primer número") },
                    placeholder = { Text("Ingrese el primer número") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = txtDos,
                    onValueChange = { txtDos = it },
                    label = { Text("Segundo número") },
                    placeholder = { Text("Ingrese el segundo número") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))


                Text("Seleccione la operación:", style = MaterialTheme.typography.bodyMedium)
                Spinner(
                    options = operations,
                    selectedOption = selectedOperation,
                    onItemSelected = { selectedOperation = it }
                )

                Spacer(modifier = Modifier.height(16.dp))


                ImageButton(imageId = R.drawable.btnaceptar) {
                    val num1 = txtUno.toDoubleOrNull()
                    val num2 = txtDos.toDoubleOrNull()

                    if (num1 != null && num2 != null) {
                        errorMessage = ""
                        txtResult = when (selectedOperation) {
                            "Suma" -> "Resultado: ${num1 + num2}"
                            "Resta" -> "Resultado: ${num1 - num2}"
                            "Multiplicación" -> "Resultado: ${num1 * num2}"
                            "División" -> {
                                if (num2 != 0.0) {
                                    "Resultado: ${num1 / num2}"
                                } else {
                                    "Error: División por cero"
                                }
                            }
                            else -> "Operación no válida"
                        }
                    } else {
                        errorMessage = "Por favor ingrese números válidos"
                        txtResult = ""
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                if (txtResult.isNotEmpty()) {
                    Text(
                        text = txtResult,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun Spinner(
    options: List<String>,
    selectedOption: String,
    onItemSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = { },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            readOnly = true,
            trailingIcon = {
                Icon(
                    Icons.Filled.ArrowDropDown,
                    contentDescription = "Desplegar operaciones",
                    modifier = Modifier.clickable { expanded = true }
                )
            }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(text = option) },
                    onClick = {
                        onItemSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun Imagenfondo(){
    val imagen = painterResource(R.drawable.mathbackground)
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = imagen,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.02F
        )
    }
}





@Composable
fun ImageButton(imageId: Int, onClick: () -> Unit) {
    Image(
        painter = painterResource(id = imageId),
        contentDescription = "Image Button",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .width(150.dp)
            .height(40.dp)
            .clickable(onClick = onClick)
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    OperacionesTheme {
        App()
    }
}