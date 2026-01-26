package com.example.restart_android_project

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.restart_android_project.data.Fruit
import com.example.restart_android_project.startkotlin.delegate.MainViewModel
import kotlin.properties.ReadOnlyProperty
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty


operator fun TextView.provideDelegate(value: ListViewActivity?, property: KProperty<*>) =
    object : ReadWriteProperty<ListViewActivity?, String?> {
        override fun getValue(thisRef: ListViewActivity?, property: KProperty<*>): String? {
            println("getValue:${text}")
            return text as String?
        }

        override fun setValue(thisRef: ListViewActivity?, property: KProperty<*>, value: String?) {
            println("setValue:${value}")
            text = value
        }
    }


class ListViewActivity : AppCompatActivity() {

    private val fruitList = ArrayList<Fruit>()

    //    private lateinit var lv: ListView
    lateinit var textView: TextView
    lateinit var editTv: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_view)
//        lv = findViewById(R.id.lv)
        textView = findViewById(R.id.tv)
        editTv = findViewById(R.id.editTv)

        var message: String? by textView
        textView.text = "ljz修改布局"
        println("开始get")
        println(message)
        message = "aaa"


//        val text: String? by editTv
//        println(text)


        val mainViewModel: MainViewModel by viewModels()
        println(mainViewModel.value)
        mainViewModel.value = "123"
        println(mainViewModel.value)
        initFruits() // 初始化水果数据


//        val adapter = FruitAdapter(this, R.layout.simple_list_item, fruitList)
//        lv.adapter = adapter
//        lv.setOnItemClickListener { _, _, position, _ ->
//            val fruit = fruitList[position]
//            Toast.makeText(this, fruit.name, Toast.LENGTH_SHORT).show()
//        }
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

private fun ListViewActivity.viewModels(): ReadOnlyProperty<ListViewActivity?, MainViewModel> =
    ReadOnlyProperty { _, _ -> ViewModelProvider(this@viewModels).get(MainViewModel::class.java) }
