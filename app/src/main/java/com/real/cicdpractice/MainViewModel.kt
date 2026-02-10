package com.real.cicdpractice

import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class MainViewModel(): ViewModel() {

    var randomNum = mutableIntStateOf(0)

    // This function will generate random number.
    fun generateRandomNum () {
        val num = Random.nextInt(10)
        randomNum.value = num
    }
}