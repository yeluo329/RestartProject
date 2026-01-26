package com.example.restart_android_project.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.restart_android_project.R
import com.example.restart_android_project.data.Fruit


class FruitAdapter(
    private val fruitList: MutableList<Fruit>,
    private val itemClick: (item: Fruit) -> Unit
) : RecyclerView.Adapter<FruitAdapter.ViewHolder>() {
    val TAG = "ljz"

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View =
            LayoutInflater.from(parent.context).inflate(R.layout.simple_list_item, parent, false)
        Log.d(TAG, "onCreate${itemCount}")
        return ViewHolder(view)
    }

    override fun getItemCount() = fruitList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Log.d(TAG, "onBind")
        holder.bind(fruitList[position], itemClick)
    }


    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tv: TextView = view.findViewById(R.id.fruitName)
        val iv: ImageView = view.findViewById(R.id.fruitImage)
        val btn: Button = view.findViewById(R.id.fruitBtn)

        fun bind(fruit: Fruit, click: (item: Fruit) -> Unit) {
            tv.text = fruit.name
            iv.setImageResource(fruit.imageId)
            btn.setOnClickListener {
                click(fruit)
            }
        }
    }
}