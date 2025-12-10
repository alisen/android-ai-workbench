package com.example.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun UserList(users: List<String>) {
    Column {
        // BUG: Intentional IndexOutOfBoundsException
        // This will crash if the list is empty, but Previews often hide this until interaction
        Text(text = "First User: ${users[0]}") 
        
        users.forEach { user ->
            Text(text = user)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBrokenScreen() {
    // BUG: Passing empty list triggers the crash in the preview render
    UserList(users = emptyList())
}