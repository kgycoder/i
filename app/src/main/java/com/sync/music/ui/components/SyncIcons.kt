package com.sync.music.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sync.music.ui.theme.SyncTheme

/**
 * 직접 그린 24x24 벡터 아이콘 (SF Symbols 와 비슷한 스트로크 스타일, 에셋 복제 없음).
 * 색은 Black 으로 그리고 [SyncIcon] 에서 tint 한다.
 */
object SyncIcons {
    val Home: ImageVector by lazy {
        icon("Home") {
            stroke {
                moveTo(3.5f, 11.2f); lineTo(12f, 4f); lineTo(20.5f, 11.2f)
                moveTo(5.8f, 9.5f); lineTo(5.8f, 19f); quadTo(5.8f, 20.2f, 7f, 20.2f)
                lineTo(9.8f, 20.2f); lineTo(9.8f, 14.5f); lineTo(14.2f, 14.5f); lineTo(14.2f, 20.2f)
                lineTo(17f, 20.2f); quadTo(18.2f, 20.2f, 18.2f, 19f); lineTo(18.2f, 9.5f)
            }
        }
    }
    val Grid: ImageVector by lazy {
        icon("Grid") {
            stroke {
                roundRect(4f, 4f, 10.5f, 10.5f, 2f)
                roundRect(13.5f, 4f, 20f, 10.5f, 2f)
                roundRect(4f, 13.5f, 10.5f, 20f, 2f)
                roundRect(13.5f, 13.5f, 20f, 20f, 2f)
            }
        }
    }
    val Radio: ImageVector by lazy {
        icon("Radio") {
            stroke {
                moveTo(8.4f, 8.6f); quadTo(6.8f, 12f, 8.4f, 15.4f)
                moveTo(5.6f, 6f); quadTo(2.6f, 12f, 5.6f, 18f)
                moveTo(15.6f, 8.6f); quadTo(17.2f, 12f, 15.6f, 15.4f)
                moveTo(18.4f, 6f); quadTo(21.4f, 12f, 18.4f, 18f)
            }
            fill { circle(12f, 12f, 2.2f) }
        }
    }
    val Library: ImageVector by lazy {
        icon("Library") {
            stroke {
                moveTo(3.5f, 7f); lineTo(12.5f, 7f)
                moveTo(3.5f, 12f); lineTo(10.5f, 12f)
                moveTo(3.5f, 17f); lineTo(8.5f, 17f)
                moveTo(18.8f, 17f); lineTo(18.8f, 6.4f); quadTo(18.8f, 5.8f, 19.4f, 6f); lineTo(21f, 6.6f)
            }
            fill { circle(16.2f, 17.2f, 2.6f) }
        }
    }
    val Search: ImageVector by lazy {
        icon("Search") {
            stroke {
                circle(10.5f, 10.5f, 6.2f)
                moveTo(15.2f, 15.2f); lineTo(20f, 20f)
            }
        }
    }
    val Menu: ImageVector by lazy {
        icon("Menu") {
            stroke(2f) {
                moveTo(4f, 7f); lineTo(20f, 7f)
                moveTo(4f, 12f); lineTo(20f, 12f)
                moveTo(4f, 17f); lineTo(20f, 17f)
            }
        }
    }
    val Play: ImageVector by lazy {
        icon("Play") { solid { moveTo(7.5f, 5f); lineTo(7.5f, 19f); lineTo(19f, 12f); close() } }
    }
    val Pause: ImageVector by lazy {
        icon("Pause") {
            solid {
                moveTo(7f, 5f); lineTo(10.2f, 5f); lineTo(10.2f, 19f); lineTo(7f, 19f); close()
                moveTo(13.8f, 5f); lineTo(17f, 5f); lineTo(17f, 19f); lineTo(13.8f, 19f); close()
            }
        }
    }
    val Forward: ImageVector by lazy {
        icon("Forward") {
            solid {
                moveTo(4.5f, 6f); lineTo(4.5f, 18f); lineTo(14.5f, 12f); close()
                moveTo(17f, 5.8f); lineTo(19.5f, 5.8f); lineTo(19.5f, 18.2f); lineTo(17f, 18.2f); close()
            }
        }
    }
    val ChevronDown: ImageVector by lazy {
        icon("ChevronDown") { stroke(2f) { moveTo(6f, 9.5f); lineTo(12f, 15.5f); lineTo(18f, 9.5f) } }
    }
    val ChevronLeft: ImageVector by lazy {
        icon("ChevronLeft") { stroke(2f) { moveTo(15f, 5f); lineTo(8f, 12f); lineTo(15f, 19f) } }
    }
    val ChevronRight: ImageVector by lazy {
        icon("ChevronRight") { stroke(2f) { moveTo(9f, 5f); lineTo(16f, 12f); lineTo(9f, 19f) } }
    }
    val Note: ImageVector by lazy {
        icon("Note") {
            stroke { moveTo(15.8f, 17f); lineTo(15.8f, 5f); quadTo(15.8f, 4.4f, 16.4f, 4.6f); lineTo(19.6f, 5.7f) }
            fill { circle(12.6f, 17.2f, 3.2f) }
        }
    }
    val Download: ImageVector by lazy {
        icon("Download") {
            stroke {
                moveTo(12f, 4f); lineTo(12f, 15f)
                moveTo(7.5f, 11f); lineTo(12f, 15.5f); lineTo(16.5f, 11f)
                moveTo(5f, 19.5f); lineTo(19f, 19.5f)
            }
        }
    }
    val Person: ImageVector by lazy {
        icon("Person") {
            stroke {
                circle(12f, 8.5f, 3.8f)
                moveTo(5f, 20f); quadTo(5f, 14.5f, 12f, 14.5f); quadTo(19f, 14.5f, 19f, 20f)
            }
        }
    }
    val Album: ImageVector by lazy {
        icon("Album") {
            stroke {
                roundRect(4f, 4f, 20f, 20f, 3f)
                circle(12f, 12f, 4f)
            }
        }
    }
}

