package com.example.s7r_d_launcher

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "S7RdLauncher") {
        App()
    }
}
