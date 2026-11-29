package com.example.myapplication
import androidx.core.content.ContextCompat
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var tv_clock: TextView
    private lateinit var btn_start: Button
    private var flag = false

    // 建立 BroadcastReceiver 物件
    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent) {
            // 解析 Intent 取得秒數資訊
            val b = intent.extras
            if (b != null) {
                tv_clock.text = String.format(
                    Locale.getDefault(),
                    "%02d:%02d:%02d",
                    b.getInt("H"),
                    b.getInt("M"),
                    b.getInt("S")
                )
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tv_clock = findViewById(R.id.tv_clock)
        btn_start = findViewById(R.id.btn_start)

        // 註冊 Receiver（相容 Android 13 以上版本）
        // 註冊 Receiver（使用 ContextCompat 完美相容所有 Android 版本）
        ContextCompat.registerReceiver(
            this,
            receiver,
            IntentFilter("MyMessage"),
            ContextCompat.RECEIVER_EXPORTED
        )

        // 取得 Service 狀態
        flag = MyService.flag
        if (flag) {
            btn_start.text = "暫停"
        } else {
            btn_start.text = "開始"
        }

        btn_start.setOnClickListener {
            flag = !flag
            if (flag) {
                btn_start.text = "暫停"
                Toast.makeText(this, "計時開始", Toast.LENGTH_SHORT).show()
            } else {
                btn_start.text = "開始"
                Toast.makeText(this, "計時暫停", Toast.LENGTH_SHORT).show()
            }
            // 啟動 Service
            startService(Intent(this, MyService::class.java).putExtra("flag", flag))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // 記得要在 onDestroy 註銷廣播
        unregisterReceiver(receiver)
    }
}
