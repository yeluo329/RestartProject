package com.example.restart_android_project.startkotlin.delegate

fun requestDownload(): String {
    Thread.sleep(2000L)
    return "恭喜你,下载完成"
}


val responseData: String by lazy { requestDownload() }


fun main() {
    println("开始请求")
    Thread.sleep(3000L)

    println("开始请求中")
    println(responseData)
    println(responseData)
}