package com.example.myfirstapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    // Приватне поле для зміни даних
    private val _text = MutableLiveData<String>("Привіт! Це моя перша Android програма на Kotlin!")

    // Публічне поле тільки для читання
    val text: LiveData<String> = _text

    // Список фраз для зміни
    private val messages = listOf(
        "Текст успішно змінено! 🎉",
        "ViewModel працює чудово!",
        "Kotlin - це дуже круто! 😎",
        "Android розробка - це цікаво!",
        "Натискайте ще! 👍",
        "Ви молодець! Все виходить!",
        "Завдання майже виконане! 🚀"
    )

    // Функція зміни тексту
    fun changeText() {
        _text.value = messages.random()
    }
}