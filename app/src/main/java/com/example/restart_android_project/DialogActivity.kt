package com.example.restart_android_project

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DialogActivity : AppCompatActivity() {
    val flag = "DialogActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LJZ", "${flag}_onCreate")
        setContentView(R.layout.activity_dialog)
    }

    override fun onStart() {
        super.onStart()
        Log.d("LJZ", "${flag}_onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LJZ", "${flag}_onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LJZ", "${flag}_onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LJZ", "${flag}_onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LJZ", "${flag}_onDestroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LJZ", "${flag}_onRestart")
    }
}