package com.example.login
import ImageSliderAdapter
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.viewpager2.widget.ViewPager2

class SliderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_slider)
        val viewPager = findViewById<ViewPager2>(R.id.viewPagerImages)
        val imageList = listOf(
            R.drawable.life,
            R.drawable.manana,
            R.drawable.monaco,
            R.drawable.bachata,
            R.drawable.instrumental
        )
        val adapter = ImageSliderAdapter(imageList)
        viewPager.adapter = adapter
    }
}