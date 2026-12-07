

package com.mohansweets.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var root: LinearLayout

    private val maroon = Color.rgb(128, 0, 32)
    private val cream = Color.rgb(255, 248, 240)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.setPadding(28, 35, 28, 35)
        root.setBackgroundColor(cream)

        setContentView(root)
        showHome()
    }

    private fun showHome() {
        root.removeAllViews()
        root.gravity = Gravity.CENTER

        val title = TextView(this)
        title.text = "MOHAN SWEETS"
        title.textSize = 30f
        title.setTextColor(maroon)
        title.gravity = Gravity.CENTER
        title.setTypeface(null, 1)
        root.addView(title)

        val tagline = TextView(this)
        tagline.text = "SINCE 1988"
        tagline.textSize = 16f
        tagline.gravity = Gravity.CENTER
        tagline.setTextColor(Color.DKGRAY)
        root.addView(tagline)

        val welcome = TextView(this)
        welcome.text =
            "\nWelcome to Mohan Sweets!\n\nOrder your favourite sweets and snacks."
        welcome.textSize = 19f
        welcome.gravity = Gravity.CENTER
        welcome.setTextColor(Color.BLACK)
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
            button.setBackgroundColor(maroon)
            button.isClickable = true
            button.isFocusable = true

            button.setOnClickListener {
                showCategory(item)
            }

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                65
            )
            params.setMargins(0, 12, 0, 4)
            root.addView(button, params)
        }
    }

    private fun showCategory(category: String) {
        root.removeAllViews()
        root.gravity = Gravity.CENTER

        val title = TextView(this)
        title.text = category
        title.textSize = 27f
        title.setTextColor(maroon)
        title.gravity = Gravity.CENTER
        title.setTypeface(null, 1)
        root.addView(title)

        val message = TextView(this)
        message.text = "\nWelcome to $category!\n\nProducts will appear here."
        message.textSize = 19f
        message.setTextColor(Color.DKGRAY)
        message.gravity = Gravity.CENTER
        root.addView(message)

        val back = TextView(this)
        back.text = "← Back to Home"
        back.textSize = 18f
        back.gravity = Gravity.CENTER
        back.setTextColor(Color.WHITE)
        back.setBackgroundColor(maroon)
        back.isClickable = true
        back.isFocusable = true

        back.setOnClickListener {
            showHome()
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            65
        )
        params.setMargins(0, 35, 0, 0)
        root.addView(back, params)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        showHome()
    }
}
