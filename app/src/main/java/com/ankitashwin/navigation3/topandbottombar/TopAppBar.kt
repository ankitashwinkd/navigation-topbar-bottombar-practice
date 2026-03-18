package com.ankitashwin.navigation3.topandbottombar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(modifier: Modifier = Modifier, title: String, showBack: Boolean, onBack:() -> Unit) {
    TopAppBar(
        title = { Text(title) },
        navigationIcon = { if(showBack){
            IconButton(onClick = {onBack()}) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Icon"
                )
            }
        }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Options"
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Options"
                )
            }

        }
    )
}