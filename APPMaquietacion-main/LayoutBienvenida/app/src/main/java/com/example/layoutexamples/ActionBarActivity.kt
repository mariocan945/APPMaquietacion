
package com.example.layoutexamples

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layoutexamples.databinding.ActivityActionBarActivityBinding

class ActionBarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityActionBarActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityActionBarActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
