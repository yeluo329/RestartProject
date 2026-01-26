package com.example.restart_android_project.startkotlin.delegate

class Model {
    //List不可修改的集合
    val data: List<String> by ::dataList

    //MutableList可以修改的集合
    private val dataList: MutableList<String> = mutableListOf()

    init {
        load()
    }

    private fun load() {
        dataList.add("Hello")
        dataList.add("World")
    }
}

fun main() {
    val model = Model()
    model.data.forEach {
        println(it)
    }
}