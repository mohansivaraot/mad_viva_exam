package com.example.mad_exam

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.MenuItem
import android.view.animation.AnimationUtils
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import com.example.mad_exam.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnOne.setOnClickListener {
            val text = binding.editText.text.toString()
            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("text_to_display", text)
            }
            startActivity(intent)
        }

        binding.btnTwo.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this, R.anim.tween_animation)
            binding.btnTwo.startAnimation(animation)
        }

        binding.btnThree.setOnClickListener {
            val popup = PopupMenu(this, it)
            popup.menuInflater.inflate(R.menu.colors_menu, popup.menu)
            popup.setOnMenuItemClickListener { item: MenuItem ->
                when (item.itemId) {
                    R.id.red -> binding.root.setBackgroundColor(Color.RED)
                    R.id.green -> binding.root.setBackgroundColor(Color.GREEN)
                    R.id.blue -> binding.root.setBackgroundColor(Color.BLUE)
                }
                true
            }
            popup.show()
        }
    }
}
