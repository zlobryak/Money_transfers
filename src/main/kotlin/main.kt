package ru.netology

fun main() {
    val amount = 5000
    val commission = amount * 0.0075

    println(if (commission < 35) 35 else commission)
}