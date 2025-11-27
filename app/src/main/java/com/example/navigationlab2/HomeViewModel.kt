package com.example.navigationlab2

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    private val _counter = mutableStateOf(0)
    val counter: State<Int> = _counter

    private val _text = mutableStateOf("Початковий текст")
    val text: State<String> = _text

    fun incrementCounter() {
        _counter.value++
        _text.value = "Натиснуто ${_counter.value} разів"
    }
}