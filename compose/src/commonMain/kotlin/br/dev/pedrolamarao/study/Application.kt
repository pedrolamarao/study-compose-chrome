package br.dev.pedrolamarao.study

import androidx.compose.foundation.layout.Box
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun Application() {
    MaterialTheme {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Text("pedrolamarao.dev.br")
        }
    }
}
