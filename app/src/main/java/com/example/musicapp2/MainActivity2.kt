package com.example.musicapp2

import android.content.Intent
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
import kotlin.jvm.java

class MainActivity2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicApp2Theme {
                Column() {
                    Text("Hello, welcome to Music App")

                    Button(
                        onClick = {
                            val intent = Intent(this@MainActivity2,AddToActivity::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("Add to playlist")
                    }
                    Button(
                        onClick = {
                            val intent = Intent(this@MainActivity2, DetailedVeiw::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("Detailed view")
                    }
                    Button(
                        onClick = {
                            finishAffinity()
                        }
                    ) {
                        Text("Exit")
                    }
                }
            }
        }
    }
}
