package com.example.restart_android_project

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.restart_android_project.adapter.FruitAdapter
import com.example.restart_android_project.data.Fruit

class ListViewActivity : AppCompatActivity() {

    private val fruitList = ArrayList<Fruit>()
    private lateinit var lv: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_view)
        lv = findViewById(R.id.lv)
        initFruits() // 初始化水果数据
        val adapter = FruitAdapter(this, R.layout.simple_list_item, fruitList)
        lv.adapter = adapter
        lv.setOnItemClickListener { _, _, position, _ ->
            val fruit = fruitList[position]
            Toast.makeText(this, fruit.name, Toast.LENGTH_SHORT).show()
        }
    }


    private fun initFruits() {
        repeat(2) {
            fruitList.add(Fruit("Apple", R.mipmap.apple))
            fruitList.add(Fruit("Banana"))
            fruitList.add(Fruit("Orange"))
            fruitList.add(Fruit("Watermelon"))
            fruitList.add(Fruit("Pear"))
            fruitList.add(Fruit("Grape"))
            fruitList.add(Fruit("Pineapple"))
            fruitList.add(Fruit("Strawberry"))
            fruitList.add(Fruit("Cherry"))
            fruitList.add(Fruit("Mango"))
        }
    }

}
