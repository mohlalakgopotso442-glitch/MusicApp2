package com.example.musicapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicapp2.ui.theme.MusicApp2Theme

class AddToActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var songTitle by remember { mutableStateOf("") }
            var artistName by remember { mutableStateOf("") }
            var rating by remember { mutableStateOf("") }
            var comments by remember { mutableStateOf("") }

            MusicApp2Theme {
                Column {
                    Text(text = "Enter song details")

                    OutlinedTextField(
                        value = songTitle,
                        onValueChange = {songTitle = it},
                        label = {Text("Song Title")}
                    )

                    OutlinedTextField(
                        value = artistName,
                        onValueChange = {artistName = it},
                        label = {Text("Artist Name")}
                    )

                    OutlinedTextField(
                        value = rating,
                        onValueChange = {rating = it},
                        label = {Text("Rating (1-5)")}
                    )

                    OutlinedTextField(
                        value = comments,
                        onValueChange = {comments = it},
                        label = {Text("Comments")}
                    )

                    Row{
                        Button(
                            onClick = {
                            }
                        ) {

                        Text("Save")}
                    }

                    Button(
                        onClick = {
                            finish()
                        }
                    ) {

                        Text("Home")}
                }

                }
            }
        }
    }

