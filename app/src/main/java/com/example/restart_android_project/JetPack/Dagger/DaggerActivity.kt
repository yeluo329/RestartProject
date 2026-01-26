package com.example.restart_android_project.JetPack.Dagger

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.restart_android_project.R
import javax.inject.Inject

class DaggerActivity : AppCompatActivity() {

    @Inject
    lateinit var student: Student

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dagger)
        DaggerStudentComponent.create().injectMainActivity(this)
        Log.d("LJZ", "${student.hashCode()}")
    }
}