package com.example.restart_android_project

import android.app.ComponentCaller
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts

import androidx.appcompat.app.AppCompatActivity

class FirstActivity : AppCompatActivity() {
    lateinit var btn1: Button
    lateinit var btn2: Button
    lateinit var btn3: Button
    val flag = "FirstActivity"
    private val launcher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val message = data?.getStringExtra("message") ?: ""
                Log.d("ljz", message)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LJZ", "${flag}_onCreate")
        Log.d("LJZ", this.toString())
        setContentView(R.layout.activity_main)

        //恢复临时数据
        savedInstanceState?.let {
            val tempData = it.getString("data_key")
            Log.d("LJZ", "tempData:${tempData}")
        }
        btn1 = findViewById(R.id.btn_1)
        btn2 = findViewById(R.id.btn_2)
        btn3 = findViewById(R.id.btn_3)
        btn1.setOnClickListener {
            //隐式Intent跳转App
            val intent = Intent(this, SecondActivity::class.java)
            val data = "Hello Second"
            intent.putExtra("extra_data", data)
            launcher.launch(intent)
        }

        btn2.setOnClickListener {
            val intent = Intent(this, DialogActivity::class.java)
            startActivity(intent)
//            val intent = Intent("com.example.restart_android_project.ACTION_START")
//            intent.addCategory("com.example.restart_android_project.MY_CATEGORY")
//            startActivity(intent)
        }

        btn3.setOnClickListener {
            val intent = Intent(this, FirstActivity::class.java)
            startActivity(intent)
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

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        val tempData = "Something you just"
        outState.putString("data_key", tempData)
    }


}