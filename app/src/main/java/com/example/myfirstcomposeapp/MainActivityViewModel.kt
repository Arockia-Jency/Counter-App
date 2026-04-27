package com.example.myfirstcomposeapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainActivityViewModel : ViewModel() {

    private val _counter = MutableLiveData(0)
    val counter: LiveData<Int> = _counter
    val error = MutableLiveData<String>()

    fun increaseCounter() {
        _counter.value = (_counter.value ?: 0) + 1
    }

    fun decreaseCounter() {
        if (counter.value == 0) {
            if (error.value == null){
                error.value = "Counter can not be less than 0"
            }

        } else {
            _counter.value = (_counter.value ?: 0) - 1

        }
    }
}