package com.example.recyclerviewk25

import android.graphics.Color
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.core.graphics.ColorUtils
import androidx.recyclerview.widget.RecyclerView

class ColorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    // получаем ссылку на текстовое поле в каждом элементе списка
    val tv: TextView = itemView.findViewById(R.id.color)
    private var currentColor: Int = Color.TRANSPARENT

    init {
        itemView.setOnClickListener {
            val hexCode = itemView.context.getString(R.string.template, currentColor)
            Toast.makeText(itemView.context, hexCode, Toast.LENGTH_SHORT).show()
        }
    }

    fun bindTo(color: Int) {
        currentColor = color
        tv.setBackgroundColor(color)
        // автоматически подбираем контрастный цвет текста (белый или чёрный)
        val textColor = if (ColorUtils.calculateLuminance(color) > 0.5) Color.BLACK else Color.WHITE
        tv.setTextColor(textColor)
        // вывод кода цвета в 16-ричном виде
        tv.text = itemView.context.getString(R.string.template, color)
    }
}
