package com.example.lesson_0007

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity

class ContentActivity  : ComponentActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.content_layout)

        var tvTitle =  findViewById<TextView>(R.id.tvTitle)
        var tvContent =  findViewById<TextView>(R.id.tvContent)
        var im = this.findViewById< ImageView>(R.id.im)

        tvTitle.text = intent.getStringExtra("title")
        tvContent.text = intent.getStringExtra("content")
        im.setImageResource(intent.getIntExtra("image", R.drawable.som)) // в случае чего по умолчанию отобразится фото сома
    }
}