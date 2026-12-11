
package com.jarvis.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(5, 8, 20))
        }

        val title = TextView(this).apply {
            text = "J.A.R.V.I.S"
            textSize = 34f
            setTextColor(Color.rgb(0, 170, 255))
            gravity = Gravity.CENTER
        }

        val core = TextView(this).apply {
            text = "◉"
            textSize = 110f
            setTextColor(Color.rgb(0, 170, 255))
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "SYSTÈME INITIALISÉ\n\nBonjour. Je suis JARVIS."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        screen.addView(title)
        screen.addView(core)
        screen.addView(status)

        setContentView(screen)
    }
}
