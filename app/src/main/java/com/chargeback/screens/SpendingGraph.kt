package com.chargeback.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.chargeback.ui.theme.BackGroundBlue

@Composable
fun SpendingGraph() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
    ) {
        val width = size.width
        val height = size.height
        val padding = 16.dp.toPx()

        // Data points for current period (blue line) - shorter period, stops earlier
        val currentData = listOf(0.3f, 0.4f, 0.35f, 0.5f, 0.6f, 0.7f, 0.85f, 0.9f)
        // Data points for previous period (gray line) - full period
        val previousData = listOf(0.2f, 0.25f, 0.3f, 0.35f, 0.4f, 0.45f, 0.5f, 0.55f, 0.6f, 0.65f)

        // Calculate stepX based on the longer line (previous period) so both lines scale correctly
        val stepX = (width - padding * 2) / (previousData.size - 1)

        // Helper function to create smooth curve path
        fun createSmoothPath(data: List<Float>): Path {
            val path = Path()
            val points = data.mapIndexed { index, value ->
                val x = padding + index * stepX
                val y = height - padding - (value * (height - padding * 2))
                Offset(x, y)
            }
            
            if (points.isEmpty()) return path
            
            path.moveTo(points[0].x, points[0].y)
            
            for (i in 0 until points.size - 1) {
                val current = points[i]
                val next = points[i + 1]
                
                // Calculate control points for smooth curve using cubic Bezier
                val controlPoint1X: Float
                val controlPoint1Y: Float
                val controlPoint2X: Float
                val controlPoint2Y: Float
                
                if (i == 0) {
                    // First segment: smooth start
                    val dx = (next.x - current.x) * 0.4f
                    controlPoint1X = current.x + dx
                    controlPoint1Y = current.y
                    controlPoint2X = next.x - dx * 0.5f
                    controlPoint2Y = next.y
                } else if (i == points.size - 2) {
                    // Last segment: smooth end
                    val prev = points[i - 1]
                    val dx = (next.x - current.x) * 0.4f
                    controlPoint1X = current.x + (next.x - prev.x) * 0.2f
                    controlPoint1Y = current.y + (next.y - prev.y) * 0.2f
                    controlPoint2X = next.x - dx * 0.5f
                    controlPoint2Y = next.y
                } else {
                    // Middle segments: smooth transitions using neighboring points
                    val prev = points[i - 1]
                    val nextNext = points[i + 2]
                    
                    // Calculate tangent direction from previous to next point
                    val tangentX = (nextNext.x - prev.x) * 0.15f
                    val tangentY = (nextNext.y - prev.y) * 0.15f
                    
                    // Control point 1: smooth entry into current point
                    controlPoint1X = current.x + tangentX
                    controlPoint1Y = current.y + tangentY
                    
                    // Control point 2: smooth exit from next point
                    controlPoint2X = next.x - tangentX
                    controlPoint2Y = next.y - tangentY
                }
                
                path.cubicTo(
                    controlPoint1X, controlPoint1Y,
                    controlPoint2X, controlPoint2Y,
                    next.x, next.y
                )
            }
            
            return path
        }

        // Draw previous period line (gray) - smooth curve
        val previousPath = createSmoothPath(previousData)
        drawPath(
            path = previousPath,
            color = Color(0xFFE0E0E0),
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
        )

        // Draw current period filled area (blue gradient area) - smooth curve
        val currentPathForFill = createSmoothPath(currentData).apply {
            // Close the path to create filled area
            val lastX = padding + (currentData.size - 1) * stepX
            lineTo(lastX, height - padding)
            lineTo(padding, height - padding)
            close()
        }
        drawPath(
            path = currentPathForFill,
            color = BackGroundBlue.copy(alpha = 0.2f)
        )

        // Draw current period line (blue) - smooth curve
        val currentLinePath = createSmoothPath(currentData)
        drawPath(
            path = currentLinePath,
            color = BackGroundBlue,
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
        )

        // Draw current point indicator (blue dot at the end)
        val lastIndex = currentData.size - 1
        val lastX = padding + lastIndex * stepX
        val lastY = height - padding - (currentData.last() * (height - padding * 2))
        val endPoint = Offset(lastX, lastY)
        
        drawCircle(
            color = BackGroundBlue,
            radius = 6.dp.toPx(),
            center = endPoint
        )
        drawCircle(
            color = Color.White,
            radius = 3.dp.toPx(),
            center = endPoint
        )
        
        // Draw vertical dotted line from blue line endpoint down to bottom
        val dottedLinePath = Path().apply {
            moveTo(endPoint.x, endPoint.y)
            lineTo(endPoint.x, height - padding)
        }
        drawPath(
            path = dottedLinePath,
            color = BackGroundBlue,
            style = Stroke(
                width = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(
                    intervals = floatArrayOf(8.dp.toPx(), 4.dp.toPx()),
                    phase = 0f
                )
            )
        )
    }
}