package com.sync.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.sync.music.ui.theme.SyncTheme

/**
 * Stage 1: 반투명 배경 + 헤어라인 테두리의 단순 표면.
 * Stage 5 에서 Backdrop(Liquid Glass) 구현으로 교체하며, 이 구현은 미지원 OS 용 폴백으로 남긴다.
 */
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = SyncTheme.colors
    Box(
        modifier = modifier
            .clip(shape)
            .background(colors.glassContainer, shape)
            .border(0.5.dp, colors.glassBorder, shape),
        content = content,
    )
}
