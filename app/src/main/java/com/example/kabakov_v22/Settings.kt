package com.example.kabakov_v22

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
//
class Settings : AppCompatActivity() {

    private lateinit var ibBack: ImageButton
    private lateinit var ibExit: ImageButton
    private lateinit var cbSession: CheckBox
    private lateinit var cbPromo: CheckBox
    private lateinit var cbFreeTime: CheckBox
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Edge-to-edge insets — применяем к root_view, НЕ к тулбару
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_view)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, bars.top, v.paddingRight, v.paddingBottom)
            insets
        }

        ibBack = findViewById(R.id.ibBack)
        ibExit = findViewById(R.id.ibExit)
        cbSession = findViewById(R.id.cbSession)
        cbPromo = findViewById(R.id.cbPromo)
        cbFreeTime = findViewById(R.id.cbFreeTime)
        btnReset = findViewById(R.id.btnReset)

        // Назад
        ibBack.setOnClickListener {
            finish()
        }

        // Выход — возврат на экран авторизации
        ibExit.setOnClickListener {
            val intent = Intent(this, Auth::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Сбросить настройки — возвращаем дефолтные значения
        btnReset.setOnClickListener {
            cbSession.isChecked = true
            cbPromo.isChecked = true
            cbFreeTime.isChecked = false
        }
    }
}
