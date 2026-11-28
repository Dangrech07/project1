package com.example.project1

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project1.databinding.ActivityRegisterWindowBinding

class Register_window : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterWindowBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterWindowBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val a = Class()
        val BD = a.openReadyDatabaseBD(this)
        binding.RegisterRegisterButton.setOnClickListener {
            val log = binding.registerLogin.text.toString().trim()
            val pass = binding.registerPassword.text.toString()
            val reppass = binding.registerPasswordRepit.text.toString()
            if (log != "" && pass != "" && reppass != "") {
                    if (pass == reppass) {
                        if(a.findUsersByLogin(BD,log).isEmpty()){
                            a.insertUsers(BD,"name",log,pass)
                            val newId = a.insertUsers(BD, "name", log, pass)
                            android.util.Log.d("REG", "rowId=$newId, log=[$log], pass=[$pass]")
                            if (newId == -1L) {
                                binding.MistakeText.text = "Ошибка записи в БД"
                                return@setOnClickListener
                            }
                            val intent = Intent(
                                this,
                                MainActivity::class.java
                            )
                            startActivity(intent)
                            finish()
                        }else binding.MistakeText.text = "Пользователь с таким логином уже существует!"
                    } else binding.MistakeText.text = "Пароли не совпадают!"
            } else binding.MistakeText.text = "Логин и пароль не могут быть пустыми!"
        }
        binding.RegisterBackButton.setOnClickListener {
            val intent = Intent(
                this,
                MainActivity::class.java
            )
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
        }
    }
}




