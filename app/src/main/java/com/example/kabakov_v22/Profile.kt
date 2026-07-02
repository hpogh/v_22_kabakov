package com.example.kabakov_v22

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Profile : AppCompatActivity() {

    private lateinit var tvUsername: TextView
    private lateinit var ibSettings: ImageButton
    private lateinit var btnLogout: Button
    private lateinit var btnPlace: Button
    private lateinit var btnCall: Button
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Edge-to-edge insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_view)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, bars.top, v.paddingRight, v.paddingBottom)
            insets
        }

        db = DatabaseHelper(this)

        tvUsername = findViewById(R.id.tvUsername)
        ibSettings = findViewById(R.id.ibSettings)
        btnLogout = findViewById(R.id.btnLogout)
        btnPlace = findViewById(R.id.btnPlace)
        btnCall = findViewById(R.id.btnCall)

        // Устанавливаем имя пользователя из БД
        tvUsername.text = db.getLogin()

        // Переход в настройки
        ibSettings.setOnClickListener {
            val intent = Intent(this, Settings::class.java)
            startActivity(intent)
        }

        // Выйти — возврат на экран авторизации
        btnLogout.setOnClickListener {
            val intent = Intent(this, Auth::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Место — открыть карту через системный Intent (Яндекс.Карты / Google Maps)
        btnPlace.setOnClickListener {
            // Моховая улица, 9с9, Москва
            val geoUri = Uri.parse("geo:55.752204,37.610527?q=Моховая+улица,+9с9,+Москва")
            val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                // Fallback — открыть в браузере
                val browserIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://maps.google.com/?q=55.752204,37.610527")
                )
                startActivity(browserIntent)
            }
        }

        // Звонок — системный звонилка
        btnCall.setOnClickListener {
            val callIntent = Intent(Intent.ACTION_DIAL)
            callIntent.data = Uri.parse("tel:+74951234567")
            startActivity(callIntent)
        }
    }
}
