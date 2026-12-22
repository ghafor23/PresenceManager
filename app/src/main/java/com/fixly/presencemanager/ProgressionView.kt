package com.fixly.presencemanager // <-- GARDER VOTRE LIGNE package EXISTANTE

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

class ProgressionView(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    // Étape 5 : valeur de progression (0 à 100)
    private var progression = 75

    // Étape 2 : outils de dessin
    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.LTGRAY
        style = Paint.Style.STROKE
        strokeWidth = 18f
    }

    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(30, 58, 95)
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeWidth = 18f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(30, 58, 95)
        textSize = 44f
        textAlign = Paint.Align.CENTER
    }

    // Étape 5 : modifier la valeur puis redessiner
    fun setProgressionValeur(valeur: Int) {
        progression = valeur.coerceIn(0, 100)
        invalidate()
    }

    // Étape 3 : dessin de la vue
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val cx = width / 2f
        val cy = height / 2f
        val radius = minOf(width, height) * 0.35f
        val bounds = RectF(cx - radius, cy - radius, cx + radius, cy + radius)

        canvas.drawOval(bounds, bgPaint)
        canvas.drawArc(bounds, -90f, 360f * progression / 100f, false, arcPaint)

        val baseline = cy - (textPaint.ascent() + textPaint.descent()) / 2f
        canvas.drawText("$progression %", cx, baseline, textPaint)
    }
}