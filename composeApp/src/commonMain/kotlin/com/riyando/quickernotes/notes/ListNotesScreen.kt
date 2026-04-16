package com.riyando.quickernotes.notes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.riyando.quickernotes.model.Note

@Composable
fun ListNotesScreen(list: List<Note>) {
    LazyColumn(modifier = Modifier.fillMaxWidth()) {
        items(items = list) {
            NoteItem(note = it)
        }
    }
}

fun getRandomColor(): Color {
    val random = (155..255).random()
    return Color(red = random, green = random, blue = random)
}

@Composable
fun NoteItem(note: Note) {
    Box(
        modifier = Modifier.padding(all = 8.dp).fillMaxWidth()
            .clip(shape = RoundedCornerShape(size = 8.dp)).background(color = getRandomColor())
            .padding(all = 8.dp)
    ) {
        Text(text = note.title, fontSize = 20.sp)
    }
}

@Composable
@Preview
fun PreviewList() {
    ListNotesScreen(
        list = listOf(
            Note(
                "This is the first note that i want to show to the users",
                "Description"
            )
        )
    )
}
