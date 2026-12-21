
package com.viobypass.app

import android.app.Activity
import android.os.Bundle
import android.content.ClipData
import android.content.ClipboardManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.text.InputType
import java.util.concurrent.Executors

class MainActivity : Activity() {

    private val purple = Color.rgb(157, 65, 255)
    private val lightPurple = Color.rgb(190, 120, 255)
    private val bg = Color.rgb(7, 5, 18)
    private val cardBg = Color.rgb(17, 11, 34)
    private val executor = Executors.newSingleThreadExecutor()

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun shape(
        color: Int,
        stroke: Int = 0,
        radius: Int = 20
    ) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
        if (stroke != 0) setStroke(dp(1), stroke)
    }

    private fun label(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) typeface = Typeface.DEFAULT_BOLD
    }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(
            1, dp(height)
        )
    }

    private fun card(): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(20))
            background = shape(cardBg, Color.rgb(65, 30, 110))
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
            isFillViewport = true
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(25))
        }

        // HEADER
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = TextView(this).apply {
            text = "⛓"
            textSize = 34f
            gravity = Gravity.CENTER
            setTextColor(lightPurple)
            background = shape(cardBg, purple, 18)
            layoutParams = LinearLayout.LayoutParams(dp(60), dp(60))
        }

        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(13), 0, 0, 0)
        }

        val brandName = label("VioBypass", 27f, Color.WHITE, true)
        val brandSub = label("SMART LINK RESOLVER", 11f, lightPurple, true)

        brand.addView(brandName)
        brand.addView(brandSub)

        val settings = TextView(this).apply {
            text = "⚙"
            textSize = 27f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = shape(cardBg, purple, 18)
            layoutParams = LinearLayout.LayoutParams(dp(58), dp(58)).apply {
                gravity = Gravity.CENTER_VERTICAL
            }
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Settings coming soon",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        header.addView(logo)
        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(settings)

        root.addView(header)
        root.addView(space(48))

        // HERO
        root.addView(
            label("One Link. One Tap.", 27f, Color.WHITE, true)
        )
        root.addView(space(9))
        root.addView(
            label(
                "Resolve short links and discover their destination.",
                14f,
                Color.LTGRAY
            )
        )

        root.addView(space(26))

        // INPUT CARD
        val inputCard = card()

        inputCard.addView(
            label("🔗  ENTER YOUR LINK", 15f, lightPurple, true)
        )

        inputCard.addView(space(20))

        val input = EditText(this).apply {
            hint = "Paste your link here..."
            textSize = 15f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setSingleLine(true)
            inputType = InputType.TYPE_CLASS_TEXT or
                InputType.TYPE_TEXT_VARIATION_URI
            setPadding(dp(16), dp(17), dp(16), dp(17))
            background = shape(bg, purple, 18)
        }

        inputCard.addView(input)

        inputCard.addView(space(18))

        val process = TextView(this).apply {
            text = "✦   PROCESS LINK"
            textSize = 16f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            background = GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                intArrayOf(
                    Color.rgb(174, 54, 255),
                    Color.rgb(104, 38, 220),
                    Color.rgb(180, 70, 255)
                )
            ).apply {
                cornerRadius = dp(17).toFloat()
            }
            layoutParams = LinearLayout.LayoutParams(
                -1, dp(65)
            )
        }

        inputCard.addView(process)
        inputCard.addView(space(22))

        // FEATURES
        val features = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            background = shape(bg, Color.rgb(55, 30, 90), 17)
            setPadding(dp(8), dp(17), dp(8), dp(17))
        }

        val featureData = listOf(
            "◆" to "Secure\nSafe browsing",
            "ϟ" to "Fast\nQuick resolve",
            "◎" to "Accurate\nDirect URL"
        )

        featureData.forEach { item ->
            val column = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
            }

            column.addView(
                label(item.first, 23f, purple, true)
            )
            column.addView(space(5))
            column.addView(
                label(item.second, 11f, Color.LTGRAY, true)
            )

            features.addView(
                column,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
        }

        inputCard.addView(features)
        root.addView(inputCard)

        root.addView(space(22))

        // DESTINATION CARD
        val resultCard = card()

        resultCard.addView(
            label("◎  DESTINATION URL", 16f, lightPurple, true)
        )

        resultCard.addView(space(22))

        val result = TextView(this).apply {
            text = "Destination URL will appear here."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(dp(14), dp(17), dp(14), dp(17))
            background = shape(bg, Color.rgb(65, 35, 110), 15)
            minHeight = dp(65)
            gravity = Gravity.CENTER_VERTICAL
        }

        resultCard.addView(result)
        resultCard.addView(space(17))

        val copy = TextView(this).apply {
            text = "▢   COPY RESULT"
            textSize = 16f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            background = shape(cardBg, purple, 16)
            layoutParams = LinearLayout.LayoutParams(-1, dp(60))
            isEnabled = false
        }

        resultCard.addView(copy)
        root.addView(resultCard)

        root.addView(space(22))

        // HOW IT WORKS
        val howCard = card()

        howCard.addView(
            label("✦  HOW IT WORKS", 16f, lightPurple, true)
        )
        howCard.addView(space(22))

        val steps = listOf(
            "01" to "Paste Link",
            "02" to "Tap Process",
            "03" to "Get Result"
        )

        steps.forEach { step ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }

            val number = TextView(this).apply {
                text = step.first
                textSize = 16f
                typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                background = shape(purple, radius = 30)
                layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
            }

            val info = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(15), 0, 0, 0)
            }

            info.addView(label(step.second, 15f, Color.WHITE, true))
            info.addView(space(4))

            val detail = when (step.first) {
                "01" -> "Enter your short link"
                "02" -> "Resolve HTTP redirects"
                else -> "View your destination URL"
            }

            info.addView(label(detail, 12f, Color.LTGRAY))

            row.addView(number)
            row.addView(info)

            howCard.addView(row)
            howCard.addView(space(17))
        }

        root.addView(howCard)
        root.addView(space(22))

        // PRIVACY
        val privacy = card()

        privacy.addView(
            label("◆  Your privacy matters", 15f, lightPurple, true)
        )
        privacy.addView(space(7))
        privacy.addView(
            label(
                "Links are processed on your device. No link history is stored.",
                12f,
                Color.LTGRAY
            )
        )

        root.addView(privacy)
        root.addView(space(25))

        val footer = label(
            "Made with ♥ by VioBypass Team",
            13f,
            Color.GRAY
        ).apply {
            gravity = Gravity.CENTER
        }

        root.addView(footer)

        scroll.addView(root)
        setContentView(scroll)

        var resolvedUrl = ""

        process.setOnClickListener {
            val link = input.text.toString().trim()
            val uri = android.net.Uri.parse(link)

            if (uri.scheme !in listOf("http", "https") ||
                uri.host.isNullOrBlank()) {
                Toast.makeText(
                    this,
                    "Masukkan URL yang valid",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            process.isEnabled = false
            process.text = "PROCESSING..."
            result.text = "Resolving destination..."

            executor.execute {
                try {
                    val destination = LinkResolver.resolve(link)

                    runOnUiThread {
                        resolvedUrl = destination
                        result.text = destination
                        copy.isEnabled = true
                        process.isEnabled = true
                        process.text = "✦   PROCESS LINK"
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        result.text = "Unable to resolve this link."
                        process.isEnabled = true
                        process.text = "✦   PROCESS LINK"
                    }
                }
            }
        }

        copy.setOnClickListener {
            if (resolvedUrl.isNotEmpty()) {
                val clipboard = getSystemService(CLIPBOARD_SERVICE)
                    as ClipboardManager

                clipboard.setPrimaryClip(
                    ClipData.newPlainText("Destination URL", resolvedUrl)
                )

                Toast.makeText(
                    this,
                    "Link copied!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onDestroy() {
        executor.shutdownNow()
        super.onDestroy()
    }
}

