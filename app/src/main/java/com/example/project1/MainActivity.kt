package com.example.project1

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var a = Class()
        var BD =a.openReadyDatabaseBD(this)



        binding.LoginLoginButton.setOnClickListener {
            val log = binding.LoginLoginText.text.toString().trim()
            val password = binding.LodinPassword.text.toString()
           if(log != "" && password != ""){
               val users = a.findUsersByLogin(BD,log)
               if(users.size == 1){
                   val user = users.first()
                   if(user.Password == password){
                       /*val name = user.Name
                       val intent1 = Intent(this,
                           Account_info::class.java).apply {
                           putExtra("Name", name)
                       }
                       startActivity(intent1)

                       val intent2 = Intent(this,
                           ChangeAI::class.java).apply {

                       }*/


                       val intent = Intent(this,
                           osnova::class.java).apply {
                           putExtra("Name", user.Name)
                           putExtra("Login",user.Login)
                       }
                       intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                               Intent.FLAG_ACTIVITY_CLEAR_TASK
                       startActivity(intent)
                       finish()

                   }else binding.MistakeText.text = "Логин или пароль неверны!"
               }else binding.MistakeText.text = "Пользователь не найден"
           }else binding.MistakeText.text = "Логин и пароль не могут быть пустыми!"
        }

        binding.LoginRegisterButton.setOnClickListener {
            val intent = Intent(
                this,
                Register_window::class.java
            )
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

    }
    //a.findUsersByLogin(bd, login)

}