package com.example.simplegame

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class GameActivity : AppCompatActivity() {

    var correctAnswer = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        val txtLevel = findViewById<TextView>(R.id.txtLevel)
        val txtQuestion = findViewById<TextView>(R.id.txtQuestion)
        val edtAnswer = findViewById<EditText>(R.id.edtAnswer)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        val language = intent.getStringExtra("language") ?: "English"
        val level = intent.getStringExtra("level") ?: "Easy"

        // 🌍 دالة ترجمة النصوص
        fun t(ar: String, en: String) =
            if (language == "Arabic") ar else en

        // 📌 ترجمة اسم المستوى فقط (مش تغيير المستوى نفسه)
        val levelText = when (level) {
            "Easy" -> t("سهل", "Easy")
            "Medium" -> t("متوسط", "Medium")
            "Hard" -> t("صعب", "Hard")
            else -> level
        }

        txtLevel.text = if (language == "Arabic")
            "المستوى: $levelText"
        else
            "Level: $levelText"

        btnCheck.text = t("تحقق", "Check")



        val num1: Int
        val num2: Int
        val operator: String

        when (level) {

            // 🟢 Easy → جمع فقط
            "Easy" -> {
                num1 = Random.nextInt(1, 10)
                num2 = Random.nextInt(1, 10)
                operator = "+"
                correctAnswer = num1 + num2
            }

            // 🟡 Medium → جمع + طرح
            "Medium" -> {
                val ops = listOf("+", "-")
                operator = ops.random()

                num1 = Random.nextInt(10, 50)
                num2 = Random.nextInt(1, 20)

                correctAnswer = when (operator) {
                    "+" -> num1 + num2
                    "-" -> num1 - num2
                    else -> num1 + num2
                }
            }

            // 🔴 Hard → كل العمليات (جمع + طرح + ضرب + قسمة)
            "Hard" -> {
                val ops = listOf("+", "-", "×", "÷")
                operator = ops.random()

                num1 = Random.nextInt(10, 100)
                num2 = Random.nextInt(1, 20)

                correctAnswer = when (operator) {

                    "+" -> num1 + num2

                    "-" -> num1 - num2

                    "×" -> num1 * num2

                    "÷" -> {
                        // حتى ما يصير كسر عشري
                        val safeNum2 = if (num2 == 0) 1 else num2
                        num1 / safeNum2
                    }

                    else -> num1 + num2
                }
            }

            else -> {
                num1 = 5
                num2 = 3
                operator = "+"
                correctAnswer = 8
            }
        }

        // 🧾 عرض السؤال حسب اللغة
        txtQuestion.text = if (language == "Arabic") {
            "$num1 $operator $num2 = ؟"
        } else {
            "$num1 $operator $num2 = ?"
        }

        // ✔ التحقق من الإجابة
        btnCheck.setOnClickListener {

            val answer = edtAnswer.text.toString().toIntOrNull()

            if (answer == null) {
                txtResult.text = t("أدخل رقم صحيح", "Enter valid number")
                return@setOnClickListener
            }

            txtResult.text = if (answer == correctAnswer) {
                t("✔ صحيح", "✔ Correct")
            } else {
                t("✘ خطأ", "✘ Wrong")
            }
        }
    }
}