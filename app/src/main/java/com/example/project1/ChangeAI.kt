package com.example.project1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project1.databinding.ActivityChangeAiBinding
import java.util.jar.Attributes

class ChangeAI : AppCompatActivity() {
    private lateinit var binding: ActivityChangeAiBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityChangeAiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val a = Class()
        val BD = a.openReadyDatabaseBD(this)
        val log = intent.getStringExtra("Login").toString()
        val oldName = intent.getStringExtra("Name")
        binding.CAISaveButton.setOnClickListener {
            val newName = binding.ChangeName.text.toString()
            val find = (a.findUsersByLogin(BD, log)).first()
            val update = a.updateName(BD,log, newName)
            finish()
        }


    }
}