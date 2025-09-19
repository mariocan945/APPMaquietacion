
package com.example.layoutexamples

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layoutexamples.databinding.ActivityWelcomeActivityBinding

class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
