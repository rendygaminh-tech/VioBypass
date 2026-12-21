package com.viobypass.app

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.ViewGroup
import java.util.concurrent.Executors

class MainActivity : Activity() {

    private val purple = Color.rgb(139, 92, 246)
    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 40, 24, 20)
            setBackgroundColor(Color.rgb(15, 10, 27))
        }

        val title = TextView(this).apply {
            text = "VioBypass"
            textSize = 30f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "SMART LINK RESOLVER"
            textSize = 11f
            setTextColor(purple)
        }

        val description = TextView(this).apply {
            text = "One Link. One Tap."
            textSize = 23f
            setTextColor(Color.WHITE)
            setPadding(0, 45, 0, 20)
        }

        val input = EditText(this).apply {
            hint = "Paste your link here..."
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            setPadding(18, 15, 18, 15)
            background = GradientDrawable().apply {
                setColor(Color.rgb(37, 25, 57))
                cornerRadius = 20f
                setStroke(2, purple)
            }
        }

        val button = Button(this).apply {
            text = "PROCESS LINK"
            setTextColor(Color.WHITE)
            setBackgroundColor(purple)
        }

        val result = TextView(this).apply {
            text = "Destination URL will appear here."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, 25, 0, 15)
        }

        val copy = Button(this).apply {
            text = "COPY RESULT"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(65, 45, 95))
            isEnabled = false
        }

        var resolvedUrl = ""

        button.setOnClickListener {
            val link = input.text.toString().trim()

            if (!link.startsWith("https://") &&
                !link.startsWith("http://")) {
                Toast.makeText(
                    this,
                    "Masukkan URL HTTP/HTTPS yang valid",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            button.isEnabled = false
            result.text = "Memproses link..."

            executor.execute {
                try {
                    val destination = LinkResolver.resolve(link)

                    runOnUiThread {
                        resolvedUrl = destination
                        result.text = "DESTINATION URL:\n\n$destination"
                        copy.isEnabled = true
                        button.isEnabled = true
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        result.text = "Gagal memproses link: ${e.message}"
                        button.isEnabled = true
                    }
                }
            }
        }

        copy.setOnClickListener {
            val clipboard = getSystemService(CLIPBOARD_SERVICE)
                as android.content.ClipboardManager

            clipboard.setPrimaryClip(
                android.content.ClipData.newPlainText(
                    "Destination URL",
                    resolvedUrl
                )
            )

            Toast.makeText(this, "Link berhasil disalin", Toast.LENGTH_SHORT).show()
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(description)
        root.addView(input)

        root.addView(button, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 55
        ).apply {
            topMargin = 20
        })

        root.addView(result)
        root.addView(copy)

        setContentView(root)
    }

    override fun onDestroy() {
        executor.shutdownNow()
        super.onDestroy()
    }
}
