package com.example.login

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.login.ui.theme.LoginTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        val etUser = findViewById<EditText>(R.id.etUser)
        val etpwd = findViewById<EditText>(R.id.etPwd)
        val btnlogin = findViewById<Button>(R.id.btnLogin)
        val correctUser = "admin"
        val correctPass = "admin"
        btnlogin.setOnClickListener {
            val user = etUser.text.toString().trim()
            val pass = etpwd.text.toString().trim()
            if (user.isEmpty() || pass.isEmpty()){
                Toast.makeText(this,"Please enter username and password", Toast.LENGTH_LONG).show()
            }else if (user  == correctUser && pass == correctPass){
                Toast.makeText(this,"Login Success 🎉🎉", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this,"Invalid Username or Password", Toast.LENGTH_LONG).show()
            }
        }
    }
}
