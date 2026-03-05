package com.surajkamble.stackedui.ui.modifier

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.zIndex
import kotlin.math.absoluteValue

@Composable
fun Modifier.stackedCarouselTransition(
    pageOffset: Float,
    overlapFactor: Float = 0.7f
): Modifier {
    val absPageOffset = pageOffset.absoluteValue

    return this
        .graphicsLayer {
            val scale = 1f - (0.15f * absPageOffset)
            scaleX = scale.coerceIn(0.85f, 1f)
            scaleY = scale.coerceIn(0.85f, 1f)

            translationX = if (pageOffset < 0f) {
                pageOffset * size.width * overlapFactor
            } else {
                0f
            }
            alpha = 1f - (0.3f * absPageOffset).coerceIn(0f, 1f)
        }
        .zIndex(pageOffset)
}