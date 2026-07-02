package com.example.kabakov_v22

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat





class Auth : AppCompatActivity() {

    private lateinit var etLogin: EditText
    private lateinit var etPassword: EditText
    private lateinit var ibTogglePassword: ImageButton
    private lateinit var btnLogin: Button
    private lateinit var tvRegister: TextView
    private lateinit var db: DatabaseHelper

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)

        // Edge-to-edge insets для Android 15
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_view)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, bars.top, v.paddingRight, v.paddingBottom)
            insets
        }

        db = DatabaseHelper(this)

        etLogin = findViewById(R.id.etLogin)
        etPassword = findViewById(R.id.etPassword)
        ibTogglePassword = findViewById(R.id.ibTogglePassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvRegister = findViewById(R.id.tvRegister)

        // Переключение видимости пароля
        ibTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                etPassword.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                etPassword.transformationMethod = PasswordTransformationMethod.getInstance()
            }
            // Перемещаем курсор в конец
            etPassword.setSelection(etPassword.text.length)
        }

        // Авторизация
        btnLogin.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val password = etPassword.text.toString().trim()

            var isValid = true

            if (login.isEmpty()) {
                etLogin.error = "Введите логин"
                isValid = false
            }

            if (password.isEmpty()) {
                etPassword.error = "Введите пароль"
                isValid = false
            }

            if (isValid) {
                db.saveUser(login, password)
                val intent = Intent(this, Profile::class.java)
                startActivity(intent)
                finish()
            }
        }

        // Заглушка для регистрации
        tvRegister.setOnClickListener {
            // При необходимости добавить экран регистрации
        }
    }
}
