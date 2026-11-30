package com.dream.hyoja.presentation.cafe

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

@Composable
fun CafeOrderTotal(total: Int, color: Color, fontFamily: FontFamily) {
    Box(modifier = Modifier.fillMaxHeight(), contentAlignment = Alignment.Center) {
        Text(
            text = total.toString(),
            color = color,
            fontFamily = fontFamily,
            fontSize = with(LocalDensity.current) { 15.dp.toSp() },
            maxLines = 1
        )
    }
}
