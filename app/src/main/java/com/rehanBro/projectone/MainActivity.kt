package com.rehanBro.projectone

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.graphics.Color
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity() {
    private val colorPalette = arrayOf(
        "#0077B6", // Dark Blue (Primary)
        "#00B4D8", // Light Blue (Accent)
        "#90E0EF", // Pale Cyan
        "#00509E", // Deep Indigo
        "#6A057F"  // Violet/Purple
    )
    private var currentColorIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val textViewInfo = findViewById<TextView>(R.id.textViewInfo)
        val buttonChangeColor = findViewById<Button>(R.id.buttonChangeColor)
        textViewInfo.setTextColor(Color.parseColor(colorPalette[currentColorIndex]))

        // 2. Set the click listener on the button
        buttonChangeColor.setOnClickListener {
            // 3. Move to the next color in the sequence
            currentColorIndex = (currentColorIndex + 1) % colorPalette.size

            // Get the next color string from the palette
            val nextColorString = colorPalette[currentColorIndex]

            // Convert the hex string to an Android Color integer and set it
            textViewInfo.setTextColor(nextColorString.toColorInt())
        }
    }
}