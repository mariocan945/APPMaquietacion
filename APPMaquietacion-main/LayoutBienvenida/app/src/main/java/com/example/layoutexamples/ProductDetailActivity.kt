
package com.example.layoutexamples

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layoutexamples.databinding.ActivityProductDetailActivityBinding

class ProductDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductDetailActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
