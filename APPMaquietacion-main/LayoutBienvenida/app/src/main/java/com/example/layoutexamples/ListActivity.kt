
package com.example.layoutexamples

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layoutexamples.databinding.ActivityListActivityBinding

class ListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
