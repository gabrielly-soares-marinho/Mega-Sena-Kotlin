package com.example.megasena

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.button)
        val txtResult = findViewById<TextView>(R.id.txt_result)
        val editText = findViewById<EditText>(R.id.editTextText2)

        prefs = getSharedPreferences("db", Context.MODE_PRIVATE)

        loadLastResult(txtResult)

        button.setOnClickListener {
            val input = editText.text.toString()
            generateNumbers(input, txtResult)
        }
    }

    private fun loadLastResult(txtResult: TextView) {
        val result = prefs.getString("result", null)
        result?.let {
            txtResult.text = "Última aposta:\n$it"
        }
    }

    @SuppressLint("SetTextI18n")
    private fun generateNumbers(input: String, txtResult: TextView) {
        if (input.isEmpty()) {
            showToast("Informe um número entre 6 e 15")
            return
        }

        val qtd = input.toIntOrNull()
        if (qtd == null || qtd !in 6..15) {
            showToast("Informe um número entre 6 e 15")
            return
        }

        val numbers = generateUniqueRandomNumbers(qtd)
        val resultText = numbers.joinToString(" - ")

        txtResult.text = resultText
        saveResult(resultText)
    }

    private fun generateUniqueRandomNumbers(count: Int): Set<Int> {
        val numbers = mutableSetOf<Int>()
        val random = java.util.Random()
        while (numbers.size < count) {
            numbers.add(random.nextInt(60) + 1)
        }
        return numbers
    }

    private fun saveResult(result: String) {
        prefs.edit().putString("result", result).apply()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
