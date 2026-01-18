package com.example.restart_android_project

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    lateinit var btn2: Button
    val flag = "SecondActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LJZ", "${flag}_onCreate")
        setContentView(R.layout.activity_second)
        btn2 = findViewById(R.id.btn2)
//        val extraData: String = intent.getStringExtra("extra_data") ?: ""
//        Log.d("ljz", "extra data is ${extraData}")
        btn2.setOnClickListener {
            val intent = Intent().apply {
                putExtra("message", "Hello First")
            }
            setResult(RESULT_OK, intent)
            finish()
        }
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