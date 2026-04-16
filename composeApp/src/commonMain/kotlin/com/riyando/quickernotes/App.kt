package com.riyando.quickernotes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.riyando.quickernotes.notes.ListNotesScreen
import com.riyando.quickernotes.ui.theme.QuickNotesAppTheme
import org.jetbrains.compose.resources.painterResource
import quickernotes.composeapp.generated.resources.Res
import quickernotes.composeapp.generated.resources.rafiki

@Composable
@Preview
fun App() {
    // Starting point of the app
    QuickNotesAppTheme {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = {}, shape = CircleShape) {
                    Text(text = "+", fontSize = 18.sp)
                }
            }
        ) {
            Column(modifier = Modifier.padding(paddingValues = it)) {
                Text(
                    text = "Notes",
                    modifier = Modifier.fillMaxWidth().padding(all = 16.dp),
                    fontSize = 30.sp
                )
                EmptyView()
            }
        }
    }
}

@Composable
fun EmptyView() {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.align(Alignment.Center)) {
            Image(
                painter = painterResource(resource = Res.drawable.rafiki),
                contentDescription = null,
                modifier = Modifier.size(size = 200.dp)
            )
            Text(
                text = "Create your first note !",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontSize = 16.sp
            )
        }
    }
}