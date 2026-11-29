package com.example.myapplication

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.IBinder

class MyService : Service() {
    companion object {
        var flag = false // 計數器狀態
    }

    private var h = 0
    private var m = 0
    private var s = 0

    override fun onBind(intent: Intent): IBinder {
        // TODO: Return the communication channel to the service.
        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        flag = intent?.getBooleanExtra("flag", false) ?: false

        // 使用 Thread 來計算秒數
        Thread {
            while (flag) {
                try {
                    // 延遲 1 秒
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }

                // 計數器 +1
                s++
                if (s >= 60) {
                    s = 0
                    m++
                    if (m >= 60) {
                        m = 0
                        h++
                    }
                }

                // 產生帶 MyMessage 識別字串的 Intent
                val i = Intent("MyMessage")
                val bundle = Bundle().apply {
                    putInt("H", h)
                    putInt("M", m)
                    putInt("S", s)
                }

                // 用 Bundle 打包後放入並發送廣播
                i.putExtras(bundle)
                sendBroadcast(i)
            }
        }.start()

        return START_STICKY
    }
}
