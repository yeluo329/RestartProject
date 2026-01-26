package com.example.restart_android_project.startkotlin.delegate

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * 提供者委托
 */

class Owner2 {

    var normalText: String by SmartDelegator()
    var logText: String by SmartDelegator()
}

class StringDelegateUpdate(var str: String = "Default") : ReadWriteProperty<Owner2, String> {
    override fun getValue(thisRef: Owner2, property: KProperty<*>): String {
        return str
    }

    override fun setValue(thisRef: Owner2, property: KProperty<*>, value: String) {
        str = value
    }

}

/**
 * 提供者委托 动态选择哪个自定义委托
 */
class SmartDelegator {
    operator fun provideDelegate(
        thisRef: Owner2,
        property: KProperty<*>
    ): ReadWriteProperty<Owner2, String> {
        return if (property.name.contains("log")) {
            StringDelegateUpdate("log")
        } else {
            StringDelegateUpdate("normal")
        }
    }
}

fun main() {
    val owner2 = Owner2()
    println(owner2.logText)
    println(owner2.normalText)
}
