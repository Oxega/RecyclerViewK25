package com.example.recyclerviewk25

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Загружаем статическую палитру из res/values/colors.xml
        val xmlPalette = resources.getIntArray(R.array.color_palette).toList()

        // 2. Генерируем плавную гармоничную палитру (например, 12 оттенков по цветовому кругу HSV)
        val generatedPalette = generateHsvPalette(count = 12, saturation = 0.65f, value = 0.92f)

        // Объединяем оба варианта (можно использовать любой из них по отдельности)
        val colorsList = xmlPalette + generatedPalette

        // пример использования RecyclerView с собственным адаптером
        val rv = findViewById<RecyclerView>(R.id.rview)
        val colorAdapter = ColorAdapter(LayoutInflater.from(this))

        // добавляем данные в список для отображения
        colorAdapter.submitList(colorsList)

        rv.layoutManager = LinearLayoutManager(this)
        // добавляем стандартный ItemDecorator (разделитель между элементами)
        rv.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
        rv.adapter = colorAdapter
    }

    /**
     * Генерирует палитру из [count] гармоничных цветов с равномерным шагом по оттенку (Hue).
     */
    private fun generateHsvPalette(count: Int, saturation: Float, value: Float): List<Int> {
        return List(count) { index ->
            val hue = (360f / count) * index
            Color.HSVToColor(floatArrayOf(hue, saturation, value))
        }
    }
}
