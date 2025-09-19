
package com.example.layoutexamples

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layoutexamples.databinding.ActivityLoginActivityBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
