package com.alibook.vpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(3, 5, 18)
    private val cyan = Color.rgb(0, 220, 245)
    private val purple = Color.rgb(150, 45, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(22, 24, 22, 16)
            setBackgroundColor(bg)
        }

        fun text(value: String, size: Float, color: Int) =
            TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
            }

        val header = text("🛡 Alibook VPN", 27f, Color.WHITE)
        header.setTypeface(null, Typeface.BOLD)
        root.addView(header)

        root.addView(
            text("A Better Internet Experience", 13f, cyan)
        )

        val space = Space(this)
        root.addView(space, LinearLayout.LayoutParams(1, 45))

        val connect = Button(this).apply {
            text = "⏻\nاتصال"
            textSize = 25f
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.rgb(10, 15, 42))
                setStroke(5, purple)
            }
        }

        root.addView(connect, LinearLayout.LayoutParams(230, 230))

        connect.setOnClickListener {
            Toast.makeText(
                this,
                "موتور اتصال هنوز راه‌اندازی نشده است",
                Toast.LENGTH_SHORT
            ).show()
        }

        root.addView(
            text("00:00:00", 23f, cyan)
        )

        root.addView(Space(this), LinearLayout.LayoutParams(1, 35))

        val server = Button(this).apply {
            text = "🌐   Germany - آلمان   ›\nآماده برای شروع"
            textSize = 17f
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.rgb(7, 24, 43))
                cornerRadius = 28f
                setStroke(2, cyan)
            }
        }

        root.addView(
            server,
            LinearLayout.LayoutParams(-1, 85)
        )

        server.setOnClickListener {
            Toast.makeText(
                this,
                "بخش انتخاب سرورها به‌زودی",
                Toast.LENGTH_SHORT
            ).show()
        }

        root.addView(Space(this), LinearLayout.LayoutParams(1, 25))

        root.addView(
            text("سرعت       مصرف دیتا       پینگ", 17f, cyan)
        )

        root.addView(
            text("--           0.0 B           -- ms", 17f, Color.WHITE)
        )

        root.addView(Space(this), LinearLayout.LayoutParams(1, 35))

        root.addView(
            text("0.0 / 0 GiB", 25f, Color.WHITE)
        )

        root.addView(
            text("حجم مصرفی باقی‌مانده", 15f, Color.LTGRAY)
        )

        root.addView(Space(this), LinearLayout.LayoutParams(1, 40))

        root.addView(
            text("خانه                  سرورها                  بیشتر",
                17f, cyan)
        )

        setContentView(root)
    }
}
