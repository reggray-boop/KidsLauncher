package com.kidslauncher.app

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.RectF
import android.graphics.drawable.Drawable

/** A small battery outline whose fill shows the charge level. */
class BatteryDrawable(private val density: Float) : Drawable() {

    /** Battery percentage, 0..100. (Not called "level": Drawable already has a getLevel()/setLevel().) */
    var charge: Int = 100
        set(value) { field = value.coerceIn(0, 100); invalidateSelf() }

    var charging: Boolean = false
        set(value) { field = value; invalidateSelf() }

    private val outline = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Color.WHITE }
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }

    override fun draw(canvas: Canvas) {
        val b = bounds
        val stroke = 2f * density
        val nubW = 3f * density
        outline.strokeWidth = stroke

        val body = RectF(b.left + stroke / 2, b.top + stroke / 2, b.right - nubW - stroke / 2, b.bottom - stroke / 2)
        canvas.drawRoundRect(body, 3f * density, 3f * density, outline)

        // the little terminal on the right
        fill.color = Color.WHITE
        val nubH = b.height() * 0.4f
        canvas.drawRoundRect(
            RectF(body.right + stroke / 2, b.exactCenterY() - nubH / 2, b.right.toFloat(), b.exactCenterY() + nubH / 2),
            density, density, fill,
        )

        // the charge level
        val pad = stroke + 0.5f * density
        val inner = RectF(body.left + pad - stroke / 2, body.top + pad - stroke / 2, body.right - pad + stroke / 2, body.bottom - pad + stroke / 2)
        val width = inner.width() * (charge.coerceAtLeast(8) / 100f)
        fill.color = if (charging) Color.parseColor("#69F0AE") else Color.WHITE
        canvas.drawRoundRect(RectF(inner.left, inner.top, inner.left + width, inner.bottom), density, density, fill)
    }

    override fun getIntrinsicWidth() = (29 * density).toInt()
    override fun getIntrinsicHeight() = (15 * density).toInt()
    override fun setAlpha(alpha: Int) { outline.alpha = alpha; fill.alpha = alpha }
    override fun setColorFilter(colorFilter: ColorFilter?) { outline.colorFilter = colorFilter; fill.colorFilter = colorFilter }
    @Deprecated("Deprecated in Java")
    override fun getOpacity() = PixelFormat.TRANSLUCENT
}