private fun icon(name: String, block: ImageVector.Builder.() -> Unit): ImageVector =
    ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f).apply(block).build()

private fun ImageVector.Builder.stroke(width: Float = 1.8f, block: PathBuilder.() -> Unit) {
    path(
        fill = null,
        stroke = SolidColor(Color.Black),
        strokeLineWidth = width,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathBuilder = block,
    )
}

private fun ImageVector.Builder.fill(block: PathBuilder.() -> Unit) {
    path(fill = SolidColor(Color.Black), pathBuilder = block)
}

/** 채움 + 둥근 외곽선으로 모서리를 부드럽게 만든 솔리드 도형 */
private fun ImageVector.Builder.solid(block: PathBuilder.() -> Unit) {
    path(
        fill = SolidColor(Color.Black),
        stroke = SolidColor(Color.Black),
        strokeLineWidth = 1.6f,
        strokeLineJoin = StrokeJoin.Round,
        pathBuilder = block,
    )
}

private fun PathBuilder.circle(cx: Float, cy: Float, r: Float) {
    moveTo(cx - r, cy)
    arcToRelative(r, r, 0f, true, true, 2 * r, 0f)
    arcToRelative(r, r, 0f, true, true, -2 * r, 0f)
    close()
}

private fun PathBuilder.roundRect(l: Float, t: Float, r: Float, b: Float, cr: Float) {
    moveTo(l + cr, t)
    lineTo(r - cr, t); quadTo(r, t, r, t + cr)
    lineTo(r, b - cr); quadTo(r, b, r - cr, b)
    lineTo(l + cr, b); quadTo(l, b, l, b - cr)
    lineTo(l, t + cr); quadTo(l, t, l + cr, t)
    close()
}

@Composable
fun SyncIcon(
    icon: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = SyncTheme.colors.labelPrimary,
    size: Dp = 24.dp,
) {
    Image(
        imageVector = icon,
        contentDescription = contentDescription,
        modifier = modifier.size(size),
        colorFilter = ColorFilter.tint(tint),
    )
}
