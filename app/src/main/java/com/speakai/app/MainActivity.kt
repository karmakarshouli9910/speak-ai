
package com.speakai.app

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.widget.*
import android.graphics.Color
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var ready = false
    private lateinit var input: EditText
    private lateinit var language: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)
        layout.gravity = Gravity.CENTER_HORIZONTAL
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "Speak AI"
        title.textSize = 32f
        title.setTextColor(Color.rgb(100, 40, 180))
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Type your message and let AI speak"
        subtitle.textSize = 16f
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        language = Spinner(this)
        val languages = arrayOf("Bengali", "Hindi", "English")
        language.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            languages
        )
        layout.addView(language)

        input = EditText(this)
        input.hint = "এখানে আপনার কথা লিখুন..."
        input.textSize = 19f
        input.minLines = 5
        input.gravity = Gravity.TOP
        layout.addView(input)

        val speak = Button(this)
        speak.text = "🔊 SPEAK"
        layout.addView(speak)

        speak.setOnClickListener {
            val message = input.text.toString().trim()
            if (message.isNotEmpty() && ready) {
                val locale = when (language.selectedItemPosition) {
                    0 -> Locale("bn", "IN")
                    1 -> Locale("hi", "IN")
                    else -> Locale.US
                }

                val result = tts?.setLanguage(locale)
                if (result == TextToSpeech.LANG_MISSING_DATA ||
                    result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Toast.makeText(
                        this,
                        "Language not supported",
                        Toast.LENGTH_LONG
                    ).show()
                } else {tts?.setPitch(0.85f)
tts?.setSpeechRate(0.9f)
                    tts?.speak(
                        message,
                        TextToSpeech.QUEUE_FLUSH,
                        null,
                        "SpeakAI"
                    )
                }
            } else if (!ready) {
                Toast.makeText(this, "Voice is loading", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please type something", Toast.LENGTH_SHORT).show()
            }
        }

        val stop = Button(this)
        stop.text = "STOP"
        layout.addView(stop)

        stop.setOnClickListener {
            tts?.stop()
        }

        setContentView(layout)
    }

    override fun onInit(status: Int) {
        ready = status == TextToSpeech.SUCCESS
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
