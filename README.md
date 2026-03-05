
```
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

```

![WhatsApp Image 2026-03-05 at 5 51 36 AM](https://github.com/user-attachments/assets/081a2fd2-dfb6-4b15-ba40-126fd27c1777)

https://github.com/user-attachments/assets/4b9b358e-0901-4468-b67e-7af6a9c8aabb
