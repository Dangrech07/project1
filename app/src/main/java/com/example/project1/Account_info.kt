package com.example.project1

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project1.databinding.ActivityAccountInfoBinding
import kotlin.math.log

class Account_info : AppCompatActivity() {
    private  lateinit var binding: ActivityAccountInfoBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAccountInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val a = Class()
        val BD = a.openReadyDatabaseBD(this)
        val username = intent.getStringExtra("Name")
        val userlog = intent.getStringExtra("Login")
        binding.Name.text=intent.getStringExtra("Name")?:"be"
        binding.AIOsnovaButton.setOnClickListener {
            val intent = Intent(this, osnova::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
        binding.MenuSearchButton.setOnClickListener {
            val intent = Intent(this, Search_window::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
        binding.AIMenuButton.setOnClickListener {
            val intent = Intent(this, Menu::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
        binding.AIAIButton.setOnClickListener {

        }
        binding.AIChangeButton.setOnClickListener {
            val intent = Intent(this, ChangeAI::class.java).apply {
                putExtra("Name",username)
                putExtra("Login",userlog)
            }
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
            binding.Name.text=intent.getStringExtra("NewName")
        }
    }
}