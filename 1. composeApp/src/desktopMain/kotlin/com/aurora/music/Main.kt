package com.aurora.music

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.aurora.music.app.App

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Aurora Music") {
        App()
    }
}
