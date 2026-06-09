package com.example.musicapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicapp2.ui.theme.MusicApp2Theme

class DetailedVeiw : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicApp2Theme {
                Column {
                    Button(
                        onClick = {
                        }
                    ) {

                        Text("Display List")
                    }
                }

                Button(
                    onClick = {
                    }
                ) {

                    Text("Average rating")
                }
            }

            Button(
                onClick = {
                    finish()
                }
            ) {

                Text("Home")
            }
        }
    }
}



