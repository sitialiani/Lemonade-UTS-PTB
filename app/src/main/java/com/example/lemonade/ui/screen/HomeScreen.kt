package com.example.lemonade.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lemonade.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope
) {
    var currentStep by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    val imageResource = when (currentStep) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }
    val textResource = when (currentStep) {
        1 -> R.string.tap
        2 -> R.string.squeeze
        3 -> R.string.drink
        else -> R.string.glass
    }
    val imageDescription = when (currentStep) {
        1 -> "Lemon tree"
        2 -> "Lemon"
        3 -> "Glass of lemonade"
        else -> "Empty glass"
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = imageResource),
            contentDescription = imageDescription,
            modifier = Modifier.clickable {
                when (currentStep) {
                    1 -> {
                        currentStep = 2
                        squeezeCount = (2..4).random()
                    }
                    2 -> {
                        squeezeCount--
                        if (squeezeCount == 0) {
                            currentStep = 3

                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "Lemonade berhasil dibuat!"
                                )
                            }
                        }
                    }
                    3 -> {
                        currentStep = 4
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "Ayo buat lemonade lagi!"
                            )
                        }
                    }
                    4 -> currentStep = 1
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = stringResource(id = textResource))
    }
}