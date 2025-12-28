package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Ініціалізація ViewModel
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Знаходимо елементи інтерфейсу
        val textView = findViewById<TextView>(R.id.textView)
        val button = findViewById<Button>(R.id.button)

        // Спостерігаємо за змінами тексту у ViewModel
        viewModel.text.observe(this) { newText ->
            textView.text = newText
        }

        // Обробник натискання на кнопку
        button.setOnClickListener {
            viewModel.changeText()
        }
    }
}