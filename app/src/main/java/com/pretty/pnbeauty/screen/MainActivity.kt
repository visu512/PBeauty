package com.pretty.pnbeauty.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.pretty.pnbeauty.navhost.NavHostScreen
import com.pretty.pnbeauty.ui.theme.PNBeautyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PNBeautyTheme {
                NavHostScreen()
            }
        }
    }
}
