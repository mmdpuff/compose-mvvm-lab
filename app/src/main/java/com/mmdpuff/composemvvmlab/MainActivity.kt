package com.mmdpuff.composemvvmlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mmdpuff.composemvvmlab.navigation.AppNavHost
import com.mmdpuff.composemvvmlab.ui.theme.ComposeMVVMLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeMVVMLabTheme {
                AppNavHost()
            }
        }
    }
}
