package com.example.kotlin101

import android.graphics.*
import com.squareup.picasso.Transformation

class RoundedCornersTransformation(private val radius: Int, private val margin: Int) : Transformation {

    override fun transform(source: Bitmap): Bitmap {
        val paint = Paint()
        paint.shader = BitmapShader(source, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
        paint.isAntiAlias = true

        val output = Bitmap.createBitmap(source.width, source.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        canvas.drawRoundRect(
            margin.toFloat(),
            margin.toFloat(),
            (source.width - margin).toFloat(),
            (source.height - margin).toFloat(),
            radius.toFloat(),
            radius.toFloat(),
            paint
        )

        if (source != output) {
            source.recycle()
        }

        return output
    }

    override fun key(): String {
        return "rounded_corners_" + radius + "_" + margin
    }
}
