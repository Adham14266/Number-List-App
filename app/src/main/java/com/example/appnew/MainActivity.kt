package com.example.appnew

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appnew.databinding.ActivityMainBinding
import com.example.numbersapp.NumberModel
import com.example.numbersapp.NumbersAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val numbersList = listOf(
            NumberModel(R.drawable.ic_launcher_background, "One", "واحد"),
            NumberModel(R.drawable.number_two, "Two", "اثنين"),
            NumberModel(R.drawable.number_three, "Three", "ثلاثة"),
            NumberModel(R.drawable.number_four, "Four", "أربعة"),
            NumberModel(R.drawable.number_five, "Five", "خمسة"),
            NumberModel(R.drawable.number_six, "Six", "ستة"),
            NumberModel(R.drawable.number_seven, "Seven", "سبعة"),
            NumberModel(R.drawable.number_eight, "Eight", "ثمانية"),
            NumberModel(R.drawable.number_nine, "Nine", "تسعة"),
            NumberModel(R.drawable.number_ten, "Ten", "عشرة")
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = NumbersAdapter(numbersList)
    }
}