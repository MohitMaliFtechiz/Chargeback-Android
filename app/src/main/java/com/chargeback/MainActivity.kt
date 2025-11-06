package com.chargeback

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.chargeback.screens.HomeScreen
import com.chargeback.screens.IntroScreen
import com.chargeback.ui.theme.ChargebackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChargebackTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var showHomeScreen by remember { mutableStateOf(false) }

    if (showHomeScreen) {
        HomeScreen()
    } else {
        IntroScreen(onNextButtonClick = {
            showHomeScreen = true
        })
    }
}

/*
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    ChargebackTheme {
        HomeScreen()
    }
}*/
