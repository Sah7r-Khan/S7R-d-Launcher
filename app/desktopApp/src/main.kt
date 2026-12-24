package com.s7rd.launcher

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "S7R-d Launcher") {
        App()
    }
}
