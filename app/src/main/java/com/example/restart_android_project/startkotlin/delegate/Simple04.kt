package com.example.restart_android_project.startkotlin.delegate

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * 自定义委托
 */


class Simple07 {
    private var str: String = "Default"
    operator fun getValue(owner: Owner, property: KProperty<*>): String {
        println("getValue执行")
        return str
    }

    operator fun setValue(owner: Owner, property: KProperty<*>, value: String) {
        println("setValue执行")
        str = value
    }
}

class Owner {
    // ge/set 方法 第一个参数 必须是本类或者父类
    var text: String by Simple07()
    var text2: String by StringDelegate()
}

class StringDelegate : ReadWriteProperty<Owner, String> {
    var str: String = "ljz"
    override fun getValue(thisRef: Owner, property: KProperty<*>): String {
        return str
    }

    override fun setValue(thisRef: Owner, property: KProperty<*>, value: String) {
        str = value
    }
}




fun main() {
    val owner = Owner()
    owner.text2 = "11"
    println(owner.text2)
}