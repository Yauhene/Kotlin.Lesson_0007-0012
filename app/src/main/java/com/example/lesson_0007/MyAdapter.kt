package com.example.lesson_0007

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.*
//import kotlinx.coroutines.NonDisposableHandle.parent


/**
 * class MyAdapter запускается из MainActivity
 */
class MyAdapter (listArray: ArrayList<ListItem>, context: Context): RecyclerView.Adapter<MyAdapter.ViewHolder>() {
    var listArrayR = listArray // список с выводимыми строками
    var contextR = context

    /**
     * Класс ViewHolder (представления строк для rcView)
     */
    class ViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvContent = view.findViewById<TextView>(R.id.tvContent)
        val im = view.findViewById<ImageView>(R.id.im)

        /**
         * Функция заполнения холдера непосредственно данными
         */
        fun bind(listItem: ListItem, context: Context) {
            tvTitle.text = listItem.titleText
            tvContent.text = listItem.contentText
            im.setImageResource(listItem.image_id)
            itemView.setOnClickListener() {
                Toast.makeText(context, "Pressed : ${tvTitle.text}", LENGTH_SHORT).show()
                // Создание объекта Intent
                //  Intent — это объект, который описывает намерение выполнить какое-либо действие.
                val i = Intent(context, ContentActivity:: class.java).apply {
                    putExtra("title", tvTitle.text.toString())
                    putExtra("content", tvContent.text.toString())
                    putExtra("image", listItem.image_id)
                }
                context.startActivity(i) // запуск активити

            }
        }
    }
override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
    /**
     * inflater ("надуватель") - заполняет данными элемент ViewHolder
     */
    val inflater = LayoutInflater.from(contextR)
    return ViewHolder(inflater.inflate(R.layout.item_layout, parent, false)
    )
}

    /**
     * Функция, возвращающая размер массива данных для rcView
     */
    override fun getItemCount(): Int {
        return listArrayR.size
    }

    /**
     *
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var listItem = listArrayR.get(position)
        holder.bind(listItem, contextR)
    }
    /**
     * Функция обновления адаптера
     */
    fun updateAdapter(listArray: List<ListItem>) {
        listArrayR.clear() // очистка старого массива
        listArrayR.addAll(listArray) // заполнение массива новыми данными
        notifyDataSetChanged() // сообщение об изменении данных
    }
}