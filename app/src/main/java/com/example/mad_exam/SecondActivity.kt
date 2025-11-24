package com.example.mad_exam

import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.example.mad_exam.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val text = intent.getStringExtra("text_to_display")
        binding.textView.text = text
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.colors_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.red -> binding.secondActivityLayout.setBackgroundColor(Color.RED)
            R.id.green -> binding.secondActivityLayout.setBackgroundColor(Color.GREEN)
            R.id.blue -> binding.secondActivityLayout.setBackgroundColor(Color.BLUE)
        }
        return super.onOptionsItemSelected(item)
    }
}
