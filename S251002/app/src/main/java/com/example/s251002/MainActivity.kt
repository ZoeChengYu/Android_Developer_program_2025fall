package com.example.s251002 // 請確認這是您的正確套件名稱

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 透過 ID 找到畫面上的元件
        val textView: TextView = findViewById(R.id.textView)
        val buttonAboutMe: Button = findViewById(R.id.button_about_me)

        // 2. 設定按鈕的點擊監聽事件
        buttonAboutMe.setOnClickListener {
            // 3. 按下按鈕後要執行的動作

            // 將 TextView 的內容改成您的班級、學號與姓名
            textView.text = "113590051 楊承諭" // <--- 請改成您自己的資訊

            // 顯示 Toast 訊息
            Toast.makeText(this, "謝謝使用本程式！", Toast.LENGTH_SHORT).show()
        }
    }
}