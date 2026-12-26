package com.moyaa.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.moyaa.perpustakaanmini.navigation.LibraryApp
import com.moyaa.perpustakaanmini.notifications.LibraryNotifier

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LibraryNotifier.createChannel(this)
        setContent { LibraryApp() }
    }
}