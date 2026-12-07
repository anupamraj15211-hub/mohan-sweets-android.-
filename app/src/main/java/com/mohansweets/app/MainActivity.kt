package com.mohansweets.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.setPadding(28, 35, 28, 35)
        root.setBackgroundColor(Color.rgb(255, 248, 240))

        val title = TextView(this)
        title.text = "MOHAN SWEETS"
        title.textSize = 30f
        title.setTextColor(Color.rgb(128, 0, 32))
        title.gravity = Gravity.CENTER
        title.setTypeface(null, 1)

        val tagline = TextView(this)
        tagline.text = "SINCE 1988"
        tagline.textSize = 16f
        tagline.gravity = Gravity.CENTER
        tagline.setTextColor(Color.DKGRAY)

        val welcome = TextView(this)
        welcome.text = "\nWelcome to Mohan Sweets!\n\nOrder your favourite sweets and snacks."
        welcome.textSize = 19f
        welcome.gravity = Gravity.CENTER
        welcome.setTextColor(Color.BLACK)

        root.addView(title)
        root.addView(tagline)
        root.addView(welcome)

        val items = listOf(
            "Fresh Sweets",
            "Namkeen & Snacks",
            "Cakes & Bakery",
            "Gift Hampers"
        )

        for (item in items) {
            val button = TextView(this)
            button.text = item
            button.textSize = 18f
            button.gravity = Gravity.CENTER
            button.setTextColor(Color.WHITE)
            button.setBackgroundColor(Color.rgb(128, 0, 32))

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                65
            )
            params.setMargins(0, 12, 0, 4)
            root.addView(button, params)
        }

        setContentView(root)
    }
}
