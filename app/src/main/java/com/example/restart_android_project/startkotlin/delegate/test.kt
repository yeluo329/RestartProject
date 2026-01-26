package com.example.restart_android_project.startkotlin.delegate

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class Library {
    var androidName: String by BookDelegate()
    var name: String by BookDelegate()
}

class Book(var str: String = "Android") : ReadWriteProperty<Library, String> {
    override fun getValue(thisRef: Library, property: KProperty<*>): String {
        return str
    }

    override fun setValue(thisRef: Library, property: KProperty<*>, value: String) {
        str = value
    }
}


class BookDelegate {
    operator fun provideDelegate(
        thisRef: Library,
        property: KProperty<*>
    ): ReadWriteProperty<Library, String> {
        return if (property.name.contains("android")) {
            Book("Android")
        } else {
            Book("ljz")
        }
    }
}

fun main() {
    val book = Library()
    println(book.androidName)
    println(book.name)
//    book.name = "红楼梦"
//    println(book.name)
}