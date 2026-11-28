package com.sync.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private val PlaceholderPalettes = listOf(
    Color(0xFFFF5F6D) to Color(0xFFFFC371),
    Color(0xFF5B86E5) to Color(0xFF36D1DC),
    Color(0xFF9D50BB) to Color(0xFF6E48AA),
    Color(0xFF11998E) to Color(0xFF38EF7D),
    Color(0xFFF7971E) to Color(0xFFFFD200),
    Color(0xFF4568DC) to Color(0xFFB06AB3),
)

/** 앨범 아트가 없을 때 쓰는 그레디언트 자리표시자. [seed] 로 색을 고른다. */
@Composable
fun ArtworkPlaceholder(
    seed: Int,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 10.dp,
) {
    val (start, end) = PlaceholderPalettes[Math.floorMod(seed, PlaceholderPalettes.size)]
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(Brush.linearGradient(listOf(start, end))),
    )
}
