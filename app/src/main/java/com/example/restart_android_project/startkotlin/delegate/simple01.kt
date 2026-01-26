package com.example.restart_android_project.startkotlin.delegate

interface DB {
    fun save()
}

class MySqlDB : DB {
    override fun save() {
        println("save to MySql")
    }
}

class SqlDB : DB {
    override fun save() {
        println("save to sql")
    }
}

// 接口的实现 委托给了参数db
class CreateDBAction(db: DB) : DB by db

fun main() {
    CreateDBAction(SqlDB()).save()
    CreateDBAction(MySqlDB()).save()
}