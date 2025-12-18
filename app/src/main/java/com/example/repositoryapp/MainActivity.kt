package com.example.repositoryapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.repositoryapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val repository by lazy { Repository(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textView.text = repository.getText()

        binding.buttonSave.setOnClickListener {
            val textFromEditText = binding.textInput.text.toString()
            repository.saveText(textFromEditText)

            binding.textView.text = repository.getText()
        }

        binding.buttonClear.setOnClickListener {
            repository.clearText()
            binding.textView.text = ""
        }
    }
}