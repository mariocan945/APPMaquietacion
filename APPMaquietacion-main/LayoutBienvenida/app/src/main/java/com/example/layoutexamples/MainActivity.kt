
package com.example.layoutexamples

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layoutexamples.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnWelcome.setOnClickListener {
            startActivity(Intent(this, WelcomeActivity::class.java))
        }
        binding.btnActionBar.setOnClickListener {
            startActivity(Intent(this, ActionBarActivity::class.java))
        }
        binding.btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        binding.btnProduct.setOnClickListener {
            startActivity(Intent(this, ProductDetailActivity::class.java))
        }
        binding.btnList.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }
    }
}
