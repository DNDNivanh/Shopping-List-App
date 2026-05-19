package com.cartlab.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.cartlab.app.ui.navigation.CartLabNavGraph
import com.cartlab.app.ui.theme.CartLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CartLabTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CartLabNavGraph()
                }
            }
        }
    }
}
