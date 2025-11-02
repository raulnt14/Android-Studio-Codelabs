package com.example.cuadrantes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cuadrantes.ui.theme.CuadrantesCodelabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CuadrantesCodelabTheme {
                Surface (modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    App()
                }
            }
        }
    }
}

@Composable
fun App(modifier: Modifier = Modifier) {
    Column(Modifier.fillMaxSize()) {
        Row (
            modifier = modifier.weight(1f)
        ) {
            cuadrante (stringResource(R.string.title1),
                stringResource(R.string.text1),
                Color(0xFFEADDFF),
                modifier.weight(1f)
            )
            cuadrante (stringResource(R.string.title2),
                stringResource(R.string.text2),
                Color(0xFFD0BCFF),
                modifier.weight(1f)
            )
        }

        Row (
            modifier = modifier.weight(1f)
        ) {
            cuadrante (stringResource(R.string.title3),
                stringResource(R.string.text3),
                Color(0xFFB69DF8),
                modifier.weight(1f)
            )
            cuadrante (stringResource(R.string.title4),
                stringResource(R.string.text4),
                Color(0xFFF6EDFF),
                modifier.weight(1f)
            )
        }
    }
}

@Composable
fun cuadrante (title: String, text: String, color: Color ,modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(bottom = 16.dp),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = text,
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    CuadrantesCodelabTheme {
        App()
    }
}