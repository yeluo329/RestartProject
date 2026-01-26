package com.example.restart_android_project.startkotlin.delegate

class Simple02 {
    var floatValue: Float = 222.0f

    var number: Float by ::floatValue


}

fun main() {
    val simple02 = Simple02()
    simple02.floatValue = 20.0f
    simple02.number = 10.0f
    println(simple02.number)
    println(simple02.floatValue)
}