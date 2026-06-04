package com.example.simplegame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStart = findViewById<Button>(R.id.btnStart)

        val languageGroup = findViewById<RadioGroup>(R.id.languageGroup)
        val levelGroup = findViewById<RadioGroup>(R.id.levelGroup)

        btnStart.setOnClickListener {

            // 🌍 تحديد اللغة المختارة
            val selectedLanguageId = languageGroup.checkedRadioButtonId
            val selectedLanguageButton = findViewById<RadioButton>(selectedLanguageId)
            val language = selectedLanguageButton.text.toString()

            // 📊 تحديد المستوى المختار
            val selectedLevelId = levelGroup.checkedRadioButtonId
            val selectedLevelButton = findViewById<RadioButton>(selectedLevelId)
            val level = selectedLevelButton.text.toString()

            val intent = Intent(this, GameActivity::class.java)

            intent.putExtra("language", language)
            intent.putExtra("level", level)

            startActivity(intent)
        }
    }
}