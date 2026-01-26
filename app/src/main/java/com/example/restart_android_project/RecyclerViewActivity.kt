package com.example.restart_android_project

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.restart_android_project.adapter.FruitAdapter

import com.example.restart_android_project.data.Fruit

class RecyclerViewActivity : AppCompatActivity() {
    lateinit var rv: RecyclerView
    var list: MutableList<Fruit> = mutableListOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycler_view)
        rv = findViewById(R.id.rv)
        initData()
        rv.addItemDecoration(DividerItemDecoration(this, LinearLayoutManager.VERTICAL))
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        val adapter = FruitAdapter(list) { item: Fruit ->
            Toast.makeText(this, "点击了${item.name}", Toast.LENGTH_SHORT).show()
        }
        rv.adapter = adapter


    }

    fun initData() {
        for (i in 0..4) {
            for (j in 0..10) {
                if (i % 2 == 0) {
                    list.add(Fruit("何炅${j}", imageId = R.mipmap.apple, groupName = "快乐家族"))
                } else {
                    list.add(Fruit("汪涵${j}", groupName = "天天向上"))
                }
            }
        }
//        repeat(3) {
//            list.add(Fruit("苹果", R.mipmap.apple))
//            list.add(Fruit("香蕉"))
//            list.add(Fruit("橘子"))
//            list.add(Fruit("草莓"))
//            list.add(Fruit("樱桃"))
//            list.add(Fruit("栗子"))
//        }
    }
}