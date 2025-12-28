package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _text = MutableLiveData<String>("Привіт! Це моя перша Android програма на Kotlin!")
    val text: LiveData<String> = _text

    private val messages = listOf(
        "Текст успішно змінено! 🎉",
        "ViewModel працює чудово!",
        "Kotlin - це дуже круто! 😎",
        "Android розробка - це цікаво!",
        "Натискайте ще! 👍",
        "Ви молодець! Все виходить!",
        "Завдання майже виконане! 🚀"
    )

    fun changeText() {
        _text.value = messages.random()
    }
}