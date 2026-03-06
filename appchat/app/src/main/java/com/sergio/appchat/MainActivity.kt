package com.sergio.appchat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sergio.appchat.ui.theme.AndroidappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidappTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ChatScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class ChatMessage(
    val id: Int,
    val author: String,
    val text: String
)

@Composable
fun ChatScreen(modifier: Modifier = Modifier) {
    val messages = remember {
            mutableStateListOf(
                ChatMessage(1, "Mayor", "Hola, me gustaría hablar con alguien"),
                ChatMessage(2, "Voluntario", "Hola, encantado de acompañarte")
            )
    }

    var selectedRole by remember { mutableStateOf("Mayor") }
    var currentText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "PruebaChat",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Cliente actual",
            modifier = Modifier.padding(top = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row {
                RadioButton(
                    selected = selectedRole == "Mayor",
                    onClick = { selectedRole = "Mayor" }
                )
                Text(
                    text = "Mayor",
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            Row {
                RadioButton(
                    selected = selectedRole == "Voluntario",
                    onClick = { selectedRole = "Voluntario" }
                )
                Text(
                    text = "Voluntario",
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages, key = { it.id }) { message ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Text(
                            text = message.author,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = message.text,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }

        OutlinedTextField(
            value = currentText,
            onValueChange = { currentText = it },
            label = { Text("Mensaje") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        Button(
            onClick = {
                val cleanText = currentText.trim()

                if (cleanText.isNotEmpty()) {
                    messages.add(
                        ChatMessage(
                            id = messages.size + 1,
                            author = selectedRole,
                            text = cleanText
                        )
                    )
                    currentText = ""
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Send")
        }
    }
}
