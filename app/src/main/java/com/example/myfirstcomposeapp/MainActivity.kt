package com.example.myfirstcomposeapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            ShowText()
            MainScreen()
        }
    }
}

@Composable
fun ShowText() {

    var name by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val offsetX = remember { Animatable(0f) }

    LaunchedEffect(isError) {
        if (isError) {
            offsetX.snapTo(0f)
            offsetX.animateTo(20f, tween(50))
            offsetX.animateTo(-20f, tween(50))
            offsetX.animateTo(15f, tween(50))
            offsetX.animateTo(-15f, tween(50))
            offsetX.animateTo(0f, tween(50))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Cyan)
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Hello Jency", fontSize = 20.sp)

        Text(name, fontSize = 20.sp)

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                isError = false
                errorMessage = ""
            },
            isError = isError,
            label = { Text("Enter User Name") },
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset(offsetX.value.roundToInt(), 0) } // ✅ shake
        )

        if (isError) {
            Text(
                text = errorMessage,
                color = Color.Red
            )
        }

        Button(
            onClick = {
                if (name.isBlank()) {
                    isError = true
                    errorMessage = "Name field should not be empty"
                    Log.e("MyApp", "Name is empty")
                } else {
                    isError = false
                    errorMessage = ""
                    Log.d("MyApp", "Button clicked! Name is $name")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Text(
                text = "Click 😀",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun MainScreen(viewModel: MainActivityViewModel = viewModel()) {

    val counter by viewModel.counter.observeAsState(0)
    val errorMessage by viewModel.error.observeAsState()

    val context = LocalContext.current

    LaunchedEffect(errorMessage) {
        errorMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(2.dp)
        ) {

            Button(onClick = { viewModel.decreaseCounter() }) {
                Text("Decrement")
            }

            Text(text = "$counter")

            Button(onClick = { viewModel.increaseCounter() }) {
                Text("Increment")
            }
        }
    }
}

